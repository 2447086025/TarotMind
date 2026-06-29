package com.gyp.tarotmind.pojo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "登录响应数据")
public class LoginResponse {

    @Schema(description = "JWT令牌")
    private String token;

    @Schema(description = "用户信息")
    private UserInfo userInfo;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "用户详细信息")
    public static class UserInfo {

        @Schema(description = "用户ID")
        private Long userId;

        @Schema(description = "用户名（邮箱）")
        private String username;

        @Schema(description = "用户昵称")
        private String nickname;

        @Schema(description = "用户角色")
        private String role;
    }
}
