package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.entity.Room;
import com.example.hotelmanagement.entity.RoomType;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface RoomDao extends Mapper<Room> {

    List<Room> getAll();

    //根据房型和状态查找房间id
    List<Room> findAvailableRoomByTypeId(Integer typeId);

    //根据房型名称查询，查询跟参数相同的房型名称返回一个房型名称
    @Select("select * from room where `roomNumber`=#{roomNumber}")
    Room findByRoomNumber(@Param("roomNumber")Integer roomNumber);

    @Select("select * from room where `roomId` = #{roomId}")
    Room findById(@Param("roomId")Integer roomId);

    List<Room> findBySearch(@Param("search") Room search);

}
