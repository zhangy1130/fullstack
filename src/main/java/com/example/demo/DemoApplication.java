package com.example.demo;

import java.util.List;
import java.util.UUID;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Category;
import com.example.demo.entities.Order;
import com.example.demo.mapper.CategoryMapper;
import com.example.demo.mapper.OrderItemMapper;
import com.example.demo.mapper.OrderMapper;

@SpringBootApplication
@RestController
@RequestMapping("/api")
@MapperScan("com.example.demo.mapper")
public class DemoApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


    
    // 模拟数据
    // private List<Product> products = Arrays.asList(
        
    //     new Product(1L, "无线蓝牙耳机", 299.00, (long) 1, "earphones.jpeg"),
    //     new Product(2L, "智能手机", 3999.00, (long) 1, "smartphone.jpeg"),
    //     new Product(3L, "男士休闲衬衫", 199.00, (long) 2, "MenShirt.jpeg"),
    //     new Product(4L, "女士时尚手包", 599.00, (long) 2, "Handbag.jpg"),
    //     new Product(5L, "现代简约台灯", 159.00, (long) 3, "DeskLamp.jpg"),
    //     new Product(6L, "高档护肤品套装", 899.00, (long) 4, "SkinProductSet.jpg"),
    //     new Product(7L, "进口咖啡豆", 99.00, (long) 5, "CoffeeBeans.jpeg"),
    //     new Product(8L, "智能手表", 1299.00, (long) 1, "SmartWatch.jpg")
    
    
    @Autowired
    private CategoryMapper categoryMapper;


    
    // 分类API
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {

        return ResponseEntity.ok(categoryMapper.findAll());
    }

    @Autowired
    OrderMapper orderMapper;

    @Autowired
    OrderItemMapper orderItemMapper;
    
    // 订单API
    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@RequestBody Order orderRequest) {
        orderRequest.setOrderId(UUID.randomUUID().toString());
        orderMapper.insert(orderRequest);

        // set order for every order item
        orderRequest.getItems().forEach(item -> item.setOrderId(orderRequest.getOrderId()));
        orderItemMapper.batchInsert(orderRequest.getItems());



        // 在实际应用中，这里会处理订单创建逻辑，如验证、保存到数据库等
        // Order response = new Order(
        //     UUID.randomUUID().toString(),
        //     "订单创建成功",
        //     orderRequest.getItems(),
        //     orderRequest.getTotalAmount()
        // );
        
        return ResponseEntity.ok(orderRequest);
    }
    
    // 实体类
    
    
}