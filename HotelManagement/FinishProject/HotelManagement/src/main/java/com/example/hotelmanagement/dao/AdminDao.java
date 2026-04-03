package com.example.hotelmanagement.dao;


import com.example.hotelmanagement.entity.Admin;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface AdminDao extends Mapper<Admin> {
    List<Admin> getAll();

    @Select("select * from admin where `userName`=#{userName}")
    Admin findByUsername(@Param("userName")String userName);

    @Select("select * from admin where `id` = #{id}")
    Admin findById(@Param("id")Integer id);

    List<Admin> findBySearch(@Param("search") Admin search);
}
