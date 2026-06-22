package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.dto.PasswordDTO;
import jmu.hxq.mcms.entity.Teacher;
import jmu.hxq.mcms.service.TeacherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 任课教师管理控制器
 */
@RestController
@RequestMapping("/teacher")
public class TeacherController {

    private static final Logger log = LoggerFactory.getLogger(TeacherController.class);

    @Autowired
    private TeacherService teacherService;

    @GetMapping("/page")
    public Result<IPage<Teacher>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize,
                                       @RequestParam(required = false) String keyword) {
        return Result.success(teacherService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(teacherService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Teacher> getById(@PathVariable Integer id) {
        return Result.success(teacherService.getById(id));
    }

    @PostMapping
    public Result<?> add(@RequestBody Teacher teacher) {
        teacherService.add(teacher);
        return Result.success("新增教师成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody Teacher teacher) {
        teacherService.update(teacher);
        return Result.success("更新教师成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        teacherService.delete(id);
        return Result.success("删除教师成功");
    }

    @PutMapping("/password")
    public Result<?> updatePassword(@Valid @RequestBody PasswordDTO passwordDTO,
                                    HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        teacherService.updatePassword(userId, passwordDTO.getOldPassword(), passwordDTO.getNewPassword());
        return Result.success("密码修改成功");
    }
}
