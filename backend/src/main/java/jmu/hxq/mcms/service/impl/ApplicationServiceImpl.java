package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Application;
import jmu.hxq.mcms.mapper.ApplicationMapper;
import jmu.hxq.mcms.service.ApplicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 临时使用申请服务实现
 */
@Service
public class ApplicationServiceImpl implements ApplicationService {

    private static final Logger log = LoggerFactory.getLogger(ApplicationServiceImpl.class);

    @Autowired
    private ApplicationMapper applicationMapper;

    @Override
    public IPage<Application> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Application> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Application::getApplicantName, keyword)
                    .or().like(Application::getAppNo, keyword)
                    .or().like(Application::getPurpose, keyword);
        }
        wrapper.orderByDesc(Application::getId);
        return applicationMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public Application getById(Integer id) {
        return applicationMapper.selectById(id);
    }

    @Override
    public boolean add(Application application) {
        // 自动生成申请编号
        String appNo = "APP" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + (int)(Math.random() * 1000);
        application.setAppNo(appNo);

        if (application.getStatus() == null) {
            application.setStatus("待审核");
        }
        if (application.getApplyType() == null) {
            application.setApplyType("临时使用");
        }

        // 冲突检测：同一教室同一周次同一时间段不能重复申请
        int count = applicationMapper.countByClassroomAndTime(
                application.getClassroomId(), application.getWeek(),
                application.getDayOfWeek(), application.getTimeSlot());
        if (count > 0) {
            throw new BusinessException("申请失败：该教室在第" + application.getWeek() + "周周"
                    + numberToChinese(application.getDayOfWeek()) + "的"
                    + application.getTimeSlot() + "节已有申请");
        }

        int rows = applicationMapper.insert(application);
        log.info("新增申请: {}, 影响行数: {}", application.getAppNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean audit(Integer id, String status, String comment) {
        Application app = applicationMapper.selectById(id);
        if (app == null) {
            throw new BusinessException("申请记录不存在");
        }
        if (!"待审核".equals(app.getStatus())) {
            throw new BusinessException("该申请已被审核，请勿重复操作");
        }
        if (!"已批准".equals(status) && !"已拒绝".equals(status)) {
            throw new BusinessException("审核状态无效");
        }
        app.setStatus(status);
        app.setAuditComment(comment);
        int rows = applicationMapper.updateById(app);
        log.info("审核申请: {}, 状态: {}, 意见: {}, 影响行数: {}",
                app.getAppNo(), status, comment, rows);
        return rows > 0;
    }

    @Override
    public List<Application> findByApplicant(String applicantType, Integer applicantId) {
        return applicationMapper.findByApplicant(applicantType, applicantId);
    }

    @Override
    public List<Application> findPending() {
        return applicationMapper.findPendingApplications();
    }

    private String numberToChinese(Integer day) {
        String[] days = {"", "一", "二", "三", "四", "五", "六", "日"};
        return day >= 1 && day <= 7 ? days[day] : String.valueOf(day);
    }
}
