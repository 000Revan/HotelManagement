package com.example.hotelmanagement.service;


import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.AdminDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.Admin;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Resource
    AdminDao adminDao;
    public List<Admin> GetAll() {
        return adminDao.getAll();
    }

    public Admin adminLogin(Admin admin) {

//        1.拿到用户传来的用户名，先到数据库查看这个用户名是否存在,如果不存在抛出异常：“用户不存在”
        Admin dbAdmin = adminDao.findByUsername(admin.getUserName());
        if (ObjectUtil.isEmpty(dbAdmin)){
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }
//        2.如果用户存在，则那用户输入的密码跟数据库找到的用户的密码比对，密码输入正确，允许登录
        String password = admin.getPassword(); //用户输入的密码
        String dbPassword = dbAdmin.getPassword(); // 数据库找到用户的密码

        if (!password.equalsIgnoreCase(dbPassword)){
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }

        return dbAdmin;

    }

    public Admin findById(Integer id) {

        return adminDao.findById(id);
    }

    //新增
    public Admin adminRegister(Admin admin) {

        String userName = admin.getUserName();
        String password=admin.getPassword();
        String phone=admin.getPhone();
        //1.先校验用户名是不是为空： 如果用户名，为空，抛出异常
        if (ObjectUtil.isEmpty(userName)){
            throw new CustomException(ResultCode.USERNAME_ISNULL);
        }
        //密码为空
        if (ObjectUtil.isEmpty(password)){
            throw new CustomException(ResultCode.PASSWORD_ISNULL);
        }
        //电话为空
        if (ObjectUtil.isEmpty(phone)){
            throw new CustomException(ResultCode.PHONE_ISNULL);
        }
        //2.校验用户名的唯一性：
        Admin dbAdmin = adminDao.findByUsername(userName);
        if (ObjectUtil.isNotEmpty(dbAdmin)) {
            throw new CustomException(ResultCode.USER_EXIST_ERROR);
        }

        //默认头像
        if (ObjectUtil.isEmpty(admin.getAvatar())) {
            admin.setAvatar("http://localhost:9090/files/default.png");
        }
        //新增入数据表
        adminDao.insertSelective(admin);
        return admin;
    }


    //编辑管理员信息
    public Admin adminEdit(Admin admin) {
        String userName = admin.getUserName();
        String password=admin.getPassword();
        String phone=admin.getPhone();
        //校验用户名是不是为空： 如果用户名，为空，抛出异常
        if (ObjectUtil.isEmpty(userName)){
            throw new CustomException(ResultCode.USERNAME_ISNULL);
        }
        //密码为空
        if (ObjectUtil.isEmpty(password)){
            throw new CustomException(ResultCode.PASSWORD_ISNULL);
        }
        //电话为空
        if (ObjectUtil.isEmpty(phone)){
            throw new CustomException(ResultCode.PHONE_ISNULL);
        }
        adminDao.updateByPrimaryKeySelective(admin);
        return admin;
    }

    //删除
    public void delete(Integer id) {
        adminDao.deleteByPrimaryKey(id);
    }


    // 分页查询和模糊查询的方法
    public PageInfo<Admin> findPage(Admin search, Integer pageNum, Integer pageSize) {
        //获取当前用户，判断当前用户是否登录状态
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        // 开启分页：开启分页代码一定要在操作数据方法前
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> all = findByCondition(search);

        return PageInfo.of(all);
    }

    // 根据条件查询的方法
    public List<Admin> findByCondition(Admin search) {
        return adminDao.findBySearch(search);
    }

}
