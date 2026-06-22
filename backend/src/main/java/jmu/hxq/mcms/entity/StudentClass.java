package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 学生班级实体类
 */
@TableName("student_class")
public class StudentClass {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 班级编号 */
    private String classNo;

    /** 所属院系 */
    private String department;

    /** 登录密码 */
    private String password;

    /** 专业 */
    private String major;

    /** 年级 */
    private String grade;

    /** 班长姓名 */
    private String monitor;

    /** 班长手机号 */
    private String monitorPhone;

    /** 状态(1=启用,0=禁用) */
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getClassNo() { return classNo; }
    public void setClassNo(String classNo) { this.classNo = classNo; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getMonitor() { return monitor; }
    public void setMonitor(String monitor) { this.monitor = monitor; }
    public String getMonitorPhone() { return monitorPhone; }
    public void setMonitorPhone(String monitorPhone) { this.monitorPhone = monitorPhone; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
