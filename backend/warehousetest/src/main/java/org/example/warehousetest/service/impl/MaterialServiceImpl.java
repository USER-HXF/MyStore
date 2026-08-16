package org.example.warehousetest.service.impl;

import org.example.warehousetest.entity.MaterialCategory;
import org.example.warehousetest.service.MaterialService;
import org.example.warehousetest.entity.Material;
import org.example.warehousetest.mapper.MaterialMapper;
import org.example.warehousetest.mapper.MaterialCategoryMapper;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.warehousetest.VO.MaterialVO;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialMapper materialMapper;
    @Autowired
    private MaterialCategoryMapper materialCategoryMapper;

    @Override
    public List<MaterialVO> getMaterial(){
        List<Material> mList = materialMapper.getMaterial();
        List<MaterialCategory> categoryList = materialCategoryMapper.getMaterialCategory();
        List<MaterialVO> voList = new ArrayList<MaterialVO>();
        for (MaterialCategory category : categoryList) {
            MaterialVO vo = new MaterialVO();
            vo.setMatCategoryId(category.getMatCategoryId());
            vo.setCategoryName(category.getCategoryName());
            List<Material> tempList = new ArrayList<>();
            for (Material m : mList) {
                if(category.getMatCategoryId().equals(m.getMatCategoryId())){
                    tempList.add(m);
                }
            }
            vo.setMaterialList(tempList);
            voList.add(vo);
        }
        return voList;
    }
}
