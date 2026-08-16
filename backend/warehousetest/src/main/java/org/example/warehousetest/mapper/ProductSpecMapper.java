package org.example.warehousetest.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.warehousetest.entity.ProductSpec;

import java.util.List;

@Mapper
public interface ProductSpecMapper {
    List<ProductSpec> selectByProductId(Integer productId);
}
