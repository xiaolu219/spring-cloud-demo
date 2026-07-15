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
import jakarta.servlet.http.HttpServletRequest;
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


//    @GetMapping("/{id}")
//    public Product findById(@PathVariable Long id){
//
//        System.out.println(
//                "product-service端口：" + port
//        );
//
//        return productService.findById(id);
//    }
//            @GetMapping("/{id}")
//            public Product getById(
//                    @PathVariable Long id,
//                    HttpServletRequest request,
//                      @RequestParam String token
//            ){
//
//                System.out.println(
//                        "Gateway传来的Header:"
//                                + request.getHeader("X-Test")
//                );
//
//
//                System.out.println(token);
//
//
//                Product product = new Product();
//
//                product.setId(id);
//                product.setProductName("手机");
//                product.setProductPrice(5999L);
//
//                return product;
//            }

    @GetMapping("/{id}")
    public Product get(
            @PathVariable Long id,
            HttpServletRequest request,
            @RequestHeader("X-User-Id") String userId
    ){




        System.out.println(
                "当前用户:"
                        + userId
        );


        return productService.findById(id);

    }




    @GetMapping("/stock")
    public Integer getStock(
            @RequestParam("productId") Long productId
    ){

        System.out.println("查询商品库存:" + productId);

        return 888;
    }

    @PostMapping("/product")
    public Product add(
            @RequestBody Product product
    ){

        System.out.println(product);


        product.setProductName("Feign创建商品");

        return product;
    }

//    @GetMapping("/header")
//    public String header(
//            @RequestHeader("username") String username
//    ){
//
//        System.out.println("收到username:" + username);
//
//        return username;
//
//    }

    @GetMapping("/header")
    public String header(
            @RequestHeader("Authorization") String token
    ){

        return token;

    }

}
