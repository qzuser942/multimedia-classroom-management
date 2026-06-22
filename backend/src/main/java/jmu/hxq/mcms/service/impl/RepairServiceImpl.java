package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Repair;
import jmu.hxq.mcms.mapper.RepairMapper;
import jmu.hxq.mcms.service.RepairService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 报修单服务实现
 */
@Service
public class RepairServiceImpl implements RepairService {

    private static final Logger log = LoggerFactory.getLogger(RepairServiceImpl.class);

    @Autowired
    private RepairMapper repairMapper;

    @Override
    public IPage<Repair> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Repair> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Repair::getRepairNo, keyword)
                    .or().like(Repair::getFaultDescription, keyword)
                    .or().like(Repair::getReporterName, keyword);
        }
        wrapper.orderByDesc(Repair::getId);
        return repairMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public Repair getById(Integer id) {
        return repairMapper.selectById(id);
    }

    @Override
    public boolean add(Repair repair) {
        // 自动生成报修单编号
        String repairNo = "REP" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + (int)(Math.random() * 1000);
        repair.setRepairNo(repairNo);

        if (repair.getStatus() == null) {
            repair.setStatus("待处理");
        }
        if (repair.getReportTime() == null) {
            repair.setReportTime(LocalDateTime.now());
        }

        int rows = repairMapper.insert(repair);
        log.info("新增报修单: {}, 影响行数: {}", repair.getRepairNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean handle(Integer id, String status, String repairDesc, Integer handlerId) {
        Repair repair = repairMapper.selectById(id);
        if (repair == null) {
            throw new BusinessException("报修单不存在");
        }

        if ("处理中".equals(status) && "待处理".equals(repair.getStatus())) {
            repair.setStatus("处理中");
            repair.setAuditTime(LocalDateTime.now());
            repair.setHandlerId(handlerId);
        } else if ("已处理".equals(status)) {
            repair.setStatus("已处理");
            repair.setRepairTime(LocalDateTime.now());
            repair.setRepairDesc(repairDesc);
        } else {
            throw new BusinessException("无效的状态变更");
        }

        int rows = repairMapper.updateById(repair);
        log.info("处理报修单: {}, 状态: {}, 影响行数: {}", id, status, rows);
        return rows > 0;
    }

    @Override
    public List<Repair> findByReporter(String reporterType, Integer reporterId) {
        return repairMapper.findByReporter(reporterType, reporterId);
    }

    @Override
    public List<Repair> findAllWithInfo() {
        return repairMapper.findAllWithInfo();
    }
}
