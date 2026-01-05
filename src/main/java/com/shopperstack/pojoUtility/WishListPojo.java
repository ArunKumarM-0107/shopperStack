package com.shopperstack.pojoUtility;

public class WishListPojo {

	private int productId;
	private int quantity;
	
	
	public WishListPojo(int productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}
	
	public WishListPojo() {
		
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
