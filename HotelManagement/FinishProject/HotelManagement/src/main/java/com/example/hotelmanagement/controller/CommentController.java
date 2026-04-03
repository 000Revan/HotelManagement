package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.common.Result;
import com.example.hotelmanagement.entity.Comment;
import com.example.hotelmanagement.service.CommentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/comment")
public class CommentController {
    @Resource
    CommentService commentService;


    //    查询所有数据
    @GetMapping("/{typeId}")
    public Result getData(@PathVariable Integer typeId){
        return Result.success(commentService.findAll(typeId));
    }

    /**
     * 新增评论接口
     */
    @PostMapping
    public Result commentRegister(@RequestBody Comment comment){

        return Result.success(commentService.add(comment));

    }

    /**
     * 描述：根据ID删除
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        commentService.delete(id);
        return Result.success();
    }

    /**
     * 描述：分页查询
     */
    @PostMapping("/page")
    public Result page(@RequestBody Comment search,
                       @RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "6") Integer pageSize) {
        return Result.success(commentService.findPage(search, pageNum, pageSize));
    }





}