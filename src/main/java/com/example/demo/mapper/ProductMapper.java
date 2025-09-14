package com.example.demo.mapper;

import org.apache.ibatis.annotations.*;

import com.example.demo.entities.Product;

import java.util.List;


@Mapper
public interface ProductMapper {
    
    /**
     * 查询所有产品
     * @return 产品列表
     */
    @Select("SELECT id, name, price, category_id as categoryId, image FROM products")
    List<Product> findAll();
   
    
    /**
     * 根据ID查询产品
     * @param id 产品ID
     * @return 产品对象
     */
    @Select("SELECT id, name, price, category_id as categoryId, image FROM products WHERE id = #{id}")
    Product findById(Long id);
    
    /**
     * 根据分类ID查询产品
     * @param categoryId 分类ID
     * @return 产品列表
     */
    @Select("SELECT id, name, price, category_id as categoryId, image FROM products WHERE category_id = #{categoryId}")
    List<Product> findByCategoryId(Long categoryId);
    
    /**
     * 根据名称模糊查询产品
     * @param name 产品名称
     * @return 产品列表
     */
    @Select("SELECT id, name, price, category_id as categoryId, image FROM products WHERE name LIKE CONCAT('%', #{name}, '%')")
    List<Product> findByNameContaining(String name);
    
    /**
     * 插入新产品
     * @param product 产品对象
     * @return 影响行数
     */
    @Insert("INSERT INTO products(name, price, category_id, image) " +
            "VALUES(#{name}, #{price}, #{categoryId}, #{image})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);
    
    /**
     * 更新产品信息
     * @param product 产品对象
     * @return 影响行数
     */
    @Update("UPDATE products SET name = #{name}, price = #{price}, category_id = #{categoryId}, " +
            "image = #{image} WHERE id = #{id}")
    int update(Product product);
    
    /**
     * 根据ID删除产品
     * @param id 产品ID
     * @return 影响行数
     */
    @Delete("DELETE FROM products WHERE id = #{id}")
    int deleteById(Long id);
}