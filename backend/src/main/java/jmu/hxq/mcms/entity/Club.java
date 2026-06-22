package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 学生社团实体类
 */
@TableName("club")
public class Club {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 社团编号 */
    private String clubNo;

    /** 社团名称 */
    private String clubName;

    /** 登录密码 */
    private String password;

    /** 负责人 */
    private String leader;

    /** 负责人手机号 */
    private String leaderPhone;

    /** 社团简介 */
    private String description;

    /** 状态(1=启用,0=禁用) */
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getClubNo() { return clubNo; }
    public void setClubNo(String clubNo) { this.clubNo = clubNo; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getLeader() { return leader; }
    public void setLeader(String leader) { this.leader = leader; }
    public String getLeaderPhone() { return leaderPhone; }
    public void setLeaderPhone(String leaderPhone) { this.leaderPhone = leaderPhone; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
