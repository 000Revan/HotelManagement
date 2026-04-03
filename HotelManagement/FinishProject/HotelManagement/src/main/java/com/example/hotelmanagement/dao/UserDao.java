package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface UserDao extends Mapper<User> {
    List<User> getAll();

    @Select("select * from user where `userName`=#{userName}")
    User findByUsername(@Param("userName") String userName);

    @Select("select * from user where `id` = #{id}")
    User findById(@Param("id")Integer id);

    List<User> findBySearch(@Param("search") User search);
}
