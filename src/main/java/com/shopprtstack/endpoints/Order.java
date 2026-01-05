package com.shopprtstack.endpoints;

public interface Order {

	public String placeOrder = "/shoppers/{shopperId}/orders";
	public String getOrder = "/shoppers/{shopperId}/orders";
	public String updateOrder = "/shoppers/{shopperId}/orders/{orderId}?status=DELIVERED";
	public String generateInvoice = "/shoppers/{shopperId}/orders/{orderId}/invoice";
}
