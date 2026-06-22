package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.dto.PasswordDTO;
import jmu.hxq.mcms.entity.StudentClass;
import jmu.hxq.mcms.service.StudentClassService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 学生班级管理控制器
 */
@RestController
@RequestMapping("/class")
public class StudentClassController {

    private static final Logger log = LoggerFactory.getLogger(StudentClassController.class);

    @Autowired
    private StudentClassService studentClassService;

    @GetMapping("/page")
    public Result<IPage<StudentClass>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize,
                                            @RequestParam(required = false) String keyword) {
        return Result.success(studentClassService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(studentClassService.listAll());
    }

    @GetMapping("/{id}")
    public Result<StudentClass> getById(@PathVariable Integer id) {
        return Result.success(studentClassService.getById(id));
    }

    @PostMapping
    public Result<?> add(@RequestBody StudentClass studentClass) {
        studentClassService.add(studentClass);
        return Result.success("新增班级成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody StudentClass studentClass) {
        studentClassService.update(studentClass);
        return Result.success("更新班级成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        studentClassService.delete(id);
        return Result.success("删除班级成功");
    }

    @PutMapping("/password")
    public Result<?> updatePassword(@Valid @RequestBody PasswordDTO passwordDTO,
                                    HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        studentClassService.updatePassword(userId, passwordDTO.getOldPassword(), passwordDTO.getNewPassword());
        return Result.success("密码修改成功");
    }
}
