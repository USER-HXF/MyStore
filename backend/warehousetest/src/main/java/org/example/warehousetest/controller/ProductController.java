package org.example.warehousetest.controller;

import org.example.warehousetest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.example.warehousetest.DTO.ProductShowDTO;
import org.example.warehousetest.DTO.ProductDetailDTO;
import org.example.warehousetest.entity.Product;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService = productService;
    }
    @GetMapping("/show")
    public List<ProductShowDTO> showGoods(){
      return productService.showAllProducts();
    }

    @GetMapping("/detail/{productId}")
    public ProductDetailDTO getProductDetail(@PathVariable Integer productId){
        return productService.getProductDetail(productId);
    }

    @PostMapping("/add")
    public String addGoods(@RequestBody Product product) {
        int rows = productService.addGoods(product);
        return rows > 0 ? "新增成功" : "新增失败";
    }

    @PutMapping("/price")
    public String updateGoodsPrice(@RequestBody Product product){
        int rows = productService.updateGoodsPrice(product);
        return rows > 0 ? "修改成功" : "修改失败";
    }

    @PutMapping("/status")
    public String updateGoodsStatus(@RequestBody Product product){
        int rows = productService.updateGoodsStatus(product);
        return rows > 0 ? "修改成功" : "修改失败";
    }

    @PutMapping("/delete")
    public String deleteGoods(@RequestBody Product product){
        int rows = productService.deleteGoods(product.getProductId());
        return rows > 0 ? "删除成功" : "删除失败";
    }

    @PostMapping("/search")
    public List<ProductShowDTO> searchGoods(@RequestBody Product product){
        return productService.selectByName(product.getProductName());
    }
}
