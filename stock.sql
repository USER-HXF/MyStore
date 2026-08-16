/*
 Navicat Premium Dump SQL

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80042 (8.0.42)
 Source Host           : localhost:3306
 Source Schema         : stock

 Target Server Type    : MySQL
 Target Server Version : 80042 (8.0.42)
 File Encoding         : 65001

 Date: 16/08/2026 18:47:07
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for material
-- ----------------------------
DROP TABLE IF EXISTS `material`;
CREATE TABLE `material`  (
  `material_id` int NOT NULL AUTO_INCREMENT COMMENT '物料唯一 ID',
  `mat_category_id` int NOT NULL COMMENT '关联物料分类表 mat_category_id',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '物料名称：绿茶、珍珠、冷冻鸡腿',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '单位：包、箱、kg',
  `safe_stock` decimal(8, 2) NOT NULL DEFAULT 0.00 COMMENT '安全库存阈值，低于该数提醒补货',
  `current_stock` decimal(8, 2) NOT NULL DEFAULT 0.00 COMMENT '当前账面库存数量',
  `is_delete` tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除：0 正常，1 作废',
  PRIMARY KEY (`material_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of material
-- ----------------------------
INSERT INTO `material` VALUES (1, 1, '茉莉针王', '包', 15.00, 150.00, 0);
INSERT INTO `material` VALUES (2, 1, '锡兰红茶', '包', 15.00, 150.00, 0);
INSERT INTO `material` VALUES (3, 2, '珍珠', '包', 5.00, 30.00, 0);
INSERT INTO `material` VALUES (4, 2, '冷冻鸡腿', '包', 5.00, 30.00, 0);

-- ----------------------------
-- Table structure for material_category
-- ----------------------------
DROP TABLE IF EXISTS `material_category`;
CREATE TABLE `material_category`  (
  `mat_category_id` int NOT NULL AUTO_INCREMENT COMMENT '物料分类 ID',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '物料分类名称：茶汤类、配料类等',
  `is_show` tinyint NOT NULL DEFAULT 1 COMMENT '0：不展示，1：展示',
  PRIMARY KEY (`mat_category_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of material_category
-- ----------------------------
INSERT INTO `material_category` VALUES (1, '茶汤类', 1);
INSERT INTO `material_category` VALUES (2, '配料类', 1);

-- ----------------------------
-- Table structure for product
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product`  (
  `product_id` int NOT NULL AUTO_INCREMENT COMMENT '商品唯一 ID',
  `category_id` int NOT NULL COMMENT '关联商品分类表的 category_id',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称：茉莉奶绿、炸鸡腿等',
  `sale_price` decimal(6, 2) NOT NULL DEFAULT 0.00 COMMENT '基础售价（无规格商品使用）',
  `online_status` tinyint(1) NOT NULL DEFAULT 0 COMMENT '上下架状态：1 上架，0 下架',
  `is_delete` tinyint(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除：0 正常，1 已删除',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '产品介绍',
  `images` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片路径',
  `has_spec` tinyint(1) NOT NULL DEFAULT 0 COMMENT '0=无规格  1=有规格（用于前端判断要不要展示选择器）',
  PRIMARY KEY (`product_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of product
-- ----------------------------
INSERT INTO `product` VALUES (1, 1, '茉莉奶绿', 8.00, 1, 0, NULL, NULL, 1);
INSERT INTO `product` VALUES (2, 1, '珍珠奶茶', 8.00, 1, 0, NULL, NULL, 1);
INSERT INTO `product` VALUES (3, 2, '一个炸鸡腿', 7.00, 1, 0, NULL, NULL, 0);
INSERT INTO `product` VALUES (4, 2, '一个炸鸡排', 12.80, 1, 0, NULL, NULL, 0);
INSERT INTO `product` VALUES (5, 3, '牛奶冰淇凌', 3.00, 1, 0, NULL, NULL, 0);
INSERT INTO `product` VALUES (6, 4, '水豚噜噜', 35.00, 1, 0, NULL, NULL, 0);
INSERT INTO `product` VALUES (7, 1, '锡兰红茶', 6.00, 1, 0, NULL, NULL, 1);
INSERT INTO `product` VALUES (8, 1, '茉莉绿茶', 5.00, 1, 0, NULL, NULL, 1);
INSERT INTO `product` VALUES (9, 2, '香辣鸡腿堡', 10.00, 1, 0, NULL, NULL, 0);
INSERT INTO `product` VALUES (10, 2, '牛肉丸', 5.00, 1, 0, NULL, NULL, 0);

-- ----------------------------
-- Table structure for product_category
-- ----------------------------
DROP TABLE IF EXISTS `product_category`;
CREATE TABLE `product_category`  (
  `category_id` int NOT NULL AUTO_INCREMENT COMMENT '分类 ID，唯一标识',
  `category_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称：饮料 / 小吃 / 冰淇淋 / 周边',
  `is_show` tinyint NOT NULL DEFAULT 1 COMMENT '是否小程序展示：1 展示，0 隐藏',
  PRIMARY KEY (`category_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of product_category
-- ----------------------------
INSERT INTO `product_category` VALUES (1, '饮料', 1);
INSERT INTO `product_category` VALUES (2, '小吃', 1);
INSERT INTO `product_category` VALUES (3, '冰淇凌', 1);
INSERT INTO `product_category` VALUES (4, '周边', 1);

-- ----------------------------
-- Table structure for product_spec
-- ----------------------------
DROP TABLE IF EXISTS `product_spec`;
CREATE TABLE `product_spec`  (
  `spec_id` int NOT NULL AUTO_INCREMENT COMMENT '	规格唯一 ID',
  `product_id` int NOT NULL COMMENT '关联商品主表 product_id',
  `spec_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '规格名称：中杯、大杯、单球',
  `spec_price` decimal(6, 2) NOT NULL DEFAULT 0.00 COMMENT '该规格单独售价，优先覆盖商品基础售价',
  PRIMARY KEY (`spec_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of product_spec
-- ----------------------------
INSERT INTO `product_spec` VALUES (1, 1, '大杯', 12.50);
INSERT INTO `product_spec` VALUES (2, 1, '中杯', 8.00);
INSERT INTO `product_spec` VALUES (3, 2, '大杯', 12.50);
INSERT INTO `product_spec` VALUES (4, 2, '中杯', 8.00);
INSERT INTO `product_spec` VALUES (5, 7, '大杯', 10.00);
INSERT INTO `product_spec` VALUES (6, 7, '中杯', 6.00);
INSERT INTO `product_spec` VALUES (7, 8, '大杯', 9.00);
INSERT INTO `product_spec` VALUES (8, 8, '中杯', 5.00);

SET FOREIGN_KEY_CHECKS = 1;
