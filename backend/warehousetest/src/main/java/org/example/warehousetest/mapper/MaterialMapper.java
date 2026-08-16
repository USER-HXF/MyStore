package org.example.warehousetest.mapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.warehousetest.entity.Material;
import java.util.List;
@Mapper
public interface MaterialMapper {
    List<Material> getMaterial();
}
