package com.portfolio.shop.product; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.domain.*;
interface ProductRepository extends JpaRepository<Product,Long>{Page<Product> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String n,String c,Pageable p);}
