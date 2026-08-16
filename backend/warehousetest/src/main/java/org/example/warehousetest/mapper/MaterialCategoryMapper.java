package org.example.warehousetest.mapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.warehousetest.entity.MaterialCategory;
import java.util.List;
@Mapper
public interface MaterialCategoryMapper {
    List<MaterialCategory> getMaterialCategory();
}
