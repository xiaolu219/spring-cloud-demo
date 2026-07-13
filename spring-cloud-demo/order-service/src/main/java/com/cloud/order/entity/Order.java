package com.cloud.order.entity;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:55
 */



import lombok.Data;

import java.util.Date;


@Data
public class Order {


    private Long id;


    private Long userId;


    private Long productId;


    private Integer num;


    private Long price;


    private Integer deleteFlag;


    private Product product;

    private Date createTime;

    private Date updateTime;


}
