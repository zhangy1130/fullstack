package com.example.demo.mapper;

import com.example.demo.entities.OrderItem;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderItemMapper {
    
    /**
     * 查询所有订单项
     * @return 订单项列表
     */
    @Select("SELECT id, order_id as orderId, product_id as productId, quantity, price FROM order_items")
    List<OrderItem> findAll();
    
    /**
     * 根据ID查询订单项
     * @param id 订单项ID
     * @return 订单项对象
     */
    @Select("SELECT id, order_id as orderId, product_id as productId, quantity, price FROM order_items WHERE id = #{id}")
    OrderItem findById(Long id);
    
    /**
     * 根据订单ID查询订单项
     * @param orderId 订单ID
     * @return 订单项列表
     */
    @Select("SELECT id, order_id as orderId, product_id as productId, quantity, price FROM order_items WHERE order_id = #{orderId}")
    List<OrderItem> findByOrderId(Long orderId);
    
    /**
     * 根据产品ID查询订单项
     * @param productId 产品ID
     * @return 订单项列表
     */
    @Select("SELECT id, order_id as orderId, product_id as productId, quantity, price FROM order_items WHERE product_id = #{productId}")
    List<OrderItem> findByProductId(Long productId);
    
    /**
     * 插入新订单项
     * @param orderItem 订单项对象
     * @return 影响行数
     */
    @Insert("INSERT INTO order_items(order_id, product_id, quantity, price) " +
            "VALUES(#{orderId}, #{productId}, #{quantity}, #{price})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OrderItem orderItem);
    
    /**
     * 批量插入订单项
     * @param orderItems 订单项列表
     * @return 影响行数
     */
    @Insert({
        "<script>",
        "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES ",
        "<foreach collection='list' item='item' separator=','>",
        "(#{item.orderId}, #{item.productId}, #{item.quantity}, #{item.price})",
        "</foreach>",
        "</script>"
    })
    int batchInsert(List<OrderItem> orderItems);
    
    /**
     * 更新订单项信息
     * @param orderItem 订单项对象
     * @return 影响行数
     */
    @Update("UPDATE order_items SET order_id = #{orderId}, product_id = #{productId}, " +
            "quantity = #{quantity}, price = #{price} WHERE id = #{id}")
    int update(OrderItem orderItem);
    
    /**
     * 根据ID删除订单项
     * @param id 订单项ID
     * @return 影响行数
     */
    @Delete("DELETE FROM order_items WHERE id = #{id}")
    int deleteById(Long id);
    
    /**
     * 根据订单ID删除订单项
     * @param orderId 订单ID
     * @return 影响行数
     */
    @Delete("DELETE FROM order_items WHERE order_id = #{orderId}")
    int deleteByOrderId(Long orderId);
}