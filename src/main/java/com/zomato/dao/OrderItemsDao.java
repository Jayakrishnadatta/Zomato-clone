package com.zomato.dao;

import java.util.List;

import com.zomato.model.OrderItems;

public interface OrderItemsDao {
	int addOrderItem(OrderItems orderitem);
	OrderItems getOrderItems(int orderItemId);
	int deleteOrderItem(int OrderItemId);
	List<OrderItems> getAllOrderItems(int limit,int Offset);

}
