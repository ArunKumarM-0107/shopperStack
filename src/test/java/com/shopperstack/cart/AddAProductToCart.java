package com.shopperstack.cart;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import com.shopperstack.Login.Login;
import com.shopperstack.Login.ViewProducts;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.pojoUtility.CartPojo;
import com.shopprtstack.endpoints.Cart;

import io.restassured.response.Response;

public class AddAProductToCart extends BaseAPIClass{
	public static int itemId ;
	@Test(dependsOnMethods = "com.shopperstack.wishList.AddAProductToWishList.addAProductToWL")
	public void addAProduct() {
		CartPojo cpojo = new CartPojo(ViewProducts.productId,1);
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
				auth().oauth2(Login.jwtToken).pathParam("shopperId", Login.shopperId)
				.body(cpojo)
				.post(Cart.add);
		resp.then().log().all();
		resp.then().statusCode(201);
		JSONUtility jsonLib = new JSONUtility();
		int id = jsonLib.getDataOnJsonPath(resp, "data.itemId");
		itemId = id;
		System.out.println(itemId);
		
	}
}
