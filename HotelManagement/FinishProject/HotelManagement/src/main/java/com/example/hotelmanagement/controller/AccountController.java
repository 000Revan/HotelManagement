package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.Admin;
import com.example.hotelmanagement.entity.User;
import com.example.hotelmanagement.service.AdminService;
import com.example.hotelmanagement.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/account")
public class AccountController {
    @Resource
    AdminService adminService;

    @Resource
    UserService userService;


    //注册接口
    @PostMapping("/register")
    public Result accountRegister(@RequestBody Account account){
        Integer role=account.getRole();
        Account login = new Account(); // 定义一个Account类的login,用于返回给前端
        if ( role==2){ //用户注册
            User user = new User();
            BeanUtils.copyProperties(account,user);
            login = userService.userRegister(user);
        }
        return Result.success(login);
    }

    //登录接口
    @PostMapping("/login")
    public Result accountLogin(@RequestBody Account account){
        Integer role =account.getRole();
        Account login = new Account(); // 定义一个Account类的login,用于返回给前端
        //如果登录角色为1，去管理员表核对
        if(role==1){
            Admin admin=new Admin();//创建一个管理员类admin
            BeanUtils.copyProperties(account,admin);//把父类的属性拷贝到admin
            login = adminService.adminLogin(admin); //调用服务层的登录逻辑
        }
        //如果登录角色为2，去普通用户表核对
        if(role==2){
            User user=new User();
            BeanUtils.copyProperties(account,user);
            login=userService.userLogin(user);
        }

        //生成token,调用JwtToken中的token生成方法
        String token = JwtTokenUtils.genToken(login.getId() + "-" + login.getRole(), login.getPassword());
        //创建一个键值对map集合，把token和user塞进去，返回给前端
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user", login);
        return Result.success(map); //装好数据后，把map结合返回给前端
    }



}
