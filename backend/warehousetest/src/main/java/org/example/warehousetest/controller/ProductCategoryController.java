package org.example.warehousetest.controller;
import org.example.warehousetest.service.ProductCategoryService;
import org.example.warehousetest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.example.warehousetest.entity.ProductCategory;
import java.util.List;
@RestController
@RequestMapping("/api/productcategory")
public class ProductCategoryController {

    @Autowired
    private ProductCategoryService productCategoryService;

    @GetMapping("/get")
    public List<ProductCategory> showAllCategory() {
        return productCategoryService.showAllCategory();
    }
}
