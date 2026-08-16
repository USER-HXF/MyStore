package org.example.warehousetest.DTO;

import lombok.Data;
import org.example.warehousetest.entity.ProductSpec;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductDetailDTO {
    private Integer productId;
    private Integer categoryId;
    private String categoryName;
    private String productName;
    private BigDecimal salePrice;
    private Integer onlineStatus;
    private String description;
    private String images;
    private Integer hasSpec;
    private List<ProductSpec> specs;
}
