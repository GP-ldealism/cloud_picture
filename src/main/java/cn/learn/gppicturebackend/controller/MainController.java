package cn.learn.gppicturebackend.controller;

import cn.learn.gppicturebackend.common.BaseResponse;
import cn.learn.gppicturebackend.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName MainController
 * @Description 健康检查
 * @Author He Guoping
 * @Date 2026/1/1 14:37
 * @Version JDK17
 */
@RestController
@RequestMapping("/")
public class MainController {
    @GetMapping("/health")
    public BaseResponse<String> health() {
        return ResultUtils.success("ok");
    }
    @GetMapping("/hello")
    public BaseResponse<String> hello() {
//        int a = 5 / 0;
        return ResultUtils.success("null");
    }
}
