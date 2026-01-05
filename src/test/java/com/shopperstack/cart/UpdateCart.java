package com.shopperstack.cart;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.Login.ViewProducts;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.pojoUtility.CartPojo;
import com.shopprtstack.endpoints.Cart;

import io.restassured.response.Response;

public class UpdateCart extends BaseAPIClass {
	@Test(dependsOnMethods = "com.shopperstack.cart.AddAProductToCart.addAProduct")
	public void updateCart() {
		CartPojo cpojo = new CartPojo(ViewProducts.productId,5);
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
				auth().oauth2(Login.jwtToken).pathParam("shopperId", Login.shopperId)
				.pathParam("itemId", AddAProductToCart.itemId)
				.body(cpojo)
				.put(Cart.update);
		resp.then().log().all();
		resp.then().statusCode(200);
		
		
		
	}
}
