package org.example.warehousetest.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductShowDTO {
    private String productName;
    private BigDecimal salePrice;
    private Integer productId;
    private Integer onlineStatus;
    private Integer categoryId;
}
