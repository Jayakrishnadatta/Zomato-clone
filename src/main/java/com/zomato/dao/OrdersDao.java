package com.zomato.dao;

import java.util.List;

import com.zomato.model.Orders;

public interface OrdersDao {

	public int addOrders(Orders order);
	int updateOrders(Orders orders);
	Orders getOrders(int orderId);
	int deleteOrders(int orderId);
	List<Orders> getAllOrders(int limit,int offset);
}
