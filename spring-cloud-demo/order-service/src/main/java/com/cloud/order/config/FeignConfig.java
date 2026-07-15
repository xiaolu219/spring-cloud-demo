package com.cloud.order.config;

import feign.RequestInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 11:19
 */
//@Configuration
//public class FeignConfig {
//
//
//    @Bean
//    public RequestInterceptor requestInterceptor(){
//
//        return template -> {
//
//            template.header(
//                    "username",
//                    "xiaolu"
//            );
//
//        };
//    }
//
//}

@Configuration
public class FeignConfig {


    @Bean
    public RequestInterceptor requestInterceptor(){

        return template -> {

            ServletRequestAttributes attributes =
                    (ServletRequestAttributes)
                            RequestContextHolder.getRequestAttributes();


            if(attributes != null){

                HttpServletRequest request =
                        attributes.getRequest();


                String token =
                        request.getHeader("Authorization");


                System.out.println("收到Header:" + token);


                if(token != null){

                    template.header(
                            "Authorization",
                            token
                    );

                }

            }

        };
    }

}
