package com.example.hotelmanagement.common;


//罗列各种常用异常信息;统一维护异常
/*
起名方式参考：大写字母("code","msg")//code尽量不同
例:USER_ERROR("2005","用户账户错误")
*/

public enum ResultCode {
    SUCCESS("0", "成功"),
    ERROR("-1", "系统异常"),
    PARAM_ERROR("1001", "参数异常"),
    USER_EXIST_ERROR("2001", "用户名已存在"),
    USER_NOT_LOGIN("2001", "用户未登录"),
    USER_ACCOUNT_ERROR("2002", "账号或密码错误"),
    USER_NOT_EXIST_ERROR("2003", "用户不存在"),

    PARAM_LOST_ERROR("2004", "参数缺失"),
    PARAM_PASSWORD_ERROR("2005", "原密码输入错误"),
    TOKEN_INVALID_ERROR("401", "无效的token"),
    TOKEN_CHECK_ERROR("401", "token验证失败，请重新登录"),

    DATA_LESS("402","管理员数据小于5"),

    USERNAME_ISNULL("2006","用户名不能为空"),
    PASSWORD_ISNULL("2007","密码不能为空"),

    PHONE_ISNULL("2008","手机号不能为空"),
    TITLE_ISNULL("2009","标题为空" ),
    INFO_ISNULL("444","未查询到数据"),
    ROOM_TYPE_NAME_EXIST_ERROR("4","房型名称已存在" ),
    ROOM_TYPE_NAME_ISNULL("5","房型名称不能为空" ),
    ROOM_NUMBER_EXIST_ERROR("6","房间号已存在" ),
    ROOM_NUMBER_ISNULL("7", "房间号不能为空"),
    ORDER_TIME_ERROR("10","预定时间不能为空"),
    ROOM_NOT_EXIST_ERROR("11","房间不存在" );


    public String code;
    public String msg;

    ResultCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
