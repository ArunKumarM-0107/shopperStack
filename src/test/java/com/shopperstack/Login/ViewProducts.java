package com.shopperstack.Login;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;


import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopprtstack.endpoints.ViewProduct;

import io.restassured.response.Response;

public class ViewProducts extends BaseAPIClass {
	public static int productId;
	@Test(dependsOnMethods = "com.shopperstack.Login.Login.loginTest")
	public void viewProducts() {
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
		auth().oauth2(Login.jwtToken).get(ViewProduct.view);
		
		resp.then().log().all();
		resp.then().statusCode(200);
		JSONUtility jsonLib = new JSONUtility();
		int id = jsonLib.getDataOnJsonPath(resp, "data[100].productId");
		productId = id;
		System.out.println(id);
		
	}
}
