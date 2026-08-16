package org.example.warehousetest.service.impl;
import org.example.warehousetest.entity.ProductCategory;
import org.example.warehousetest.mapper.ProductCategoryMapper;
import org.example.warehousetest.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Override
    public List<ProductCategory> showAllCategory() {
        List<ProductCategory> pcList = productCategoryMapper.showAllCategory();
        return pcList;
    }
}
