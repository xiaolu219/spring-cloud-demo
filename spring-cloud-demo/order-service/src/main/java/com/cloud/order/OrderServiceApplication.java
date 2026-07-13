package com.cloud.order;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 0:33
 */
@EnableFeignClients
@SpringBootApplication
@MapperScan("com.cloud.order.mapper")
public class OrderServiceApplication {


    public static void main(String[] args) {

        SpringApplication.run(
                OrderServiceApplication.class,args);

    }

}
