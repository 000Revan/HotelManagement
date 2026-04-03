package com.example.hotelmanagement.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.OrderDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.Order;
import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Resource
    private OrderDao orderDao;

    public List<Order> GetAll(){
        return orderDao.getAll();
    }

    public Order getTypeId(Integer typeId){
        return orderDao.getTypeId(typeId);
    }

    public Order findById(Integer orderId) {
        return orderDao.findById(orderId);
    }

    public Order orderAdd(Order order) {
        String dayStart=order.getDayStart();
        String dayEnd=order.getDayEnd();
        if ((ObjectUtil.isEmpty(dayStart))||(ObjectUtil.isEmpty(dayEnd))){
            throw new CustomException(ResultCode.ORDER_TIME_ERROR);
        }
        order.setTime(DateUtil.now()); //设置当前时间为发布时间
        //不存在则用insertSelective方法写入数据库，
        orderDao.insertSelective(order);
        return order;
    }

    public PageInfo<Order> findPage(Order search, Integer pageNum, Integer pageSize) {
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        PageHelper.startPage(pageNum, pageSize);
        List<Order> all = findByCondition(search);

        return PageInfo.of(all);
    }

    public PageInfo<Order> findPageByUser(Integer userId,Order search, Integer pageNum, Integer pageSize) {
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        PageHelper.startPage(pageNum, pageSize);
        List<Order> all = orderDao.findBySearch2(userId,search);

        return PageInfo.of(all);
    }

    public List<Order> findByCondition(Order search) {
        return orderDao.findBySearch(search);
    }



    public void delete(Integer orderId) {
        orderDao.deleteByPrimaryKey(orderId);
    }



}
