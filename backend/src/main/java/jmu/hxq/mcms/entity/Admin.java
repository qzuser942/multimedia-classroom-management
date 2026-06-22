package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 管理员实体类
 */
@TableName("admin")
public class Admin {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 职工号 */
    private String adminNo;

    /** 姓名 */
    private String name;

    /** 登录密码 */
    private String password;

    /** 联系方式 */
    private String phone;

    /** 是否超级管理员(1=是,0=否) */
    private Integer superAdmin;

    /** 状态(1=启用,0=禁用) */
    private Integer status;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // getters & setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getAdminNo() { return adminNo; }
    public void setAdminNo(String adminNo) { this.adminNo = adminNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getSuperAdmin() { return superAdmin; }
    public void setSuperAdmin(Integer superAdmin) { this.superAdmin = superAdmin; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
