package com.example.hotelmanagement.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.RoomDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.Room;
import com.example.hotelmanagement.entity.RoomStatus;
import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoomService {
    @Resource
    private RoomDao roomDao;

    public List<Room> GetAll(){
        return roomDao.getAll();
    }

    public Room roomAdd(Room room) {
        // 插入数据库前做一下房间号唯一性校验，
        Integer roomNumber = room.getRoomNumber();
        Room dbRoom=roomDao.findByRoomNumber(roomNumber);
        if (ObjectUtil.isNotEmpty(dbRoom)){
            throw new CustomException(ResultCode.ROOM_NUMBER_EXIST_ERROR);
        }

        //先校验房型名称是不是为空： 如果为空，抛出异常
        if (ObjectUtil.isEmpty(roomNumber)){
            throw new CustomException(ResultCode.ROOM_NUMBER_ISNULL);
        }
        //不存在则用insertSelective方法写入数据库，
        roomDao.insertSelective(room);
        return room;

    }

    public Room findById(Integer roomId) {
        return roomDao.findById(roomId);
    }

    //根据房型和状态查找房间id
    public List<Room> findAvailableRooms(Integer typeId) {
        return roomDao.findAvailableRoomByTypeId(typeId);
    }
    @Transactional  // 添加事务注解确保操作原子性
    public Room updateRoomStatus(Integer roomId, String status) {
        Room room = roomDao.findById(roomId);
        if (room == null) {
            throw new CustomException(ResultCode.ROOM_NOT_EXIST_ERROR);
        }
        room.setStatus(RoomStatus.valueOf(status));
        roomDao.updateByPrimaryKeySelective(room);
        return room;
    }

    public PageInfo<Room> findPage(Room search, Integer pageNum, Integer pageSize) {
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        PageHelper.startPage(pageNum, pageSize);
        List<Room> all = findByCondition(search);

        return PageInfo.of(all);
    }

    public List<Room> findByCondition(Room search) {
        return roomDao.findBySearch(search);
    }


    public Room roomEdit(Room room) {

        Integer roomNumber = room.getRoomNumber();
        //先校验房型名称是不是为空： 如果为空，抛出异常
        if (ObjectUtil.isEmpty(roomNumber)){
            throw new CustomException(ResultCode.ROOM_NUMBER_ISNULL);
        }

        roomDao.updateByPrimaryKeySelective(room);

        return room;
    }

    public void delete(Integer roomId) {
        roomDao.deleteByPrimaryKey(roomId);
    }



}
