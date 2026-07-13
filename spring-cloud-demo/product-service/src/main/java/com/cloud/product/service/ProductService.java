package com.cloud.product.service;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:33
 */



import com.cloud.product.entity.Product;


public interface ProductService {


    Product findById(Long id);


}
