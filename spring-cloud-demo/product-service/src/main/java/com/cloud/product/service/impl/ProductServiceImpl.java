package com.cloud.product.service.impl;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:33
 */



import com.cloud.product.entity.Product;
import com.cloud.product.mapper.ProductMapper;
import com.cloud.product.service.ProductService;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceImpl
        implements ProductService {


    private final ProductMapper productMapper;


    public ProductServiceImpl(ProductMapper productMapper){

        this.productMapper = productMapper;

    }


    @Override
    public Product findById(Long id){

        return productMapper.findById(id);

    }


}
