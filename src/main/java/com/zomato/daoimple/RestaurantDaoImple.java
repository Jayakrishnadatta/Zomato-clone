package com.zomato.daoimple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.zomato.dao.RestaurantDao;
import com.zomato.model.Restaurant;
import com.zomato.util.DbConnector;

public class RestaurantDaoImple implements RestaurantDao {

	private static final String Add_RESTAURANT = "insert into `restaurant`(`name`,`description`,`address`,`phoneNumber`,`rating`,`isOpen`,`image`,`ownerId`)"
			+ "values(?,?,?,?,?,?,?,?)";
	private static final String UPDATE_RESTAURANT = "update `restaurant` set `name`=?,`description`=?,`address`=?,`phoneNumber`=?,`rating`=?,`isOpen`=?"
			+ "where `restaurantId`=?";
	private static final String GET_RESTAURANT = "select * from `restaurant`"
			+ "Where `restaurantId`=?";
	private static final String DELETE_RESTAURANT ="delete from `restaurant`"
			+ "where `restaurantId`=?";
	private static final String GET_ALL_RESTAURANT = "select * from `restaurant`";
	
	@Override
	public int addRestaurant(Restaurant restaurant,String imagepath) {
		int executeUpdate=0;
		try (Connection connection = DbConnector.getConnection();

				PreparedStatement statement = connection.prepareStatement(Add_RESTAURANT);){
			
			statement.setString(1, restaurant.getName());
			statement.setString(2, restaurant.getDescription());
			statement.setString(3, restaurant.getAddress());
			statement.setString(4, restaurant.getPhoneNumber());
			statement.setFloat(5, restaurant.getRating());
			statement.setString(6, restaurant.getIsOpen());
			statement.setInt(8, restaurant.getOwnerId());
			
			statement.setString(7, restaurant.getImage());
			
			 executeUpdate = statement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

		return executeUpdate;
	}

	@Override
	public int updateRestaurant(Restaurant restaurant) {
		
		int executeUpdate2=0;
		
		try(		Connection connection = DbConnector.getConnection();
				PreparedStatement statement=connection.prepareStatement(UPDATE_RESTAURANT);
				) {
				
			statement.setString(1, restaurant.getName());
			statement.setString(2, restaurant.getDescription());
			statement.setString(3, restaurant.getAddress());
			statement.setString(4, restaurant.getPhoneNumber());
			statement.setFloat(5, restaurant.getRating());
			statement.setString(6, restaurant.getIsOpen());
			statement.setInt(7, restaurant.getRestaurantId());
			
			executeUpdate2 = statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return executeUpdate2;
	}

	@Override
	public Restaurant getRestaurant(int restaaurantId) {
		Restaurant restaurant=null;
		try( Connection connection = DbConnector.getConnection();
				PreparedStatement statement=connection.prepareStatement(GET_RESTAURANT);
				){
			statement.setInt(1,restaaurantId);
			
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next())
			{
				String name=executeQuery.getString("name");
				String description=executeQuery.getString("description");
				String phoneNumber=executeQuery.getString("phoneNumber");
				String address=executeQuery.getString("address");
				String isOpen=executeQuery.getString("isOpen");
				float rating=executeQuery.getFloat("rating");
				String image=executeQuery.getString("image");
				
				restaurant = new Restaurant(name, description, phoneNumber, address, isOpen, rating, image);
				restaurant.setRestaurantId(executeQuery.getInt("restaurantId"));
			}
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return restaurant;

	}

	@Override
	public int deleterRstaurant(int restaurantId) {
		int executeUpdate=0;
		try( Connection connection = DbConnector.getConnection(); 
				PreparedStatement statement = connection.prepareStatement(DELETE_RESTAURANT);	) {
			statement.setInt(1, restaurantId);
			 executeUpdate = statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		List<Restaurant> restaurants=new ArrayList<Restaurant>();
		try( Connection connection = DbConnector.getConnection(); 
				Statement statement = connection.createStatement();
				) {
			ResultSet executeQuery = statement.executeQuery(GET_ALL_RESTAURANT);
			
				while(executeQuery.next())
				{
				 Restaurant restaurant=new Restaurant(executeQuery.getString("name"),
					executeQuery.getString("description"),
					executeQuery.getString("phoneNumber"),
					executeQuery.getString("address"),
					executeQuery.getString("isOpen"),
					executeQuery.getFloat("rating"),
					executeQuery.getString("image"));
				 restaurant.setRestaurantId(executeQuery.getInt("restaurantId"));
				 restaurants.add(restaurant);
					
				}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return restaurants;
	}

	



}
