package org.example.warehousetest.entity;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class Material {
    private Integer materialId;
    private Integer matCategoryId;
    private String materialName;
    private String unit;
    private BigDecimal safeStock;
    private BigDecimal currentStock;
    private Integer isDelete;
}
