package com.cloud.gateway.filter;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 16:54
 */



import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class LogGlobalFilter
        implements GlobalFilter, Ordered {


    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {


        System.out.println("===== 请求开始 =====");


        // 请求路径
        System.out.println(
                "请求路径:"
                        +
                        exchange.getRequest()
                                .getPath()
        );


        // 请求方法
        System.out.println(
                "请求方法:"
                        +
                        exchange.getRequest()
                                .getMethod()
        );


        // 客户端IP
        System.out.println(
                "客户端IP:"
                        +
                        exchange.getRequest()
                                .getRemoteAddress()
        );


        long start =
                System.currentTimeMillis();



        return chain.filter(exchange)
                .then(
                        Mono.fromRunnable(() -> {

                            long end =
                                    System.currentTimeMillis();


                            System.out.println(
                                    "耗时:"
                                            +
                                            (end-start)
                                            +
                                            "ms"
                            );


                            System.out.println(
                                    "===== 请求结束 ====="
                            );

                        })
                );

    }


    @Override
    public int getOrder() {

        return 0;
    }
}
