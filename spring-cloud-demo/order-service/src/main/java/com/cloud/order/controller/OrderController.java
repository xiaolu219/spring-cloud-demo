package com.cloud.order.controller;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:57
 */



import com.cloud.order.entity.Order;
import com.cloud.order.service.OrderService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/order")
public class OrderController {


    private final OrderService orderService;


    public OrderController(OrderService orderService){

        this.orderService = orderService;

    }


    @GetMapping("/{id}")
    public Order findById(
            @PathVariable Long id){

        return orderService.findById(id);

    }


}
