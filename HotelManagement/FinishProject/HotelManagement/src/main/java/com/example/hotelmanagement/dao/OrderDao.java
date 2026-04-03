package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.entity.Order;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface OrderDao extends Mapper<Order> {

    List<Order> getAll();

    //根据房型名称查询，查询跟参数相同的房型名称返回一个房型名称
    @Select("select * from orders where `typeId`=#{typeId}")
    Order getTypeId(@Param("typeId")Integer typeId);

    @Select("select * from orders where `orderId` = #{orderId}")
    Order findById(@Param("orderId")Integer orderId);

    List<Order> findBySearch(@Param("search") Order search);

    List<Order> findBySearch2(@Param("userId")Integer userId,@Param("search") Order search);



}
