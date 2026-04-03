package com.example.hotelmanagement.controller;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.entity.Admin;
import com.example.hotelmanagement.entity.User;
import com.example.hotelmanagement.exception.CustomException;
import com.example.hotelmanagement.service.AdminService;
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
@RequestMapping("/admin")
public class AdminController {
    @Resource
    AdminService adminService;

    @GetMapping("/alldata")
    public Result getData(){
        List<Admin>admins=adminService.GetAll();
//        if (admins.size()<3){
//            throw new CustomException(ResultCode.DATA_LESS);
//        }
//        //报错则不会继续执行
        return Result.success(admins);
    }


    //新增管理员接口
    @PostMapping
    public Result adminRegister(@RequestBody Admin admin){
        return Result.success(adminService.adminRegister(admin));
    }


    //编辑管理员信息接口
    @PostMapping("/edit")
    public Result adminEdit(@RequestBody Admin admin){

        return Result.success(adminService.adminEdit(admin));

    }

    //根据ID删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        adminService.delete(id);
        return Result.success();
    }

    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody Admin search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        return Result.success(adminService.findPage(search, pageNum, pageSize));
    }

    //通过excel批量导入
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        List<Admin> infoList = ExcelUtil.getReader(file.getInputStream()).readAll(Admin.class);
        if (!CollectionUtil.isEmpty(infoList)) {
            for (Admin info : infoList) {
                try {
                    adminService.adminRegister(info);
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
        List<Admin> all = adminService.GetAll();
        List<Map<String, Object>> list = new ArrayList<>(all.size());
        //2.校验是否有数据
        if (CollectionUtil.isEmpty(all)) {
            throw new CustomException(ResultCode.INFO_ISNULL);
        }
        for (Admin admin : all) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("用户名", admin.getUserName());
            row.put("密码", admin.getPassword());
            row.put("年龄", admin.getAge());
            row.put("性别", admin.getGender());
            row.put("手机号", admin.getPhone());
            row.put("邮箱", admin.getEmail());
            row.put("角色标识", admin.getRole());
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
