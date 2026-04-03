package com.example.hotelmanagement.controller;


import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.service.RoomTypeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin/*跨域注解*/
@RestController
@RequestMapping("/roomtype")
public class RoomTypeController {
    @Resource
    RoomTypeService roomTypeService;

    //查询所有数据
    @GetMapping("/alldata")
    public Result getData(){
        List<RoomType>roomType=roomTypeService.GetAll();
        return Result.success(roomType);
    }

    //查询typeId同行数据
    @PostMapping ("/{getId}")
    public Result getById(@PathVariable String getId) {
        RoomType roomType = roomTypeService.findById(Integer.valueOf(getId));
        return Result.success(roomType);
    }

    //新增房型
    @PostMapping
    public Result roomTypeAdd(@RequestBody RoomType roomType){

        return Result.success(roomTypeService.roomTypeAdd(roomType));

    }

    //编辑房型信息
    @PostMapping("/edit")
    public Result roomTypeEdit(@RequestBody RoomType roomType){
        return Result.success(roomTypeService.roomTypeEdit(roomType));
    }

    //根据id删除
    @DeleteMapping("/{typeId}")
    public Result delete(@PathVariable Integer typeId) {
        roomTypeService.delete(typeId);
        return Result.success();
    }


    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody RoomType search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "6") Integer pageSize) {
        return Result.success(roomTypeService.findPage(search, pageNum, pageSize));
    }


}
