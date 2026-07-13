package com.cloud.product.controller;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:33
 */




import com.cloud.product.entity.Product;
import com.cloud.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/product")
public class ProductController {


    @Value("${server.port}")
    private String port;


    @Autowired
    private ProductService productService;


    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id){

        System.out.println(
                "product-service端口：" + port
        );

        return productService.findById(id);
    }

}
