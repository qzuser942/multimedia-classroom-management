package jmu.hxq.mcms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import jmu.hxq.mcms.common.Result;
import jmu.hxq.mcms.entity.Equipment;
import jmu.hxq.mcms.service.EquipmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 多媒体设备管理控制器
 */
@RestController
@RequestMapping("/equipment")
public class EquipmentController {

    private static final Logger log = LoggerFactory.getLogger(EquipmentController.class);

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping("/page")
    public Result<IPage<Equipment>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String keyword) {
        return Result.success(equipmentService.pageQuery(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(equipmentService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Equipment> getById(@PathVariable Integer id) {
        return Result.success(equipmentService.getById(id));
    }

    /**
     * 根据教室查询设备
     */
    @GetMapping("/classroom/{classroomId}")
    public Result<?> findByClassroom(@PathVariable Integer classroomId) {
        return Result.success(equipmentService.findByClassroomId(classroomId));
    }

    @PostMapping
    public Result<?> add(@RequestBody Equipment equipment) {
        equipmentService.add(equipment);
        return Result.success("新增设备成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody Equipment equipment) {
        equipmentService.update(equipment);
        return Result.success("更新设备成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        equipmentService.delete(id);
        return Result.success("删除设备成功");
    }
}
