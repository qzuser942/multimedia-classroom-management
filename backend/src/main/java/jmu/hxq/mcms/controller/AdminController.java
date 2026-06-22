package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.dto.PasswordDTO;
import jmu.hxq.mcms.entity.Admin;
import jmu.hxq.mcms.service.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 管理员管理控制器
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    private static final Logger log = LoggerFactory.getLogger(AdminController.class);

    @Autowired
    private AdminService adminService;

    /**
     * 分页查询管理员
     */
    @GetMapping("/page")
    public Result<IPage<Admin>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                     @RequestParam(defaultValue = "10") Integer pageSize,
                                     @RequestParam(required = false) String keyword) {
        return Result.success(adminService.pageQuery(pageNum, pageSize, keyword));
    }

    /**
     * 查询所有管理员
     */
    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(adminService.listAll());
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/{id}")
    public Result<Admin> getById(@PathVariable Integer id) {
        return Result.success(adminService.getById(id));
    }

    /**
     * 新增管理员
     */
    @PostMapping
    public Result<?> add(@RequestBody Admin admin) {
        adminService.add(admin);
        return Result.success("新增管理员成功");
    }

    /**
     * 更新管理员
     */
    @PutMapping
    public Result<?> update(@RequestBody Admin admin) {
        adminService.update(admin);
        return Result.success("更新管理员成功");
    }

    /**
     * 删除管理员
     */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        adminService.delete(id);
        return Result.success("删除管理员成功");
    }

    /**
     * 修改密码
     */
    @PutMapping("/password")
    public Result<?> updatePassword(@Valid @RequestBody PasswordDTO passwordDTO,
                                    HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        adminService.updatePassword(userId, passwordDTO.getOldPassword(), passwordDTO.getNewPassword());
        return Result.success("密码修改成功");
    }
}
