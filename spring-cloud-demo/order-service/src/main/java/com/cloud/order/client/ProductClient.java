package com.cloud.order.client;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 11:24
 */



import com.cloud.order.config.FeignConfig;
import com.cloud.order.entity.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;


@FeignClient(
        name="product-service",
        configuration = FeignConfig.class
)
public interface ProductClient {


    @GetMapping("/product/{id}")
    Product findById(
            @PathVariable("id") Long id
    );

    @GetMapping("/product/stock")
    Integer getStock(
            @RequestParam("productId") Long productId
    );

    @PostMapping("/product")
    Product add(
            @RequestBody Product product
    );

//    @GetMapping("/header")
//    String header(
//            @RequestHeader("username") String username
//    );
//        @GetMapping("/header")
//        String header();

        @GetMapping("/product/header")
        String header();





}
