package com.cloud.gateway.filter;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 16:59
 */

//
//
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//
//@Component
//public class AuthGlobalFilter implements GlobalFilter, Ordered {
//
//
//    @Override
//    public Mono<Void> filter(
//            ServerWebExchange exchange,
//            GatewayFilterChain chain) {
//
//
//        ServerHttpRequest request =
//                exchange.getRequest();
//
//
//        String token =
//                request.getHeaders()
//                        .getFirst("Authorization");
//
//
//        System.out.println(
//                "收到token:" + token
//        );
//
//
//        if(token == null){
//
//            exchange.getResponse()
//                    .setStatusCode(
//                            HttpStatus.UNAUTHORIZED
//                    );
//
//            return exchange.getResponse()
//                    .setComplete();
//        }
//
//
//        return chain.filter(exchange);
//
//    }
//
//
//    @Override
//    public int getOrder() {
//
//        return 0;
//    }
//}



import com.cloud.gateway.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {


    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {


        System.out.println(
                "=====进入GlobalFilter====="
        );


        String path =
                exchange.getRequest()
                        .getURI()
                        .getPath();


        System.out.println(
                "请求路径:"
                        +
                        path
        );


        /**
         * 登录注册接口放行
         */
        if(path.startsWith("/user/login")
                ||
                path.startsWith("/user/register")){


            return chain.filter(exchange);

        }



        /**
         * 获取Authorization
         */
        String authorization =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst("Authorization");



        System.out.println(
                "token:"
                        +
                        authorization
        );



        /**
         * token不存在
         */
        if(authorization == null
                ||
                authorization.isEmpty()){


            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );


            return exchange.getResponse()
                    .setComplete();

        }



        /**
         * 判断Bearer格式
         */
        if(!authorization.startsWith("Bearer ")){

            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );


            return exchange.getResponse()
                    .setComplete();

        }



        /**
         * 截取JWT
         */
        String token =
                authorization.substring(7);



        try {


            /**
             * JWT解析
             */
            Claims claims =
                    JwtUtil.parse(token);



            String userId =
                    claims.getSubject();



            System.out.println(
                    "JWT解析成功,userId:"
                            +
                            userId
            );



            /**
             * ==========================
             *
             * 添加用户信息到请求头
             *
             * ==========================
             */


            ServerHttpRequest request =
                    exchange.getRequest()
                            .mutate()
                            .header(
                                    "X-User-Id",
                                    userId
                            )
                            .build();



            /**
             * 使用新的request继续执行
             */
            return chain.filter(
                    exchange.mutate()
                            .request(request)
                            .build()
            );



        }catch(Exception e){


            System.out.println(
                    "JWT解析失败"
            );


            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );


            return exchange.getResponse()
                    .setComplete();

        }


    }



    /**
     * 数字越小优先级越高
     */
    @Override
    public int getOrder() {

        return -1;

    }


}
