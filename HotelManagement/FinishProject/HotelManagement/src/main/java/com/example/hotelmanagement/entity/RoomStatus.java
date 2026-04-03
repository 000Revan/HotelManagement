package com.example.hotelmanagement.entity;

public enum RoomStatus {
    空闲("空闲"),
    已入住("已入住"),
    待清理("待清理"),
    维修中("维修中");

    private String statusName;

    RoomStatus(String statusName) {
        this.statusName = statusName;
    }

    public String getStatusName() {
        return statusName;
    }

    // 添加静态方法，用于反序列化请求参数
    public static RoomStatus fromStatusName(String statusName) {
        for (RoomStatus status : values()) {
            if (status.statusName.equals(statusName)) {
                return status;
            }
        }
        throw new IllegalArgumentException("无效的状态: " + statusName);
    }


}
