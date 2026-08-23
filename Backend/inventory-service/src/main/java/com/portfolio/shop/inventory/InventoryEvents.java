package com.portfolio.shop.inventory;import java.util.List;
record OrderCreated(Long orderId,Long userId,List<Item> items){record Item(Long productId,int quantity){}}
record InventoryResult(Long orderId,boolean reserved,String reason){}
