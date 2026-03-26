package com.zomato.daoimple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.zomato.dao.OrderItemsDao;
import com.zomato.model.OrderItems;
import com.zomato.util.DbConnector;

public class OrderItemDaoImple implements OrderItemsDao {

	private static final String ADD_ORDERITEMS = "insert into `orderItems`(`orderId`,`menuId`,`quantity`,`itemPrice`,`subTotal`) values(?,?,?,?,?)";
	private static final String GET_ORDERITEM = "select * from `orderItems` where `orderItemId`=?";

	@Override
	public int addOrderItem(OrderItems orderitem) {
		int executeUpdate=0;
		try (Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(ADD_ORDERITEMS);
				) {
			statement.setInt(1, orderitem.getOrderId());
			statement.setInt(2, orderitem.getMenuId());
			statement.setInt(3, orderitem.getQuantity());
			statement.setDouble(4, orderitem.getItemPrice());
			statement.setDouble(5, orderitem.getSubTotal());
			 executeUpdate = statement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return executeUpdate;
	}

	

	@Override
	public OrderItems getOrderItems(int orderItemId) {
		// TODO Auto-generated method stub
		
		OrderItems orderItems=null;
		try (Connection connection = DbConnector.getConnection();
		PreparedStatement statement = connection.prepareStatement(GET_ORDERITEM);){
			statement.setInt(1, orderItemId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next()){
				int orderItemIds = executeQuery.getInt("orderItemId");
				int orderId = executeQuery.getInt("orderId");
				int menuId = executeQuery.getInt("menuId");
				int quantity = executeQuery.getInt("quantity");
				double itemPrice = executeQuery.getDouble("itemPrice");
				double subTotal = executeQuery.getDouble("subTotal");
				orderItems=new OrderItems(orderItemIds,orderId,menuId,quantity,itemPrice,subTotal);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderItems;
	}

	@Override
	public int deleteOrderItem(int OrderItemId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<OrderItems> getAllOrderItems(int limit, int Offset) {
			List<OrderItems> orderItem=new ArrayList<OrderItems>();
			try (Connection connection = DbConnector.getConnection();
					PreparedStatement statement = connection.prepareStatement(GET_ORDERITEM);){
						statement.setInt(1, limit);
						statement.setInt(2, Offset);
						
						ResultSet executeQuery = statement.executeQuery();
						while(executeQuery.next()){
							OrderItems orderItems=new OrderItems(
							executeQuery.getInt("orderItemId"),
							executeQuery.getInt("orderId"),
							executeQuery.getInt("menuId"),
							executeQuery.getInt("quantity"),
							executeQuery.getDouble("itemPrice"),
							executeQuery.getDouble("subTotal"));
							orderItem.add(orderItems);
						}
						
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
		return orderItem;
	}

}
