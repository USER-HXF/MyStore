package org.example.warehousetest.VO;
import org.example.warehousetest.entity.Material;
import java.util.List;
import lombok.Data;
@Data
public class MaterialVO {
    private Integer matCategoryId;
    private String categoryName;
    private List<Material> materialList;
}
