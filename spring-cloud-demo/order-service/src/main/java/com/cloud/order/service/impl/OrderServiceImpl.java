package com.cloud.order.service.impl;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:56
 */



import com.cloud.order.client.ProductClient;
import com.cloud.order.entity.Order;
import com.cloud.order.entity.Product;
import com.cloud.order.mapper.OrderMapper;
import com.cloud.order.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;


@Service
public class OrderServiceImpl implements OrderService {


    private final OrderMapper orderMapper;

    @Resource
    private ProductClient productClient;

    public OrderServiceImpl(OrderMapper orderMapper){

        this.orderMapper = orderMapper;

    }


    @Override
    public Order findById(Long id){

        Order order = orderMapper.findById(id);


        Product product =
                productClient.findById(order.getProductId());


        order.setProduct(product);


        return order;
    }

}
