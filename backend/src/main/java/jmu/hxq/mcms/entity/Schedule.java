package jmu.hxq.mcms.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 课表（排课）实体类
 */
@TableName("schedule")
public class Schedule {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /** 课程编号 */
    private String courseNo;

    /** 课程名称 */
    private String courseName;

    /** 所属院系 */
    private String department;

    /** 开设专业 */
    private String major;

    /** 上课班级(多个用逗号分隔) */
    private String className;

    /** 学生人数 */
    private Integer studentCount;

    /** 课程总周数 */
    private Integer totalWeeks;

    /** 单双周类型(全周/单周/双周) */
    private String weekType;

    /** 星期几(1-7) */
    private Integer dayOfWeek;

    /** 上课节次 */
    private String timeSlot;

    /** 任课教师ID */
    private Integer teacherId;

    /** 教室ID */
    private Integer classroomId;

    /** 学期 */
    private String semester;

    /** 学年 */
    private String academicYear;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 教师姓名（非数据库字段） */
    @TableField(exist = false)
    private String teacherName;

    /** 教室编号（非数据库字段） */
    @TableField(exist = false)
    private String roomNo;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCourseNo() { return courseNo; }
    public void setCourseNo(String courseNo) { this.courseNo = courseNo; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public Integer getStudentCount() { return studentCount; }
    public void setStudentCount(Integer studentCount) { this.studentCount = studentCount; }
    public Integer getTotalWeeks() { return totalWeeks; }
    public void setTotalWeeks(Integer totalWeeks) { this.totalWeeks = totalWeeks; }
    public String getWeekType() { return weekType; }
    public void setWeekType(String weekType) { this.weekType = weekType; }
    public Integer getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(Integer dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public Integer getTeacherId() { return teacherId; }
    public void setTeacherId(Integer teacherId) { this.teacherId = teacherId; }
    public Integer getClassroomId() { return classroomId; }
    public void setClassroomId(Integer classroomId) { this.classroomId = classroomId; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
}
