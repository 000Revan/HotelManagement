package com.example.hotelmanagement.entity;


import javax.persistence.*;
import java.util.List;

//评论
@Table(name = "comment")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //评论内容
    @Column(name = "content")
    private String content;
    //评论时间
    @Column(name = "time")
    private String time;
    //房型名称
    @Column(name = "typeName")
    private String typeName;
    //评论人id
    @Column(name = "userId")
    private Integer userId;
    //评论人角色
    @Column(name = "role")
    private Integer role;
    //房型id
    @Column(name = "typeId")
    private Integer typeId;
    //评论id
    @Column(name = "commentId")
    private Integer commentId;
    @Transient
    private String userName; // 用于展示评论人用户名

    @Transient
    private List<Comment> children; // 评论的子评论集合，用于前端渲染子评论
    @Transient
    private String avatar; // 用于展示评论人头像

    @Transient
    private String reply;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getRole() {
        return role;
    }

    public void setRole(Integer role) {
        this.role = role;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public Integer getCommentId() {
        return commentId;
    }

    public void setCommentId(Integer commentId) {
        this.commentId = commentId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<Comment> getChildren() {
        return children;
    }

    public void setChildren(List<Comment> children) {
        this.children = children;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }
}