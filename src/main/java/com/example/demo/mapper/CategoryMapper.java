package com.example.demo.mapper;

import com.example.demo.entities.Category;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CategoryMapper {
    
    /**
     * 查询所有分类
     * @return 分类列表
     */
    @Select("SELECT id, name FROM categories")
    List<Category> findAll();
    
    /**
     * 根据ID查询分类
     * @param id 分类ID
     * @return 分类对象
     */
    @Select("SELECT id, name FROM categories WHERE id = #{id}")
    Category findById(Long id);
    
    /**
     * 根据名称模糊查询分类
     * @param name 分类名称
     * @return 分类列表
     */
    @Select("SELECT id, name FROM categories WHERE name LIKE CONCAT('%', #{name}, '%')")
    List<Category> findByNameContaining(String name);
    
    /**
     * 插入新分类
     * @param category 分类对象
     * @return 影响行数
     */
    @Insert("INSERT INTO categories(name) VALUES(#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);
    
    /**
     * 更新分类信息
     * @param category 分类对象
     * @return 影响行数
     */
    @Update("UPDATE categories SET name = #{name} WHERE id = #{id}")
    int update(Category category);
    
    /**
     * 根据ID删除分类
     * @param id 分类ID
     * @return 影响行数
     */
    @Delete("DELETE FROM categories WHERE id = #{id}")
    int deleteById(Long id);
    
    /**
     * 根据产品分类ID查询分类信息
     * @param categoryId 产品分类ID
     * @return 分类对象
     */
    @Select("SELECT id, name FROM categories WHERE id = #{categoryId}")
    Category findByCategoryId(Long categoryId);
}