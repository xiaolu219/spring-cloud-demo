package com.cloud.order.controller;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:57
 */



import com.cloud.order.client.ProductClient;
import com.cloud.order.entity.Order;
import com.cloud.order.entity.Product;
import com.cloud.order.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/order")
public class OrderController {


    private final OrderService orderService;
    private ProductClient productClient;


    public OrderController(OrderService orderService,ProductClient productClient){

        this.orderService = orderService;
        this.productClient = productClient;

    }


    @GetMapping("/{id:\\d+}")
    public Order findById(
            @PathVariable Long id){

        return orderService.findById(id);

    }

    @Value("${test.message}")
    private String message;


    @GetMapping("/test")
    public String test(){

        return message;

    }

    @GetMapping("/stock/{id}")
    public Integer stock(
            @PathVariable("id") Long id
    ){

        return productClient.getStock(id);

    }

    @GetMapping("/testStock")
    public Integer testStock(){

        return productClient.getStock(1005L);

    }

    @GetMapping("/testFeign")
    public Product testFeign(){

        return productClient.findById(1005L);

    }




    @GetMapping("/product/stock")
    public Integer testStock(
            Long productId
    ){

        return productClient.getStock(productId);

    }

    @PostMapping("/addProduct")
    public Product addProduct(){

        Product product = new Product();

        product.setId(1008L);
        product.setProductName("电脑");
        product.setProductPrice(8000L);


        return productClient.add(product);
    }

//    @GetMapping("/testHeader")
//    public String testHeader(
//            @RequestHeader("username") String username
//    ){
//
//        return productClient.header(username);
//
//    }
        @GetMapping("/testHeader")
        public String testHeader(){

            return productClient.header();

        }




}
