package com.shopperstack.wishList;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.Login.ViewProducts;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.pojoUtility.WishListPojo;
import com.shopprtstack.endpoints.WishList;

import io.restassured.response.Response;

public class AddAProductToWishList extends BaseAPIClass{

	@Test(dependsOnMethods = "com.shopperstack.Login.ViewProducts.viewProducts")
	public void addAProductToWL() {
		
		WishListPojo wlistPojo = new WishListPojo(ViewProducts.productId, 0);
		System.out.println(Login.shopperId);
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
				auth().oauth2(Login.jwtToken).pathParam("shopperId", Login.shopperId)
				.body(wlistPojo)
				.post(WishList.addAProduct);
		resp.then().log().all();
		resp.then().statusCode(201);
		JSONUtility jsonlib =  new JSONUtility();
		boolean productId = jsonlib.verifyDataInResponse(resp, "$.data.productId",""+ViewProducts.productId );
		Assert.assertTrue(productId,"not verified");
	}
}
