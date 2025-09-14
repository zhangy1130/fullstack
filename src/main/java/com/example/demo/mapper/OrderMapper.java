package com.example.demo.mapper;

import com.example.demo.entities.Order;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderMapper {
    
    /**
     * 查询所有订单
     * @return 订单列表
     */
    @Select("SELECT id, order_id as orderId, total_amount as totalAmount, " +
            "status, created_at as createdAt, updated_at as updatedAt FROM orders")
    List<Order> findAll();
    
    /**
     * 根据ID查询订单
     * @param id 订单ID
     * @return 订单对象
     */
    @Select("SELECT id, order_id as orderId,  total_amount as totalAmount, " +
            "status, created_at as createdAt, updated_at as updatedAt FROM orders WHERE id = #{id}")
    Order findById(Long id);
    
    /**
     * 根据订单ID查询订单
     * @param orderId 订单唯一标识
     * @return 订单对象
     */
    @Select("SELECT id, order_id as orderId,  total_amount as totalAmount, " +
            "status, created_at as createdAt, updated_at as updatedAt FROM orders WHERE order_id = #{orderId}")
    Order findByOrderId(String orderId);
    
    /**
     * 根据状态查询订单
     * @param status 订单状态
     * @return 订单列表
     */
    @Select("SELECT id, order_id as orderId,  total_amount as totalAmount, " +
            "status, created_at as createdAt, updated_at as updatedAt FROM orders WHERE status = #{status}")
    List<Order> findByStatus(String status);
    
    /**
     * 插入新订单
     * @param order 订单对象
     * @return 影响行数
     */
    @Insert("INSERT INTO orders(order_id,  total_amount) " +
            "VALUES(#{orderId}, #{totalAmount})")
    int insert(Order order);
    
    /**
     * 更新订单信息
     * @param order 订单对象
     * @return 影响行数
     */
    @Update("UPDATE orders SET total_amount = #{totalAmount}, " +
            "status = #{status}, updated_at = NOW() WHERE id = #{id}")
    int update(Order order);
    
    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新状态
     * @return 影响行数
     */
    @Update("UPDATE orders SET status = #{status}, updated_at = NOW() WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    
    /**
     * 根据ID删除订单
     * @param id 订单ID
     * @return 影响行数
     */
    @Delete("DELETE FROM orders WHERE id = #{id}")
    int deleteById(Long id);
}