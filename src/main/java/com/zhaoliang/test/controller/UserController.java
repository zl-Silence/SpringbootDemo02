package com.zhaoliang.test.controller;

import com.zhaoliang.test.pojo.User;
import com.zhaoliang.test.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/select")
    //有时如果编译参数名没保留，Spring 可能绑定不到（不同环境/编译选项会出差异）。
    /**
            public User selectUserById(int id) {
                return userService.selectUserById(id);
            }
     */
    //稳妥写法：
    public User selectUserById(@RequestParam("id") Integer id) {
        return userService.selectUserById(id);
    }


}
