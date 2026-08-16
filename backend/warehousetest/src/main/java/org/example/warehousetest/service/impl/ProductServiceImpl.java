package org.example.warehousetest.service.impl;

import org.example.warehousetest.DTO.ProductShowDTO;
import org.example.warehousetest.DTO.ProductDetailDTO;
import org.example.warehousetest.entity.ProductCategory;
import org.example.warehousetest.mapper.ProductMapper;
import org.example.warehousetest.mapper.ProductSpecMapper;
import org.example.warehousetest.mapper.ProductCategoryMapper;
import org.example.warehousetest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import org.example.warehousetest.entity.Product;
import org.example.warehousetest.entity.ProductSpec;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductSpecMapper productSpecMapper;
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Override
    public List<ProductShowDTO> showAllProducts(){
        List<Product> productList = productMapper.selectAllOnSale();
        List<ProductShowDTO> productShowDTOList = new ArrayList<>();
        for(Product product : productList){
            ProductShowDTO dto = new ProductShowDTO();
            dto.setProductName(product.getProductName());
            dto.setSalePrice(product.getSalePrice());
            dto.setProductId(product.getProductId());
            dto.setOnlineStatus(product.getOnlineStatus());
            dto.setCategoryId(product.getCategoryId());
            productShowDTOList.add(dto);
        }
        return productShowDTOList;
    }

    @Override
    public int addGoods(Product product) {
        return productMapper.addGoods(product);
    }

    @Override
    public int updateGoodsPrice(Product product) {
        return productMapper.updateGoodsPrice(product);
    }

    @Override
    public int updateGoodsStatus(Product product) {
        return productMapper.updateGoodsStatus(product);
    }

    @Override
    public int deleteGoods(int productId) {
        return productMapper.deleteGoods(productId);
    }

    @Override
    public List<ProductShowDTO> selectByName(String productName){
        List<ProductShowDTO> dto = productMapper.selectByName(productName);
        return dto;
    }

    @Override
    public ProductDetailDTO getProductDetail(Integer productId){
        Product p = productMapper.selectById(productId);
        if (p == null) {
            return null;
        }
        ProductDetailDTO dto = new ProductDetailDTO();
        dto.setProductName(p.getProductName());
        dto.setSalePrice(p.getSalePrice());
        dto.setProductId(p.getProductId());
        dto.setOnlineStatus(p.getOnlineStatus());
        dto.setCategoryId(p.getCategoryId());
        dto.setDescription(p.getDescription());
        dto.setImages(p.getImages());
        dto.setHasSpec(p.getHasSpec());
        ProductCategory pc = productCategoryMapper.showCategoryById(p.getCategoryId());
        dto.setCategoryName(pc.getCategoryName());
        if (p.getHasSpec() != null && p.getHasSpec() == 1) {
            List<ProductSpec> specs = productSpecMapper.selectByProductId(productId);
            dto.setSpecs(specs);
        }
        return dto;
    }
}
