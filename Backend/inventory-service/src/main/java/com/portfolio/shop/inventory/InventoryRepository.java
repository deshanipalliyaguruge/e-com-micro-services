package com.portfolio.shop.inventory;import org.springframework.data.jpa.repository.*;import jakarta.persistence.LockModeType;import java.util.Optional;
interface InventoryRepository extends JpaRepository<Inventory,Long>{@Lock(LockModeType.PESSIMISTIC_WRITE)@Query("select i from Inventory i where i.productId=:id")Optional<Inventory> findForUpdate(Long id);}
