package com.example.hotelmanagement.controller;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.entity.User;
import com.example.hotelmanagement.exception.CustomException;
import com.example.hotelmanagement.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin/*跨域注解*/
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;

    @GetMapping("/alldata")
    public Result getData(){
        List<User>users=userService.GetAll();
        return Result.success(users);
    }

    @GetMapping("/{userId}")
    public Result getDataById(@PathVariable Integer userId){
        User users=userService.SelectById(userId);
        return Result.success(users);
    }

    //新增用户接口
    @PostMapping
    public Result userRegister2(@RequestBody User user){
        return Result.success(userService.userRegister2(user));
    }


    //编辑用户信息接口
    @PostMapping("/edit")
    public Result userEdit(@RequestBody User user){

        return Result.success(userService.userEdit(user));

    }

    //编辑用户头像接口
    @PostMapping("/editAvatar")
    public Result AvatarEdit(@RequestBody User user){
        return Result.success(userService.AvatarEdit(user));
    }

    //根据ID删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        userService.delete(id);
        return Result.success();
    }

    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody User search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        return Result.success(userService.findPage(search, pageNum, pageSize));
    }

    //通过excel批量导入
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        List<User> infoList = ExcelUtil.getReader(file.getInputStream()).readAll(User.class);
        if (!CollectionUtil.isEmpty(infoList)) {
            for (User info : infoList) {
                try {
                    userService.userRegister(info);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return Result.success();
    }

    //批量导出到excel
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        //1.拿到所有用户数据
        List<User> all = userService.GetAll();
        List<Map<String, Object>> list = new ArrayList<>(all.size());
        //2.校验是否有数据
        if (CollectionUtil.isEmpty(all)) {
            throw new CustomException(ResultCode.INFO_ISNULL);
        }
        for (User user : all) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("用户名", user.getUserName());
            row.put("密码", user.getPassword());
            row.put("年龄", user.getAge());
            row.put("性别", user.getGender());
            row.put("手机号", user.getPhone());
            row.put("邮箱", user.getEmail());
            row.put("角色标识", user.getRole());
            list.add(row);
        }
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(list, true);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition","attachment;filename=userInfoExcel.xlsx");
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        writer.close();
        IoUtil.close(System.out);
    }

}
