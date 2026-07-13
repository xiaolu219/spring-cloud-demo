package com.cloud.product.mapper;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-13
 * Time: 10:32
 */



import com.cloud.product.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface ProductMapper {


    @Select("""
        select *
        from product_detail
        where id = #{id}
    """)
    Product findById(Long id);


}
