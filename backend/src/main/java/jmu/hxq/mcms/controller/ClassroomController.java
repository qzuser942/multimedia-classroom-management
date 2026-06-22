package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.Classroom;
import jmu.hxq.mcms.service.ClassroomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

/**
 * 教室管理控制器
 */
@RestController
@RequestMapping("/classroom")
public class ClassroomController {

    private static final Logger log = LoggerFactory.getLogger(ClassroomController.class);

    @Autowired
    private ClassroomService classroomService;

    @GetMapping("/page")
    public Result<IPage<Classroom>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String keyword) {
        return Result.success(classroomService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<List<Classroom>> list() {
        return Result.success(classroomService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Classroom> getById(@PathVariable Integer id) {
        return Result.success(classroomService.getById(id));
    }

    @PostMapping
    public Result<?> add(@RequestBody Classroom classroom) {
        classroomService.add(classroom);
        return Result.success("新增教室成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody Classroom classroom) {
        classroomService.update(classroom);
        return Result.success("更新教室成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        classroomService.delete(id);
        return Result.success("删除教室成功");
    }

    /**
     * 查询空闲教室
     */
    @GetMapping("/available")
    public Result<List<Classroom>> findAvailable(@RequestParam Integer dayOfWeek,
                                                 @RequestParam String timeSlot) {
        return Result.success(classroomService.findAvailable(dayOfWeek, timeSlot));
    }

    /**
     * Excel导入教室
     */
    @PostMapping("/import")
    public Result<String> importExcel(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.badRequest("上传文件不能为空");
        }
        String dir = System.getProperty("user.dir") + "/uploads/";
        File dirFile = new File(dir);
        if (!dirFile.exists()) dirFile.mkdirs();

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        String filePath = dir + fileName;
        try {
            file.transferTo(new File(filePath));
        } catch (IOException e) {
            log.error("文件上传失败", e);
            return Result.serverError("文件上传失败");
        }

        String result = classroomService.importExcel(filePath);
        return Result.success(result);
    }

    /**
     * Excel导出教室
     */
    @GetMapping("/export")
    public Result<String> exportExcel() {
        List<Classroom> list = classroomService.listAll();
        String fileUrl = classroomService.exportExcel(list);
        return Result.success("导出成功", fileUrl);
    }
}
