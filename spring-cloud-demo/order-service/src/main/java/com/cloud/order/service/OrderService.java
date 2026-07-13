package com.cloud.order.service;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:56
 */


import com.cloud.order.entity.Order;


public interface OrderService {


    Order findById(Long id);


}
