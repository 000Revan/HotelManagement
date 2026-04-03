package com.example.hotelmanagement.controller;


import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.entity.Notices;
import com.example.hotelmanagement.service.NoticesService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin/*跨域注解*/
@RestController
@RequestMapping("/notices")
public class NoticesController {
    @Resource
    NoticesService noticesService;

    @GetMapping("/alldata")
    public Result getData(){
        List<Notices>notices2=noticesService.GetAll();
        return Result.success(notices2);
    }

    //新增公告接口
    @PostMapping
    public Result noticesRegister2(@RequestBody Notices notices){
        return Result.success(noticesService.add(notices));
    }


    //编辑公告接口
    @PostMapping("/edit")
    public Result noticesEdit(@RequestBody Notices notices){

        return Result.success(noticesService.noticesEdit(notices));

    }

    //根据ID删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        noticesService.delete(id);
        return Result.success();
    }

    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody Notices search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        return Result.success(noticesService.findPage(search, pageNum, pageSize));
    }

}
