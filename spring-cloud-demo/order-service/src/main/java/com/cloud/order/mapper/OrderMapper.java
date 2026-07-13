package com.cloud.order.mapper;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:55
 */



import com.cloud.order.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface OrderMapper {


    @Select("""
        select *
        from order_detail
        where id = #{id}
    """)
    Order findById(Long id);


}
