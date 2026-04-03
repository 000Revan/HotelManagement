package com.example.hotelmanagement.entity;

import cn.hutool.core.annotation.Alias;

import javax.persistence.*;

//角色用户父类
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // 用户名
    @Alias("用户名")
    @Column(name = "userName")
    private String userName;
    // 密码
    @Alias("密码")
    @Column(name = "password")
    private String password;
    //年龄
    @Alias("年龄")
    @Column(name = "age")
    private Integer age;
    //性别
    @Alias("性别")
    @Column(name = "gender")
    private String gender;
    //电话
    @Alias("手机号")
    @Column(name = "phone")
    private String phone;
    //邮箱
    @Alias("邮箱")
    @Column(name = "email")
    private String email;
    //角色标识
    @Alias("角色标识")
    @Column(name = "role")
    private Integer role;

    //头像
    @Column(name = "avatar")
    private String avatar;



    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getRole() {
        return role;
    }

    public void setRole(Integer role) {
        this.role = role;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
