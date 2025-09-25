package top.yclu.boot.redis.Controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.yclu.boot.redis.entity.LoginRequest;
import top.yclu.boot.redis.entity.LoginResponse;
import top.yclu.boot.redis.result.Result;
import top.yclu.boot.redis.service.LoginService;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class LoginController {
    private LoginService loginService;

    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = loginService.login(loginRequest);
        return Result.ok(loginResponse);
    }
}