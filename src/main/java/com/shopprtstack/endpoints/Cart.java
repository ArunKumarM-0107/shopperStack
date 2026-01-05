package com.shopprtstack.endpoints;

public interface Cart {

	public String add = "/shoppers/{shopperId}/carts";
	public String get = "/shoppers/{shopperId}/carts";
	public String update = "/shoppers/{shopperId}/carts/{itemId}";
}
