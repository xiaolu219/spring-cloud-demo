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
public class Product {

    private Long id;

    private String productName;

    private Long productPrice;

    private Integer state;

    private Date createTime;
    private Date updateTime;
}
