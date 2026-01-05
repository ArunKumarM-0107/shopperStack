package com.shopperstack.pojoUtility;

public class CartPojo {

	private int productId;
	private int quantity;
	
	public CartPojo(int productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}
	
	public CartPojo() {
		
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
}
