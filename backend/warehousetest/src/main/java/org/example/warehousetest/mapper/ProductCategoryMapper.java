package org.example.warehousetest.mapper;
import org.example.warehousetest.entity.ProductCategory;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
@Mapper
public interface ProductCategoryMapper {
    List<ProductCategory> showAllCategory();
    ProductCategory showCategoryById(Integer categoryId);
}
