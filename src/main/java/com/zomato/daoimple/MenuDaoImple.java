package com.zomato.daoimple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.zomato.dao.MenuDao;
import com.zomato.model.Menu;
import com.zomato.util.DbConnector;

public class MenuDaoImple implements MenuDao {

	private static final String ADD_MENU = "insert into `menu`(`itemName`,`description`,`price`,`category`,`isAvailable`,`restaurantId`) values(?,?,?,?,?,?)";
	private static final String UPDATE_MENU = "update `menu` set `itemName`=?, `description`=?, `price`=?, `category`=?, `isAvailable`=?, `restaurantId`=? where `menuId`=?";
	private static final String GET_MENU ="select * from `menu` where `menuId`=?";
	private static final String DELETE_MENU = "delete from `menu` where `menuId`=?";
	private static final String GET_ALL_MENU = "select * from `menu`";
	private static final String GET_ALL_MENU_BY_RESTAURANTID = "select * from `menu` where `restaurantId`=?";;

	@Override
	public int addMenu(Menu menu) {
		int executeUpdate=0;
		try(Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(ADD_MENU);	) {
			
			statement.setString(1,menu.getItemName());
			statement.setString(2,menu.getDescription());
			statement.setFloat(3,menu.getPrice());
			statement.setString(4,menu.getCategory());
			statement.setBoolean(5,menu.getIsAvailable());
			statement.setInt(6,menu.getRestaurantId());
			executeUpdate = statement.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return executeUpdate;
	}

	@Override
	public int updateMenu(Menu menu) {
		
		int executeUpdate=0;
		try(	Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_MENU);
				) {
				statement.setString(1, menu.getItemName());
				statement.setString(2, menu.getDescription());
				statement.setFloat(3, menu.getPrice());
				statement.setString(4, menu.getCategory());
				statement.setBoolean(5, menu.getIsAvailable());
				statement.setInt(6, menu.getRestaurantId());
				statement.setInt(7, menu.getMenuId());
				 executeUpdate = statement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public Menu getMenu(int menuId) {
		Menu menu=null;
		try ( Connection connection = DbConnector.getConnection(); 
				PreparedStatement statement = connection.prepareStatement(GET_MENU);
				) {
			statement.setInt(1, menuId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next())
			{
				String itemName=executeQuery.getString("itemName");
				String description=executeQuery.getString("description");
				float price=executeQuery.getFloat("price");
				String category=executeQuery.getString("category");
				boolean isAvailable=executeQuery.getBoolean("isAvailable");
				int restaurantId=executeQuery.getInt("restaurantId");
				
				menu=new Menu(itemName, description, price, category, isAvailable, restaurantId);
			}
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		return menu;
	}

	@Override
	public int deleteMenu(int menuId) {
		
		int executeUpdate=0;
		try( Connection connection = DbConnector.getConnection();
				PreparedStatement statement = connection.prepareStatement(DELETE_MENU);
				)
		{
			
			statement.setInt(1, menuId);
			executeUpdate = statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return executeUpdate;
	}

	@Override
	public List<Menu> getAllMenu() {
		
			List<Menu> menus=new ArrayList<Menu>();
			try (Connection connection = DbConnector.getConnection();
					Statement statement = connection.createStatement();
					
					)
			{
				ResultSet executeQuery = statement.executeQuery(GET_ALL_MENU);
				while(executeQuery.next()){
					Menu menu=new Menu(executeQuery.getInt("menuId"),
							executeQuery.getString("itemName"),
							executeQuery.getString("description"),
							executeQuery.getFloat("price"),
							executeQuery.getString("category"),
							executeQuery.getBoolean("isAvailable"),
							executeQuery.getInt("restaurantId"));	
							
					menus.add(menu);
					
				}
				
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		return menus;
	}

	@Override
	public List<Menu> getMenuByRestaurant(int restaurantId) {

		List<Menu> menus=new ArrayList<Menu>();
		try (Connection connection = DbConnector.getConnection();
				   PreparedStatement statement =connection.prepareStatement(GET_ALL_MENU_BY_RESTAURANTID);
				
				
				)
		{
			
			statement.setInt(1, restaurantId);
			
			ResultSet executeQuery = statement.executeQuery();
			
			
			
			
			
			while(executeQuery.next()){
				Menu menu=new Menu(executeQuery.getInt("menuId"),
						executeQuery.getString("itemName"),
						executeQuery.getString("description"),
						executeQuery.getFloat("price"),
						executeQuery.getString("category"),
						executeQuery.getBoolean("isAvailable"),
						executeQuery.getInt("restaurantId"));	
				menu.setImage(executeQuery.getString("image"));
						
				menus.add(menu);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	
	return menus;
	}

	
	

}
