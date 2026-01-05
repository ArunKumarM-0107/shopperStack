package com.shopprtstack.endpoints;

public interface WishList {
		
 	
	public String addAProduct = "/shoppers/{shopperId}/wishlist";
	public String getAProduct = "/shoppers/{shopperId}/wishlist";
	public String deleteAProduct = "/shoppers/{shopperId}/wishlist/{productId}";
}
