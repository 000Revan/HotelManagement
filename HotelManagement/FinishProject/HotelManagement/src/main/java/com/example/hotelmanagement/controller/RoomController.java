package com.example.hotelmanagement.controller;


import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.entity.Room;
import com.example.hotelmanagement.service.RoomService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin/*跨域注解*/
@RestController
@RequestMapping("/room")
public class RoomController {
    @Resource
    RoomService roomService;

    //查询所有数据
    @GetMapping("/alldata")
    public Result getData(){
        List<Room>room=roomService.GetAll();
        return Result.success(room);
    }

    //查询空闲房间
    @PostMapping("/available/{getTypeId}")
    public Result findAvailableRooms(@PathVariable String getTypeId) {
        Integer typeId=Integer.valueOf(getTypeId);
        List<Room>room=roomService.findAvailableRooms(typeId);
        return Result.success(room);
    }
    // 更新房间状态
    @PostMapping("/updateStatus/{roomId}/{status}")
    public Result updateRoomStatus(@PathVariable Integer roomId, @PathVariable String status) {
        return Result.success(roomService.updateRoomStatus(roomId, status));
    }

    //新增房型
    @PostMapping
    public Result roomAdd(@RequestBody Room room){

        return Result.success(roomService.roomAdd(room));

    }

    //编辑房型信息
    @PostMapping("/edit")
    public Result roomEdit(@RequestBody Room room){
        return Result.success(roomService.roomEdit(room));
    }

    //根据id删除
    @DeleteMapping("/{roomId}")
    public Result delete(@PathVariable Integer roomId) {
        roomService.delete(roomId);
        return Result.success();
    }

    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody Room search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        return Result.success(roomService.findPage(search, pageNum, pageSize));
    }

}
