package org.example.warehousetest.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Product {
    private Integer productId;
    private Integer categoryId;
    private String productName;
    private BigDecimal salePrice;
    private Integer onlineStatus;
    private Integer isDelete;
    private String description;
    private String images;
    private Integer hasSpec;
}
