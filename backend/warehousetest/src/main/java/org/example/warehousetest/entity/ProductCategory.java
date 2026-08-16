package org.example.warehousetest.entity;

import lombok.Data;

@Data
public class ProductCategory {
    private Integer categoryId;
    private String categoryName;
    private Integer isShow;
}
