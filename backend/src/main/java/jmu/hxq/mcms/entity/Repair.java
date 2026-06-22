package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 报修单实体类
 */
@TableName("repair")
public class Repair {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 报修单编号 */
    private String repairNo;

    /** 教室ID */
    private Integer classroomId;

    /** 设备ID */
    private Integer equipmentId;

    /** 故障描述 */
    private String faultDescription;

    /** 报修人类型(teacher/club/class) */
    private String reporterType;

    /** 报修人ID */
    private Integer reporterId;

    /** 报修人姓名 */
    private String reporterName;

    /** 报修人联系电话 */
    private String reporterPhone;

    /** 报修时间 */
    private LocalDateTime reportTime;

    /** 状态(待处理/处理中/已处理) */
    private String status;

    /** 审核时间 */
    private LocalDateTime auditTime;

    /** 维修时间 */
    private LocalDateTime repairTime;

    /** 维修描述 */
    private String repairDesc;

    /** 处理人管理员ID */
    private Integer handlerId;

    /** 报修图片URL */
    private String imageUrl;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 教室编号（非数据库字段） */
    @TableField(exist = false)
    private String roomNo;

    /** 设备名称（非数据库字段） */
    @TableField(exist = false)
    private String equipmentName;

    /** 处理人姓名（非数据库字段） */
    @TableField(exist = false)
    private String handlerName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getRepairNo() { return repairNo; }
    public void setRepairNo(String repairNo) { this.repairNo = repairNo; }
    public Integer getClassroomId() { return classroomId; }
    public void setClassroomId(Integer classroomId) { this.classroomId = classroomId; }
    public Integer getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Integer equipmentId) { this.equipmentId = equipmentId; }
    public String getFaultDescription() { return faultDescription; }
    public void setFaultDescription(String faultDescription) { this.faultDescription = faultDescription; }
    public String getReporterType() { return reporterType; }
    public void setReporterType(String reporterType) { this.reporterType = reporterType; }
    public Integer getReporterId() { return reporterId; }
    public void setReporterId(Integer reporterId) { this.reporterId = reporterId; }
    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
    public String getReporterPhone() { return reporterPhone; }
    public void setReporterPhone(String reporterPhone) { this.reporterPhone = reporterPhone; }
    public LocalDateTime getReportTime() { return reportTime; }
    public void setReportTime(LocalDateTime reportTime) { this.reportTime = reportTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getAuditTime() { return auditTime; }
    public void setAuditTime(LocalDateTime auditTime) { this.auditTime = auditTime; }
    public LocalDateTime getRepairTime() { return repairTime; }
    public void setRepairTime(LocalDateTime repairTime) { this.repairTime = repairTime; }
    public String getRepairDesc() { return repairDesc; }
    public void setRepairDesc(String repairDesc) { this.repairDesc = repairDesc; }
    public Integer getHandlerId() { return handlerId; }
    public void setHandlerId(Integer handlerId) { this.handlerId = handlerId; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
    public String getHandlerName() { return handlerName; }
    public void setHandlerName(String handlerName) { this.handlerName = handlerName; }
}
