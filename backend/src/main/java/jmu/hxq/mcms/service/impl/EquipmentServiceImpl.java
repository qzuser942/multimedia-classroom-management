package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Classroom;
import jmu.hxq.mcms.entity.Equipment;
import jmu.hxq.mcms.mapper.ClassroomMapper;
import jmu.hxq.mcms.mapper.EquipmentMapper;
import jmu.hxq.mcms.service.EquipmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 多媒体设备服务实现
 */
@Service
public class EquipmentServiceImpl implements EquipmentService {

    private static final Logger log = LoggerFactory.getLogger(EquipmentServiceImpl.class);

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Autowired
    private ClassroomMapper classroomMapper;

    @Override
    public IPage<Equipment> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Equipment::getEquipmentName, keyword)
                    .or().like(Equipment::getEquipmentNo, keyword);
        }
        wrapper.orderByDesc(Equipment::getId);
        IPage<Equipment> page = equipmentMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        // 填充教室名称
        for (Equipment eq : page.getRecords()) {
            if (eq.getClassroomId() != null) {
                Classroom room = classroomMapper.selectById(eq.getClassroomId());
                if (room != null) {
                    eq.setClassroomName(room.getRoomNo());
                }
            }
        }
        return page;
    }

    @Override
    public List<Equipment> listAll() {
        List<Equipment> list = equipmentMapper.selectList(null);
        for (Equipment eq : list) {
            if (eq.getClassroomId() != null) {
                Classroom room = classroomMapper.selectById(eq.getClassroomId());
                if (room != null) {
                    eq.setClassroomName(room.getRoomNo());
                }
            }
        }
        return list;
    }

    @Override
    public Equipment getById(Integer id) {
        Equipment eq = equipmentMapper.selectById(id);
        if (eq != null && eq.getClassroomId() != null) {
            Classroom room = classroomMapper.selectById(eq.getClassroomId());
            if (room != null) {
                eq.setClassroomName(room.getRoomNo());
            }
        }
        return eq;
    }

    @Override
    public boolean add(Equipment equipment) {
        if (equipment.getStatus() == null) {
            equipment.setStatus("正常");
        }
        int rows = equipmentMapper.insert(equipment);
        log.info("新增设备: {}, 影响行数: {}", equipment.getEquipmentNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Equipment equipment) {
        Equipment old = equipmentMapper.selectById(equipment.getId());
        if (old == null) {
            throw new BusinessException("设备不存在");
        }
        int rows = equipmentMapper.updateById(equipment);
        log.info("更新设备: {}, 影响行数: {}", equipment.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Equipment equipment = equipmentMapper.selectById(id);
        if (equipment == null) {
            throw new BusinessException("设备不存在");
        }
        int rows = equipmentMapper.deleteById(id);
        log.info("删除设备: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public List<Equipment> findByClassroomId(Integer classroomId) {
        return equipmentMapper.findByClassroomId(classroomId);
    }
}
