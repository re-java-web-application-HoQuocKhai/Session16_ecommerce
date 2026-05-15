package com.re.ecommerce.repository;

import com.re.ecommerce.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @Query(value = "SELECT p.id, p.name, p.image_url, SUM(od.quantity) as total_sold " +
            "FROM order_details od JOIN products p ON od.product_id = p.id " +
            "JOIN orders o ON od.order_id = o.id WHERE o.status = 'CONFIRMED' " +
            "GROUP BY p.id, p.name, p.image_url ORDER BY total_sold DESC LIMIT 5",
            nativeQuery = true)
    List<Object[]> findTop5BestSellingProducts();
}
