package com.example.hotelmanagement.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.RoomTypeDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomTypeService {
    @Resource
    private RoomTypeDao roomTypeDao;

    public List<RoomType> GetAll(){
        return roomTypeDao.getAll();
    }

    //新增
    public RoomType roomTypeAdd(RoomType roomType) {
        // 插入数据库前做一下房型名称唯一性校验，
        String typeName = roomType.getTypeName();
        // 先拿到用户输入的房型名称
        RoomType dbType = roomTypeDao.findByRoomTypename(typeName);
        if (ObjectUtil.isNotEmpty(dbType)){
            throw new CustomException(ResultCode.ROOM_TYPE_NAME_EXIST_ERROR);
        }
        //先校验房型名称是不是为空： 如果为空，抛出异常
        if (ObjectUtil.isEmpty(typeName)){
            throw new CustomException(ResultCode.ROOM_TYPE_NAME_ISNULL);
        }
        //默认图片
        if (ObjectUtil.isEmpty(roomType.getRoomImage())) {
            roomType.setRoomImage("http://localhost:9090/files/defaultRoomType.png");
        }
        //不存在则用insertSelective方法写入数据库，
        roomTypeDao.insertSelective(roomType);
        return roomType;
    }


    public RoomType findById(Integer typeId) {
        return roomTypeDao.findById(typeId);
    }




    public PageInfo<RoomType> findPage(RoomType search, Integer pageNum, Integer pageSize) {
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        PageHelper.startPage(pageNum, pageSize);
        List<RoomType> all = findByCondition(search);

        return PageInfo.of(all);
    }

    public List<RoomType> findByCondition(RoomType search) {
        return roomTypeDao.findBySearch(search);
    }


    public RoomType roomTypeEdit(RoomType roomType) {

        String typeName = roomType.getTypeName();
//     1.先校验房型名称是不是为空： 如果为空，抛出异常
        if (ObjectUtil.isEmpty(typeName)){
            throw new CustomException(ResultCode.ROOM_TYPE_NAME_ISNULL);
        }
        roomTypeDao.updateByPrimaryKeySelective(roomType);

        return roomType;
    }

    public void delete(Integer typeId) {
        roomTypeDao.deleteByPrimaryKey(typeId);
    }


}
