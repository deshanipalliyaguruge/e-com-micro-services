package com.portfolio.shop.order;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
interface OrderRepository extends JpaRepository<CustomerOrder,Long>{List<CustomerOrder>findByUserIdOrderByCreatedAtDesc(Long userId);}
