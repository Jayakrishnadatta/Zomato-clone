package com.zomato.model;

import java.sql.Timestamp;

public class Orders {

	private int orderId;
	private int userId;
	private int restaurantId;
	private float totalAmount;
	private String orderStatus;
	private Timestamp orderTime;
	private String payment;
	
	public Orders(int userId,int restaurantId,float totalAmount,String orderStatus,Timestamp orderTime,String payment)
	{
		this.userId=userId;
		this.restaurantId=restaurantId;
		this.totalAmount=totalAmount;
		this.orderStatus=orderStatus;
		this.orderTime=orderTime;
		this.payment=payment;
		
	}
	
	public Orders(int orderId, int userId, int restaurantId, float totalAmount, String orderStatus, Timestamp orderTime,
			String payment) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.orderStatus = orderStatus;
		this.orderTime = orderTime;
		this.payment = payment;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public float getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatues(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Timestamp getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(Timestamp orderTime) {
		this.orderTime = orderTime;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", totalAmount="
				+ totalAmount + ", orderStatus=" + orderStatus + ", orderTime=" + orderTime + ", payment=" + payment
				+ "]";
	}
	
}
