package jmu.hxq.mcms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jmu.hxq.mcms.common.BusinessException;
import jmu.hxq.mcms.entity.Classroom;
import jmu.hxq.mcms.mapper.ClassroomMapper;
import jmu.hxq.mcms.service.ClassroomService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 教室服务实现
 */
@Service
public class ClassroomServiceImpl implements ClassroomService {

    private static final Logger log = LoggerFactory.getLogger(ClassroomServiceImpl.class);

    @Autowired
    private ClassroomMapper classroomMapper;

    @Override
    public IPage<Classroom> pageQuery(Integer pageNum, Integer pageSize, String keyword) {
        LambdaQueryWrapper<Classroom> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Classroom::getRoomNo, keyword)
                    .or().like(Classroom::getCampus, keyword)
                    .or().like(Classroom::getBuilding, keyword);
        }
        wrapper.orderByDesc(Classroom::getId);
        return classroomMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<Classroom> listAll() {
        return classroomMapper.selectList(null);
    }

    @Override
    public Classroom getById(Integer id) {
        return classroomMapper.selectById(id);
    }

    @Override
    public boolean add(Classroom classroom) {
        Classroom exist = classroomMapper.findByRoomNo(classroom.getRoomNo());
        if (exist != null) {
            throw new BusinessException("教室编号【" + classroom.getRoomNo() + "】已存在");
        }
        if (classroom.getStatus() == null) {
            classroom.setStatus("可用");
        }
        int rows = classroomMapper.insert(classroom);
        log.info("新增教室: {}, 影响行数: {}", classroom.getRoomNo(), rows);
        return rows > 0;
    }

    @Override
    public boolean update(Classroom classroom) {
        Classroom old = classroomMapper.selectById(classroom.getId());
        if (old == null) {
            throw new BusinessException("教室不存在");
        }
        if (StringUtils.hasText(classroom.getRoomNo()) && !classroom.getRoomNo().equals(old.getRoomNo())) {
            Classroom exist = classroomMapper.findByRoomNo(classroom.getRoomNo());
            if (exist != null) {
                throw new BusinessException("教室编号【" + classroom.getRoomNo() + "】已被使用");
            }
        }
        int rows = classroomMapper.updateById(classroom);
        log.info("更新教室: {}, 影响行数: {}", classroom.getId(), rows);
        return rows > 0;
    }

    @Override
    public boolean delete(Integer id) {
        Classroom classroom = classroomMapper.selectById(id);
        if (classroom == null) {
            throw new BusinessException("教室不存在");
        }
        int rows = classroomMapper.deleteById(id);
        log.info("删除教室: {}, 影响行数: {}", id, rows);
        return rows > 0;
    }

    @Override
    public List<Classroom> findAvailable(Integer dayOfWeek, String timeSlot) {
        if (dayOfWeek == null || dayOfWeek < 1 || dayOfWeek > 7) {
            throw new BusinessException("请选择有效的星期(1-7)");
        }
        if (!StringUtils.hasText(timeSlot)) {
            throw new BusinessException("请选择节次");
        }
        return classroomMapper.findAvailableRooms(dayOfWeek, timeSlot);
    }

    @Override
    public String importExcel(String filePath) {
        List<Classroom> list = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        StringBuilder failMsg = new StringBuilder();

        try (Workbook workbook = new XSSFWorkbook(new FileInputStream(filePath))) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                try {
                    Classroom classroom = new Classroom();
                    classroom.setRoomNo(getCellStringValue(row.getCell(0)));
                    classroom.setCampus(getCellStringValue(row.getCell(1)));
                    classroom.setBuilding(getCellStringValue(row.getCell(2)));
                    classroom.setCapacity((int) Double.parseDouble(getCellStringValue(row.getCell(3))));
                    classroom.setStatus(getCellStringValue(row.getCell(4)));

                    if (classroomMapper.findByRoomNo(classroom.getRoomNo()) != null) {
                        failCount++;
                        failMsg.append("第").append(i + 1).append("行: 教室编号已存在; ");
                        continue;
                    }
                    classroomMapper.insert(classroom);
                    successCount++;
                } catch (Exception e) {
                    failCount++;
                    failMsg.append("第").append(i + 1).append("行: ").append(e.getMessage()).append("; ");
                }
            }
        } catch (IOException e) {
            log.error("Excel导入失败", e);
            throw new BusinessException("Excel导入失败: " + e.getMessage());
        }

        String result = "导入完成，成功: " + successCount + "条，失败: " + failCount + "条";
        if (failMsg.length() > 0) {
            result += "。失败详情: " + failMsg.toString();
        }
        log.info(result);
        return result;
    }

    @Override
    public String exportExcel(List<Classroom> classrooms) {
        String fileName = "教室信息_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + ".xlsx";
        String dir = System.getProperty("user.dir") + "/uploads/";
        java.io.File dirFile = new java.io.File(dir);
        if (!dirFile.exists()) dirFile.mkdirs();
        String filePath = dir + fileName;

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("教室信息");
            // 创建表头
            String[] headers = {"教室编号", "所在校区", "所属建筑", "座位数", "状态", "描述"};
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                CellStyle style = workbook.createCellStyle();
                Font font = workbook.createFont();
                font.setBold(true);
                style.setFont(font);
                cell.setCellStyle(style);
            }
            // 填充数据
            for (int i = 0; i < classrooms.size(); i++) {
                Row row = sheet.createRow(i + 1);
                Classroom c = classrooms.get(i);
                row.createCell(0).setCellValue(c.getRoomNo());
                row.createCell(1).setCellValue(c.getCampus() != null ? c.getCampus() : "");
                row.createCell(2).setCellValue(c.getBuilding() != null ? c.getBuilding() : "");
                row.createCell(3).setCellValue(c.getCapacity());
                row.createCell(4).setCellValue(c.getStatus());
                row.createCell(5).setCellValue(c.getDescription() != null ? c.getDescription() : "");
            }
            // 自适应列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (IOException e) {
            log.error("Excel导出失败", e);
            throw new BusinessException("Excel导出失败: " + e.getMessage());
        }

        log.info("Excel导出成功: {}", filePath);
        return "/uploads/" + fileName;
    }

    private String getCellStringValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
            default: return "";
        }
    }
}
