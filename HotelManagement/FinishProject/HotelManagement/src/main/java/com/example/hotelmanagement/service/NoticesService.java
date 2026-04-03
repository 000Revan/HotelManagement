package com.example.hotelmanagement.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.NoticesDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.Notices;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticesService {
    @Resource
    private NoticesDao noticesDao;

    public List<Notices> GetAll(){
        return noticesDao.selectAll();
    }
    public Notices add(Notices notices){
        String title = notices.getTitle();
        notices.setTime(DateUtil.now()); //设置当前时间为发布时间
        if (ObjectUtil.isEmpty(title)){
            throw new CustomException(ResultCode.TITLE_ISNULL);
        }

        noticesDao.insertSelective(notices);
        return notices;
    }
    
    public void delete(Integer id) {
        noticesDao.deleteByPrimaryKey(id);
    }


    public PageInfo<Notices> findPage(Notices search, Integer pageNum, Integer pageSize) {
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        PageHelper.startPage(pageNum, pageSize);
        List<Notices> all = findByCondition(search);

        return PageInfo.of(all);
    }

    public List<Notices> findByCondition(Notices search) {
        return noticesDao.findBySearch(search);
    }



    public Notices noticesEdit(Notices notices) {

        String noticesName = notices.getTitle();
        //     1.先校验标题是不是为空：抛出异常
        if (ObjectUtil.isEmpty(noticesName)){
            throw new CustomException(ResultCode.TITLE_ISNULL);
        }
        notices.setTime(DateUtil.now()); //设置当前时间为发布时间
        noticesDao.updateByPrimaryKeySelective(notices);

        return notices;
    }

}
