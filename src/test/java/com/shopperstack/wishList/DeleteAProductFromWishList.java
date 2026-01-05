package com.shopperstack.wishList;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.Login.ViewProducts;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopprtstack.endpoints.WishList;

import io.restassured.response.Response;

public class DeleteAProductFromWishList extends BaseAPIClass {

	
	@Test(dependsOnMethods = "com.shopperstack.wishList.GetAProductFromWishList.getAProductFromWL")
	public void deleteAProductFromWl() {
		System.out.println(Login.shopperId);
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
				auth().oauth2(Login.jwtToken).pathParam("shopperId", Login.shopperId)
				.pathParam("productId", ViewProducts.productId)
				.delete(WishList.deleteAProduct);
		resp.then().log().all();
		resp.then().statusCode(204);
		
	}
}
