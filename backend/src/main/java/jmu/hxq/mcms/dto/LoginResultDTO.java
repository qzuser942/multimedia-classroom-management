package jmu.hxq.mcms.dto;

/**
 * 登录成功响应DTO
 */
public class LoginResultDTO {

    private String token;
    private Integer userId;
    private String userType;
    private String username;
    private String realName;

    public LoginResultDTO(String token, Integer userId, String userType, String username, String realName) {
        this.token = token;
        this.userId = userId;
        this.userType = userType;
        this.username = username;
        this.realName = realName;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
}
