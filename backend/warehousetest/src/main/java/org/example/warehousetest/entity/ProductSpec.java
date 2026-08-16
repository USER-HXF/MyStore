package org.example.warehousetest.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductSpec {
    private Integer specId;
    private Integer productId;
    private String specName;
    private BigDecimal specPrice;
}
