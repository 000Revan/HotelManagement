package com.example.hotelmanagement.entity;

import javax.persistence.*;

@Table(name = "room")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roomId")
    private Integer roomId;

    @Column(name = "roomNumber")
    private Integer roomNumber;

    @Column(name = "floor")
    private Integer floor;

    @Column(name = "typeId")
    private Integer typeId;

    //房型名称
    @Transient
    private String typeName;

    @Enumerated(EnumType.STRING)// 使用枚举类型的字符串值
    @Column(columnDefinition = "ENUM('空闲','已入住','待清理','维修中')")
    private RoomStatus status;

    @Column(name = "notice")
    private String notice;

    public Integer getRoomId() {
        return roomId;
    }

    public void setRoomId(Integer roomId) {
        this.roomId = roomId;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }
    public String getNotice() {
        return notice;
    }

    public void setNotice(String notice) {
        this.notice = notice;
    }
}
