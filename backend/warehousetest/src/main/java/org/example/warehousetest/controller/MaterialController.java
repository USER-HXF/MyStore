package org.example.warehousetest.controller;

import org.example.warehousetest.service.MaterialService;
import org.example.warehousetest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.example.warehousetest.VO.MaterialVO;
import org.example.warehousetest.service.MaterialService;
import java.util.List;
@RestController
@RequestMapping("/api/material")
public class MaterialController {
    private final MaterialService materialService;
    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }
    @GetMapping("/get")
    public List<MaterialVO> getAllMaterials() {
        return materialService.getMaterial();
    }
}
