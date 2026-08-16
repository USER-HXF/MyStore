package org.example.warehousetest.service;

import org.example.warehousetest.DTO.ProductShowDTO;
import org.example.warehousetest.DTO.ProductDetailDTO;
import org.example.warehousetest.entity.Product;

import java.util.List;

public interface ProductService {
    List<ProductShowDTO> showAllProducts();
    ProductDetailDTO getProductDetail(Integer productId);
    int addGoods(Product product);
    int updateGoodsPrice(Product product);
    int updateGoodsStatus(Product product);
    int deleteGoods(int productId);
    List<ProductShowDTO> selectByName(String productName);
}
