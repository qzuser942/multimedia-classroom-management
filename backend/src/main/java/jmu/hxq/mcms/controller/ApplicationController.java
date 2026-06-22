package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.Application;
import jmu.hxq.mcms.service.ApplicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 临时使用申请管理控制器
 */
@RestController
@RequestMapping("/application")
public class ApplicationController {

    private static final Logger log = LoggerFactory.getLogger(ApplicationController.class);

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/page")
    public Result<IPage<Application>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10") Integer pageSize,
                                           @RequestParam(required = false) String keyword) {
        return Result.success(applicationService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<Application> getById(@PathVariable Integer id) {
        return Result.success(applicationService.getById(id));
    }

    /**
     * 查询当前用户的申请记录
     */
    @GetMapping("/my")
    public Result<List<Application>> myApplications(HttpServletRequest request) {
        String userType = (String) request.getAttribute("userType");
        Integer userId = (Integer) request.getAttribute("userId");
        return Result.success(applicationService.findByApplicant(userType, userId));
    }

    /**
     * 查询待审核的申请（管理员）
     */
    @GetMapping("/pending")
    public Result<List<Application>> pending() {
        return Result.success(applicationService.findPending());
    }

    /**
     * 提交申请
     */
    @PostMapping
    public Result<?> add(@RequestBody Application application, HttpServletRequest request) {
        String userType = (String) request.getAttribute("userType");
        Integer userId = (Integer) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");

        application.setApplicantType(userType);
        application.setApplicantId(userId);
        application.setApplicantName(username);

        applicationService.add(application);
        return Result.success("申请提交成功，等待管理员审核");
    }

    /**
     * 审核申请（管理员）
     */
    @PutMapping("/audit")
    public Result<?> audit(@RequestParam Integer id,
                           @RequestParam String status,
                           @RequestParam(required = false) String comment) {
        applicationService.audit(id, status, comment);
        return Result.success("审核完成");
    }
}
