package com.example.hotelmanagement.service;


import cn.hutool.core.util.ObjectUtil;
import com.example.hotelmanagement.common.ResultCode;
import com.example.hotelmanagement.common.config.JwtTokenUtils;
import com.example.hotelmanagement.dao.UserDao;
import com.example.hotelmanagement.entity.Account;
import com.example.hotelmanagement.entity.User;
import com.example.hotelmanagement.exception.CustomException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Resource
    UserDao userDao;


    public List<User> GetAll() {
        return userDao.getAll();
    }

    public User SelectById(Integer userId) {
        return  userDao.findById(userId);
    }

    public User userRegister(User user) {
        //1.拿到用户输入的用户名和密码，查询是否存在，存在则抛出异常
        String userName=user.getUserName();//用户输入的用户名
        User dbUser=userDao.findByUsername(userName);//根据用户输入的用户名到数据库查询的结果，跟输入的一致的对象

        if(ObjectUtil.isNotEmpty(dbUser)){//如果已经存在，则抛出异常提示已存在
            throw new CustomException(ResultCode.USER_EXIST_ERROR);
        }
        //默认头像
        if (ObjectUtil.isEmpty(user.getAvatar())) {
            user.setAvatar("http://localhost:9090/files/default.png");
        }
        //不存在则用insertSelective方法写入数据库，
        userDao.insertSelective(user);

        return user;
    }

    public User userLogin(User user) {

        //1.拿到用户传来的用户名，先到数据库查看这个用户名是否存在,如果不存在抛出异常：“用户不存在”
        User dbUser = userDao.findByUsername(user.getUserName());
        if (ObjectUtil.isEmpty(dbUser)){
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }
        //2.如果用户存在，则将用户输入的密码跟数据库找到的用户的密码比对，密码输入正确，允许登录
        String password = user.getPassword(); //用户输入的密码
        String dbPassword = dbUser.getPassword(); // 数据库找到用户的密码

        if (!password.equalsIgnoreCase(dbPassword)){
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }
        return dbUser;

    }

    public User findById(Integer id){
        return userDao.findById(id);
    }


    //新增
    public User userRegister2(User user) {

        String userName = user.getUserName();
        String password=user.getPassword();
        String phone=user.getPhone();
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
        User dbUser = userDao.findByUsername(userName);
        if (ObjectUtil.isNotEmpty(dbUser)) {
            throw new CustomException(ResultCode.USER_EXIST_ERROR);
        }

        //默认头像
        if (ObjectUtil.isEmpty(user.getAvatar())) {
            user.setAvatar("http://localhost:9090/files/default.png");
        }
        //新增入数据表
        userDao.insertSelective(user);
        return user;
    }


    //编辑用户信息
    public User userEdit(User user) {
        String userName = user.getUserName();
        String password=user.getPassword();
        String phone=user.getPhone();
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
        userDao.updateByPrimaryKeySelective(user);
        return user;
    }

    public User AvatarEdit(User avatar) {
        userDao.updateByPrimaryKeySelective(avatar);
        return avatar;
    }

    //删除
    public void delete(Integer id) {
        userDao.deleteByPrimaryKey(id);
    }


    // 分页查询和模糊查询的方法
    public PageInfo<User> findPage(User search, Integer pageNum, Integer pageSize) {
        //获取当前用户，判断当前用户是否登录状态
        Account user = JwtTokenUtils.getCurrentUser();
        if (ObjectUtil.isEmpty(user)) {
            throw new CustomException(ResultCode.USER_NOT_LOGIN);
        }
        // 开启分页：开启分页代码一定要在操作数据方法前
        PageHelper.startPage(pageNum, pageSize);
        List<User> all = findByCondition(search);

        return PageInfo.of(all);
    }


    // 根据条件查询的方法
    public List<User> findByCondition(User search) {
        return userDao.findBySearch(search);
    }
}
