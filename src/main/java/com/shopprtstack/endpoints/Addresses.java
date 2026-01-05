package com.shopprtstack.endpoints;

public interface Addresses {
	
	public String add = "/shoppers/{shopperId}/address";
	public String getSingleAddress = "/shoppers/{shopperId}/address/{addressId}";
	public String getAllAddress = "/shoppers/{shopperId}/address";
	public String update ="/shoppers/{shopperId}/address/{addressId}";
}
