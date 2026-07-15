//package com.cloud.gateway.filter;
//
///**
// * Created with IntelliJ IDEA.
// * Description:
// * User: xiaolu
// * Date: 2026-07-15
// * Time: 16:21
// */
//
//
//
//
//
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//
//import java.util.Arrays;
//import java.util.List;
//
//
//@Component
//public class MyGatewayFilterFactory
//        extends AbstractGatewayFilterFactory<Object> {
//
//
//    /**
//     * 白名单接口
//     */
//    private static final List<String> WHITE_LIST =
//            Arrays.asList(
//                    "/user/login",
//                    "/user/register"
//            );
//
//
//
//    @Override
//    public GatewayFilter apply(Object config) {
//
//
//        return (exchange, chain) -> {
//
//
//            System.out.println(
//                    "=====进入自定义过滤器====="
//            );
//
//
//            /**
//             * 1. 获取请求路径
//             */
//            String path =
//                    exchange.getRequest()
//                            .getURI()
//                            .getPath();
//
//
//
//            System.out.println(
//                    "请求路径:"
//                            +
//                            path
//            );
//
//
//
//            /**
//             * 2. 白名单直接放行
//             */
//            for(String url: WHITE_LIST){
//
//                if(path.startsWith(url)){
//
//
//                    System.out.println(
//                            "白名单接口，直接放行"
//                    );
//
//
//                    return chain.filter(exchange);
//
//                }
//
//            }
//
//
//
//            /**
//             * 3. 获取Authorization
//             */
//            String authorization =
//                    exchange.getRequest()
//                            .getHeaders()
//                            .getFirst("Authorization");
//
//
//
//            System.out.println(
//                    "Authorization:"
//                            +
//                            authorization
//            );
//
//
//
//            /**
//             * 4. 判断Bearer格式
//             */
//            if(authorization == null
//                    ||
//                    !authorization.startsWith("Bearer ")){
//
//                System.out.println(
//                        "Token不存在或者格式错误"
//                );
//
//
//                return unauthorized(exchange);
//
//            }
//
//
//
//            /**
//             * 5. 截取真正token
//             */
//            String token =
//                    authorization.substring(7);
//
//
//
//            System.out.println(
//                    "真实Token:"
//                            +
//                            token
//            );
//
//
//
//            /**
//             * 6. 暂时放行
//             * 后面这里替换成JWT校验
//             */
//            return chain.filter(exchange);
//
//        };
//
//    }
//
//
//
//    /**
//     * 返回401
//     */
//    private Mono<Void> unauthorized(
//            ServerWebExchange exchange){
//
//
//        exchange.getResponse()
//                .setStatusCode(
//                        HttpStatus.UNAUTHORIZED
//                );
//
//
//        return exchange.getResponse()
//                .setComplete();
//
//    }
//
//
//}
