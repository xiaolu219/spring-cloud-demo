package com.cloud.order.controller;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-14
 * Time: 21:33
 */



import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/test")
@RefreshScope
public class TestController {


    @Value("${test.message}")
    private String message;


    @GetMapping
    public String test(){

        return message;

    }

}
