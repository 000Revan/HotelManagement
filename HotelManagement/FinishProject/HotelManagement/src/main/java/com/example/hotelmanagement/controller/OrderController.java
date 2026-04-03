package com.example.hotelmanagement.controller;


import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.entity.Order;
import com.example.hotelmanagement.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin/*跨域注解*/
@RestController
@RequestMapping("/orders")
public class OrderController {
    @Resource
    OrderService orderService;

    //查询所有数据
    @GetMapping("/alldata")
    public Result getData() {
        List<Order> order = orderService.GetAll();
        return Result.success(order);
    }

    //查询typeId
    @PostMapping("/typeId")
    public Result getTypeId(@PathVariable Integer typeId) {
        return Result.success(orderService.getTypeId(typeId));
    }

    //新增订单
    @PostMapping
    public Result orderAdd(@RequestBody Order order) {
        return Result.success(orderService.orderAdd(order));
    }


    //根据id删除
    @DeleteMapping("/{orderId}")
    public Result delete(@PathVariable Integer orderId) {
        orderService.delete(orderId);
        return Result.success();
    }

    //分页查询
    @PostMapping("/page")
    public Result page(@RequestBody Order search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        return Result.success(orderService.findPage(search, pageNum, pageSize));
    }

    //
    //分页查询
    /*@PostMapping("/pageByUser")
    public Result pageByUser(@RequestBody Map<String, Object> requestBody,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "8") Integer pageSize) {
        // 从请求体中提取参数
        Integer userId = Integer.parseInt(requestBody.get("userId").toString());

        // 创建Order对象并设置属性
        Order search = new Order();
        if (requestBody.get("typeId") != null) {
            search.setTypeId(Integer.parseInt(requestBody.get("typeId").toString()));
        }
        // 可以继续设置其他搜索条件属性
        return Result.success(orderService.findPageByUser(userId, search, pageNum, pageSize));
    }*/
    @PostMapping("/pageByUser")
    public Result pageByUser(
            @RequestBody Map<String, Object> params // 改为接收请求体
    ) {
        // 从params中提取各个参数
        Integer userId = (Integer) params.get("userId");
        Integer pageNum = params.get("pageNum") != null ? (Integer) params.get("pageNum") : 1;
        Integer pageSize = params.get("pageSize") != null ? (Integer) params.get("pageSize") : 6;

        Order search = new Order();
        if (params.get("search") != null) {
            Map<String, Object> searchMap = (Map<String, Object>) params.get("search");
            if (searchMap.get("typeId") != null) {
                search.setTypeId(Integer.valueOf(searchMap.get("typeId").toString()));
            }
        }

        return Result.success(orderService.findPageByUser(userId, search, pageNum, pageSize));
    }
}
