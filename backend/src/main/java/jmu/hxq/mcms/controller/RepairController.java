package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.Repair;
import jmu.hxq.mcms.service.RepairService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 报修单管理控制器
 */
@RestController
@RequestMapping("/repair")
public class RepairController {

    private static final Logger log = LoggerFactory.getLogger(RepairController.class);

    @Autowired
    private RepairService repairService;

    @GetMapping("/page")
    public Result<IPage<Repair>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                      @RequestParam(defaultValue = "10") Integer pageSize,
                                      @RequestParam(required = false) String keyword) {
        return Result.success(repairService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<Repair> getById(@PathVariable Integer id) {
        return Result.success(repairService.getById(id));
    }

    /**
     * 查询当前用户的报修记录
     */
    @GetMapping("/my")
    public Result<List<Repair>> myRepairs(HttpServletRequest request) {
        String userType = (String) request.getAttribute("userType");
        Integer userId = (Integer) request.getAttribute("userId");
        return Result.success(repairService.findByReporter(userType, userId));
    }

    /**
     * 查询全部报修单（管理员）
     */
    @GetMapping("/all")
    public Result<List<Repair>> all() {
        return Result.success(repairService.findAllWithInfo());
    }

    /**
     * 提交报修
     */
    @PostMapping
    public Result<?> add(@RequestBody Repair repair, HttpServletRequest request) {
        String userType = (String) request.getAttribute("userType");
        Integer userId = (Integer) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");

        repair.setReporterType(userType);
        repair.setReporterId(userId);
        repair.setReporterName(username);

        repairService.add(repair);
        return Result.success("报修提交成功");
    }

    /**
     * 处理报修（管理员）
     */
    @PutMapping("/handle")
    public Result<?> handle(@RequestParam Integer id,
                            @RequestParam String status,
                            @RequestParam(required = false) String repairDesc,
                            HttpServletRequest request) {
        Integer handlerId = (Integer) request.getAttribute("userId");
        repairService.handle(id, status, repairDesc, handlerId);
        return Result.success("报修处理完成");
    }
}
