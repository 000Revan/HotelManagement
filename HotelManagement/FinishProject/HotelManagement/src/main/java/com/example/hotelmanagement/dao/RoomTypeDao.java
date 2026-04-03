package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface RoomTypeDao extends Mapper<RoomType> {

    List<RoomType> getAll();
    //根据房型名称查询，查询跟参数相同的房型名称返回一个房型名称
    @Select("select * from roomtype where `typeName`=#{typeName}")
    RoomType findByRoomTypename(@Param("typeName")String typeName);

    @Select("select * from roomtype where `typeId` = #{typeId}")
    RoomType findById(@Param("typeId")Integer typeId);

    List<RoomType> findBySearch(@Param("search") RoomType search);


}
