package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.entity.Notices;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface NoticesDao extends Mapper<Notices> {
    @Select("select * from notices where `id` = #{id}")
    Notices findById(@Param("id")Integer id);

    List<Notices> findBySearch(@Param("search") Notices search);
}
