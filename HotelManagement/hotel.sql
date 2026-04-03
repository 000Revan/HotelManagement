/*
 Navicat Premium Dump SQL

 Source Server         : Raven
 Source Server Type    : MySQL
 Source Server Version : 80041 (8.0.41)
 Source Host           : localhost:3306
 Source Schema         : hotel

 Target Server Type    : MySQL
 Target Server Version : 80041 (8.0.41)
 File Encoding         : 65001

 Date: 16/05/2025 13:37:12
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `userName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `gender` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性别',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `role` int NULL DEFAULT NULL COMMENT '权限',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', '123456', 18, '男', '10086', '123456', 1, 'http://localhost:9090/files/1745037274989-touxiang1.jpg');
INSERT INTO `admin` VALUES (2, '小咩', '123456', 18, '男', '123456', '123456', 1, 'http://localhost:9090/files/1745037292849-touxiang2.jpg');
INSERT INTO `admin` VALUES (3, '不会', '111111', NULL, '女', '111111', NULL, 1, 'http://localhost:9090/files/1745037299622-touxiang3.jpg');
INSERT INTO `admin` VALUES (4, 'miao', '123456', NULL, '女', '666666', NULL, 1, 'http://localhost:9090/files/1745037849859-default.jpg');
INSERT INTO `admin` VALUES (14, 'asd', '123456', 11, '男', '111', NULL, 1, 'http://localhost:9090/files/default.png');

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '评论id',
  `userId` int NULL DEFAULT NULL COMMENT '评论人id',
  `role` int NULL DEFAULT NULL COMMENT '评论人角色标识',
  `typeId` int NULL DEFAULT NULL COMMENT '房型id',
  `commentId` int NULL DEFAULT NULL COMMENT '被回复的评论的id',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '评论内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '评论时间',
  `typeName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房型名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (10, 29, 2, 1, 0, '房间干净整洁，床品舒适，入住体验很棒！', '2025-04-26 10:47:11', '优选大床房（无窗）');
INSERT INTO `comment` VALUES (11, 29, 2, 3, 0, '性价比超高！设施新、卫生好，比同价位酒店好太多！', '2025-04-26 10:48:53', '智享大床房（有窗）');
INSERT INTO `comment` VALUES (12, 30, 2, 3, 0, '床品和毛巾都很干净，还有淡淡的清香，细节做得很好！', '2025-04-26 10:49:44', '智享大床房（有窗）');
INSERT INTO `comment` VALUES (13, 40, 2, 6, 0, '房间干净整洁，床很软很舒服。', '2025-05-09 11:48:49', '智享三人房（有窗）');

-- ----------------------------
-- Table structure for notices
-- ----------------------------
DROP TABLE IF EXISTS `notices`;
CREATE TABLE `notices`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '公告id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '公告内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notices
-- ----------------------------
INSERT INTO `notices` VALUES (1, '安全提示', '<ul><li><p>请妥善保管贵重物品，前台提供免费保险箱服务。</p></li><li><p>禁止在房间内吸烟，违者将收取清洁费[金额]。</p></li></ul>', '2025-04-19 12:55:41');
INSERT INTO `notices` VALUES (4, '前台联系方式', '<ul><li><p>前台24小时热线：12345678912</p></li><li><p>客房服务分机：12345678910</p></li></ul>', '2025-04-19 12:56:26');

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `orderId` int NOT NULL AUTO_INCREMENT COMMENT '订单id',
  `userId` int NULL DEFAULT NULL COMMENT '用户id',
  `typeId` int NULL DEFAULT NULL COMMENT '房型id',
  `roomId` int NULL DEFAULT NULL COMMENT '房间id',
  `settlement` double NULL DEFAULT NULL COMMENT '总金额',
  `dayStart` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '预定时间',
  `dayEnd` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '退房时间',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '订单创建时间',
  `textarea` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '备注',
  PRIMARY KEY (`orderId`) USING BTREE,
  INDEX `用户`(`userId` ASC) USING BTREE,
  INDEX `房型`(`typeId` ASC) USING BTREE,
  INDEX `房间号`(`roomId` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 41 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (24, 1, 1, 10, 110, '2025-04-09', '2025-04-10', '2025-04-10 18:37:08', 'test1');
INSERT INTO `orders` VALUES (25, 1, 5, 92, 570, '2025-04-09', '2025-04-12', '2025-04-10 18:37:54', 'test3');
INSERT INTO `orders` VALUES (28, 28, 2, 2, 520, '2025-04-25', '2025-04-29', '2025-04-26 10:42:17', '');
INSERT INTO `orders` VALUES (38, 40, 2, 3, 260, '2025-05-08', '2025-05-10', '2025-05-09 11:41:10', '');
INSERT INTO `orders` VALUES (39, 40, 2, 7, 130, '2025-05-08', '2025-05-09', '2025-05-09 11:41:25', '');
INSERT INTO `orders` VALUES (40, 40, 1, 1, 220, '2025-05-08', '2025-05-10', '2025-05-09 11:41:43', '');

-- ----------------------------
-- Table structure for room
-- ----------------------------
DROP TABLE IF EXISTS `room`;
CREATE TABLE `room`  (
  `roomId` int NOT NULL AUTO_INCREMENT COMMENT '房间id',
  `roomNumber` int NULL DEFAULT NULL COMMENT '房门号',
  `floor` int NULL DEFAULT NULL COMMENT '房间楼层',
  `typeId` int NULL DEFAULT NULL COMMENT '房型id',
  `status` enum('空闲','已入住','待清理','维修中') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '空闲' COMMENT '房间状态',
  `notice` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '备注',
  PRIMARY KEY (`roomId`) USING BTREE,
  INDEX `房型id`(`typeId` ASC) USING BTREE,
  INDEX `roomNumber`(`roomNumber` ASC) USING BTREE,
  CONSTRAINT `房型id` FOREIGN KEY (`typeId`) REFERENCES `roomtype` (`typeId`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 126 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of room
-- ----------------------------
INSERT INTO `room` VALUES (1, 1001, 1, 1, '已入住', '111');
INSERT INTO `room` VALUES (2, 1002, 1, 2, '已入住', NULL);
INSERT INTO `room` VALUES (3, 1003, 1, 2, '已入住', NULL);
INSERT INTO `room` VALUES (4, 1004, 1, 2, '维修中', NULL);
INSERT INTO `room` VALUES (5, 1005, 1, 2, '待清理', NULL);
INSERT INTO `room` VALUES (6, 1006, 1, 2, '维修中', NULL);
INSERT INTO `room` VALUES (7, 1007, 1, 2, '已入住', NULL);
INSERT INTO `room` VALUES (8, 1008, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (9, 1009, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (10, 1010, 1, 1, '已入住', NULL);
INSERT INTO `room` VALUES (11, 1011, 1, 1, '空闲', NULL);
INSERT INTO `room` VALUES (12, 1012, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (13, 1013, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (14, 1014, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (15, 1015, 1, 3, '空闲', NULL);
INSERT INTO `room` VALUES (16, 1016, 1, 4, '空闲', NULL);
INSERT INTO `room` VALUES (17, 1017, 1, 4, '空闲', NULL);
INSERT INTO `room` VALUES (18, 1018, 1, 4, '空闲', NULL);
INSERT INTO `room` VALUES (19, 1019, 1, 4, '空闲', NULL);
INSERT INTO `room` VALUES (20, 1020, 1, 4, '空闲', NULL);
INSERT INTO `room` VALUES (21, 2001, 2, 1, '空闲', NULL);
INSERT INTO `room` VALUES (22, 2002, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (23, 2003, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (24, 2004, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (25, 2005, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (26, 2006, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (27, 2007, 2, 2, '空闲', NULL);
INSERT INTO `room` VALUES (28, 2008, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (29, 2009, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (30, 2010, 2, 1, '空闲', NULL);
INSERT INTO `room` VALUES (31, 2011, 2, 1, '空闲', NULL);
INSERT INTO `room` VALUES (32, 2012, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (33, 2013, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (34, 2014, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (35, 2015, 2, 3, '空闲', NULL);
INSERT INTO `room` VALUES (36, 2016, 2, 4, '空闲', NULL);
INSERT INTO `room` VALUES (37, 2017, 2, 4, '空闲', NULL);
INSERT INTO `room` VALUES (38, 2018, 2, 4, '空闲', NULL);
INSERT INTO `room` VALUES (39, 2019, 2, 4, '空闲', NULL);
INSERT INTO `room` VALUES (40, 2020, 2, 4, '空闲', NULL);
INSERT INTO `room` VALUES (41, 3001, 3, 1, '空闲', NULL);
INSERT INTO `room` VALUES (42, 3002, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (43, 3003, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (44, 3004, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (45, 3005, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (46, 3006, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (47, 3007, 3, 2, '空闲', NULL);
INSERT INTO `room` VALUES (48, 3008, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (49, 3009, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (50, 3010, 3, 1, '空闲', NULL);
INSERT INTO `room` VALUES (51, 3011, 3, 1, '空闲', NULL);
INSERT INTO `room` VALUES (52, 3012, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (53, 3013, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (54, 3014, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (55, 3015, 3, 3, '空闲', NULL);
INSERT INTO `room` VALUES (56, 3016, 3, 4, '空闲', NULL);
INSERT INTO `room` VALUES (57, 3017, 3, 4, '空闲', NULL);
INSERT INTO `room` VALUES (58, 3018, 3, 4, '空闲', NULL);
INSERT INTO `room` VALUES (59, 3019, 3, 4, '空闲', NULL);
INSERT INTO `room` VALUES (60, 3020, 3, 4, '空闲', NULL);
INSERT INTO `room` VALUES (61, 4001, 4, 1, '空闲', NULL);
INSERT INTO `room` VALUES (62, 4002, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (63, 4003, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (64, 4004, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (65, 4005, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (66, 4006, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (67, 4007, 4, 2, '空闲', NULL);
INSERT INTO `room` VALUES (68, 4008, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (69, 4009, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (70, 4010, 4, 1, '空闲', NULL);
INSERT INTO `room` VALUES (71, 4011, 4, 1, '空闲', NULL);
INSERT INTO `room` VALUES (72, 4012, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (73, 4013, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (74, 4014, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (75, 4015, 4, 3, '空闲', NULL);
INSERT INTO `room` VALUES (76, 4016, 4, 4, '空闲', NULL);
INSERT INTO `room` VALUES (77, 4017, 4, 4, '空闲', NULL);
INSERT INTO `room` VALUES (78, 4018, 4, 4, '空闲', NULL);
INSERT INTO `room` VALUES (79, 4019, 4, 4, '空闲', NULL);
INSERT INTO `room` VALUES (80, 4020, 4, 4, '空闲', NULL);
INSERT INTO `room` VALUES (81, 5001, 5, 1, '空闲', NULL);
INSERT INTO `room` VALUES (82, 5002, 5, 2, '空闲', NULL);
INSERT INTO `room` VALUES (83, 5003, 5, 2, '空闲', NULL);
INSERT INTO `room` VALUES (84, 5004, 5, 2, '空闲', NULL);
INSERT INTO `room` VALUES (85, 5005, 5, 3, '空闲', NULL);
INSERT INTO `room` VALUES (86, 5006, 5, 3, '空闲', NULL);
INSERT INTO `room` VALUES (87, 5007, 5, 4, '空闲', NULL);
INSERT INTO `room` VALUES (88, 5008, 5, 4, '空闲', NULL);
INSERT INTO `room` VALUES (89, 5009, 5, 4, '空闲', NULL);
INSERT INTO `room` VALUES (90, 5010, 5, 1, '空闲', NULL);
INSERT INTO `room` VALUES (91, 5011, 5, 1, '空闲', NULL);
INSERT INTO `room` VALUES (92, 5012, 5, 5, '已入住', NULL);
INSERT INTO `room` VALUES (93, 5013, 5, 5, '空闲', NULL);
INSERT INTO `room` VALUES (94, 5014, 5, 5, '空闲', NULL);
INSERT INTO `room` VALUES (95, 5015, 5, 5, '空闲', NULL);
INSERT INTO `room` VALUES (96, 5016, 5, 6, '空闲', NULL);
INSERT INTO `room` VALUES (97, 5017, 5, 6, '空闲', NULL);
INSERT INTO `room` VALUES (98, 5018, 5, 6, '空闲', NULL);
INSERT INTO `room` VALUES (99, 5019, 5, 6, '空闲', NULL);
INSERT INTO `room` VALUES (100, 5020, 5, 6, '空闲', NULL);
INSERT INTO `room` VALUES (101, 6001, 6, 1, '空闲', NULL);
INSERT INTO `room` VALUES (102, 6002, 6, 2, '空闲', NULL);
INSERT INTO `room` VALUES (103, 6003, 6, 2, '空闲', NULL);
INSERT INTO `room` VALUES (104, 6004, 6, 2, '空闲', NULL);
INSERT INTO `room` VALUES (105, 6005, 6, 3, '空闲', NULL);
INSERT INTO `room` VALUES (106, 6006, 6, 3, '空闲', NULL);
INSERT INTO `room` VALUES (107, 6007, 6, 4, '空闲', NULL);
INSERT INTO `room` VALUES (108, 6008, 6, 4, '空闲', NULL);
INSERT INTO `room` VALUES (109, 6009, 6, 4, '空闲', NULL);
INSERT INTO `room` VALUES (110, 6010, 6, 1, '空闲', NULL);
INSERT INTO `room` VALUES (111, 6011, 6, 1, '空闲', NULL);
INSERT INTO `room` VALUES (112, 6012, 6, 5, '空闲', NULL);
INSERT INTO `room` VALUES (113, 6013, 6, 5, '空闲', NULL);
INSERT INTO `room` VALUES (114, 6014, 6, 5, '空闲', NULL);
INSERT INTO `room` VALUES (115, 6015, 6, 5, '空闲', NULL);
INSERT INTO `room` VALUES (116, 6016, 6, 6, '空闲', NULL);
INSERT INTO `room` VALUES (117, 6017, 6, 6, '空闲', NULL);
INSERT INTO `room` VALUES (118, 6018, 6, 6, '空闲', NULL);
INSERT INTO `room` VALUES (119, 6019, 6, 6, '空闲', NULL);
INSERT INTO `room` VALUES (120, 6020, 6, 6, '空闲', NULL);

-- ----------------------------
-- Table structure for roomtype
-- ----------------------------
DROP TABLE IF EXISTS `roomtype`;
CREATE TABLE `roomtype`  (
  `typeId` int NOT NULL AUTO_INCREMENT COMMENT '房型id',
  `typeName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房型名称',
  `price` double NULL DEFAULT NULL COMMENT '基础房价/晚',
  `maxGuest` int NULL DEFAULT NULL COMMENT '最大入住人数',
  `bedType` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '床型配置',
  `area` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房间面积（㎡）',
  `roomImage` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '房间图片',
  `description` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  PRIMARY KEY (`typeId`) USING BTREE,
  INDEX `typeName`(`typeName` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 30 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of roomtype
-- ----------------------------
INSERT INTO `roomtype` VALUES (1, '优选大床房（无窗）', 110, 2, '1张1.8米大床', '15-20', 'http://localhost:9090/files/1745038069948-1.jpg', '');
INSERT INTO `roomtype` VALUES (2, '智选大床房（有窗）', 130, 2, '1张1.8米大床', '15-20', 'http://localhost:9090/files/1745048591969-5.jpg', NULL);
INSERT INTO `roomtype` VALUES (3, '智享大床房（有窗）', 150, 2, '1张1.8米大床', '25-30', 'http://localhost:9090/files/1745048601195-4.jpg', NULL);
INSERT INTO `roomtype` VALUES (4, '智享双床房（有窗）', 150, 2, '2张1.3米单人床', '25-30', 'http://localhost:9090/files/1745048611194-3.jpg', NULL);
INSERT INTO `roomtype` VALUES (5, '智享亲子房（有窗）', 190, 3, '1张1.3米单人床及1张1.8米大床', '30-35', 'http://localhost:9090/files/1745048618602-2.jpg', NULL);
INSERT INTO `roomtype` VALUES (6, '智享三人房（有窗）', 190, 3, '3张1.3米单人床', '30-35', 'http://localhost:9090/files/1745048626666-6.jpg', NULL);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `userName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `gender` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '性别',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `role` int NULL DEFAULT NULL COMMENT '权限',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `userName`(`userName` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 41 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, '1111', '1111', 18, '女', '1234567911', '123456789@qq.com', 2, 'http://localhost:9090/files/1745037866940-default.jpg');
INSERT INTO `user` VALUES (2, '轩辕', '111', 20, '男', '12345678912', '12345678912@qq.com', 2, 'http://localhost:9090/files/1745037871839-default.jpg');
INSERT INTO `user` VALUES (3, '赤霄', '111', 21, '男', '12345678913', '12345678913@qq.com', 2, 'http://localhost:9090/files/1745037876900-default.jpg');
INSERT INTO `user` VALUES (4, '太阿', '111', 18, '男', '12345678914', NULL, 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (5, '龙渊', '111', 19, '男', '12345678915', '12345678915@qq.com', 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (6, '干将', '111', 21, '男', '12345678969', '12345678969@qq.com', 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (7, '莫邪', '111', 21, '女', '12345678996', '12345678996@qq.com', 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (8, '鱼肠', '111', NULL, '男', '12345678916', NULL, 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (9, '纯钧', '111', NULL, NULL, '12345678917', NULL, 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (10, '承影', '111', 23, '男', '12345678919', NULL, 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (28, '123', '123', 18, '女', '123', '1111', 2, 'http://localhost:9090/files/1745635262804-touxiang1.jpg');
INSERT INTO `user` VALUES (29, '张三', '111', 18, '男', '123456789', NULL, 2, 'http://localhost:9090/files/default.png');
INSERT INTO `user` VALUES (30, '李四', '111', 18, '男', '123456789', NULL, 2, 'http://localhost:9090/files/1745635489400-touxiang1.jpg');
INSERT INTO `user` VALUES (40, 'user', '123456', 18, '男', '12345678910', NULL, 2, 'http://localhost:9090/files/1746600164718-touxiang3.jpg');

SET FOREIGN_KEY_CHECKS = 1;
