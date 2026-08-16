package org.example.warehousetest.mapper;
import org.example.warehousetest.DTO.ProductShowDTO;
import org.example.warehousetest.DTO.ProductDetailDTO;
import org.apache.ibatis.annotations.Mapper;
import org.example.warehousetest.entity.Product;
import java.util.List;
@Mapper
public interface ProductMapper {
    List<Product> selectAllOnSale();
    Product selectById(Integer productId);
    int addGoods(Product product);
    int updateGoodsPrice(Product product);
    int updateGoodsStatus(Product product);
    int deleteGoods(int productId);
    List<ProductShowDTO> selectByName(String productName);
}
