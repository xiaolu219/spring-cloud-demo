package com.cloud.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 16:48
 */
@Component
public class LoginGlobalFilter
        implements GlobalFilter, Ordered {


    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {


        String token =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst("Authorization");


        if(token == null){

            System.out.println("没有token");

            exchange.getResponse()
                    .setStatusCode(
                            HttpStatus.UNAUTHORIZED
                    );

            return exchange
                    .getResponse()
                    .setComplete();
        }


        return chain.filter(exchange);
    }


    @Override
    public int getOrder(){

        return 0;
    }
}
