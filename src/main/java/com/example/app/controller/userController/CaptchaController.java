package com.example.app.controller.userController;

import com.example.app.common.dto.Result;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/captcha")
public class CaptchaController {
    private final Random random = new Random();
    // 验证误差（像素）
    private static final int ALLOW_OFFSET = 6;

    @RequestMapping("/init")
    public Result<Map<String,Object>> initCaptche(HttpSession session){
        System.out.println("------initCaptche------");

        Map<String,Object> res = new HashMap<>();
        int x = 40 + random.nextInt(200);
        int y = 20 + random.nextInt(110);

        session.setAttribute("captchaX",x);
        res.put("x",x);
        res.put("y",y);
        return Result.success(res);
    }


    @RequestMapping("/check")
    public Result<Map<String,Object>> checkCaptha(@RequestParam int x,HttpSession session){
        System.out.println("------checkCaptha------");

        Map<String,Object> res = new HashMap<>();
        Integer targetX = (Integer) session.getAttribute("captchaX");

        if (targetX == null){
            return Result.error(400,"验证已过期，请刷新");
        }

        // 验证位置
        if (Math.abs(x - targetX) <= ALLOW_OFFSET) {
            res.put("code", 200);
            res.put("msg", "验证成功");
            session.removeAttribute("captchaX");
            return Result.success(res);
        } else {
            res.put("code", 500);
            return Result.error(500,"验证失败，请重试");
        }
    }



















}
