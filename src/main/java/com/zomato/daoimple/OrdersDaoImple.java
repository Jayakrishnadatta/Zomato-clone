package com.zomato.daoimple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.zomato.dao.OrdersDao;
import com.zomato.model.Orders;
import com.zomato.util.DbConnector;

public class OrdersDaoImple implements OrdersDao {

	private static final String ADD_ORDERS ="insert into `orders`(`userId`,`restaurantId`,`totalAmount`,`orderStatus`,`payment`) values(?,?,?,?,?)";
	private static final String UPDATE_ORDERS = "update `orders` set `orderStatus`=?, `totalAmount`=? where `orderId`=?";
	private static final String GET_ORDERS ="select * from `orders` where `orderId`=?";
	private static final String DELETE_ORDERS = "delete from `orders` where `orderId`=?";
	private static final String GET_ALL_ORDERS = "select * from `orders` limit ?, ?";

	@Override
	public int addOrders(Orders order) {
		int generatedId = -1;
		try (Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(ADD_ORDERS, PreparedStatement.RETURN_GENERATED_KEYS);
				) {
			statement.setInt(1,order.getUserId());
			statement.setInt(2, order.getRestaurantId());
			statement.setFloat(3, order.getTotalAmount());
			statement.setString(4, order.getOrderStatus());
			statement.setString(5, order.getPayment());
			
			int affectedRows = statement.executeUpdate();
			if (affectedRows > 0) {
				try (ResultSet rs = statement.getGeneratedKeys()) {
					if (rs.next()) {
						generatedId = rs.getInt(1);
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return generatedId;
	}

	@Override
	public int updateOrders(Orders orders) {
			
		int executeUpdate=0;
		
		try(
				Connection connection = DbConnector.getConnection();		
				PreparedStatement statement = connection.prepareStatement(UPDATE_ORDERS);
				)
		{
			
			statement.setString(1, orders.getOrderStatus());
			statement.setFloat(2, orders.getTotalAmount());
			statement.setInt(3, orders.getOrderId());
			
			 executeUpdate = statement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return executeUpdate;
	}

	@Override
	public Orders getOrders(int orderId) {

		Orders orders=null;
		try (Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(GET_ORDERS);	
				)
		{
			statement.setInt(1, orderId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next())
			{
				int ordersId=executeQuery.getInt("orderId");
				int userId=executeQuery.getInt("userId");
				int restaurantId=executeQuery.getInt("restaurantId");
				float totalAmount=executeQuery.getFloat("totalAmount");
				String orderStatus=executeQuery.getString("orderStatus");
				Timestamp orderTime=executeQuery.getTimestamp("orderTime");
				String payment=executeQuery.getString("payment");
				
				orders=new Orders(userId, restaurantId, totalAmount, orderStatus, orderTime, payment);
				
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return orders;
	}

	@Override
	public int deleteOrders(int orderId) {
		int executeUpdate=0;
		try(Connection connection = DbConnector.getConnection();
		PreparedStatement statement = connection.prepareStatement(DELETE_ORDERS);
		) {
			statement.setInt(1, orderId);
			 executeUpdate = statement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		
		return executeUpdate;
	}

	@Override
	public List<Orders> getAllOrders(int limit,int offset ) {
		// TODO Auto-generated method stub
		List<Orders> order=new ArrayList<Orders>();
		
		try(Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(GET_ALL_ORDERS);
				) {
		statement.setInt(1, limit);
		statement.setInt(2,offset);
		ResultSet executeQuery = statement.executeQuery();
		while(executeQuery.next())
		{
			Orders orders=new Orders(executeQuery.getInt("orderId"),
					executeQuery.getInt("userId"),
					executeQuery.getInt("restaurantId"),
					executeQuery.getFloat("totalAmount"),
					executeQuery.getString("orderStatus"),
					executeQuery.getTimestamp("orderTime"),
					executeQuery.getString("payment")
					);
			order.add(orders);
		}
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return order;
	}

}
