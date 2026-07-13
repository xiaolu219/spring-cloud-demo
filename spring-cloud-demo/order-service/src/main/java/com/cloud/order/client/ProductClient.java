package com.cloud.order.client;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 11:24
 */



import com.cloud.order.entity.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(
        name="product-service"
)
public interface ProductClient {


    @GetMapping("/product/{id}")
    Product findById(
            @PathVariable Long id
    );

}
