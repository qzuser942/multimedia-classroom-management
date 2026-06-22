package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 临时使用申请表实体类
 */
@TableName("application")
public class Application {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 申请编号 */
    private String appNo;

    /** 申请主体类型(teacher/club/class) */
    private String applicantType;

    /** 申请主体ID */
    private Integer applicantId;

    /** 申请人/社团/班级名称 */
    private String applicantName;

    /** 使用用途 */
    private String purpose;

    /** 用途备注 */
    private String usageDesc;

    /** 申请教室ID */
    private Integer classroomId;

    /** 申请类型(临时使用/调换课) */
    private String applyType;

    /** 使用周次 */
    private Integer week;

    /** 使用星期(1-7) */
    private Integer dayOfWeek;

    /** 使用节次 */
    private String timeSlot;

    /** 状态(待审核/已批准/已拒绝) */
    private String status;

    /** 审核意见 */
    private String auditComment;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 教室编号（非数据库字段） */
    @TableField(exist = false)
    private String roomNo;

    /** 教室名称（非数据库字段，如"A101"完整显示） */
    @TableField(exist = false)
    private String classroomName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getAppNo() { return appNo; }
    public void setAppNo(String appNo) { this.appNo = appNo; }
    public String getApplicantType() { return applicantType; }
    public void setApplicantType(String applicantType) { this.applicantType = applicantType; }
    public Integer getApplicantId() { return applicantId; }
    public void setApplicantId(Integer applicantId) { this.applicantId = applicantId; }
    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public String getUsageDesc() { return usageDesc; }
    public void setUsageDesc(String usageDesc) { this.usageDesc = usageDesc; }
    public Integer getClassroomId() { return classroomId; }
    public void setClassroomId(Integer classroomId) { this.classroomId = classroomId; }
    public String getApplyType() { return applyType; }
    public void setApplyType(String applyType) { this.applyType = applyType; }
    public Integer getWeek() { return week; }
    public void setWeek(Integer week) { this.week = week; }
    public Integer getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(Integer dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAuditComment() { return auditComment; }
    public void setAuditComment(String auditComment) { this.auditComment = auditComment; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getClassroomName() { return classroomName; }
    public void setClassroomName(String classroomName) { this.classroomName = classroomName; }
}
