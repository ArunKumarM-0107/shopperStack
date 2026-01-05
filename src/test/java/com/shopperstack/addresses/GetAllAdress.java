package com.shopperstack.addresses;

import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopprtstack.endpoints.Addresses;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetAllAdress extends BaseAPIClass {

	@Test(dependsOnMethods = "com.shopperstack.Login.Login.loginTest")
	public void getAllAdress() {

		Response resp = given().relaxedHTTPSValidation().spec(reqSpec)
				.auth().oauth2(Login.jwtToken)
				.pathParam("shopperId", Login.shopperId)
				.get(Addresses.getAllAddress);
		resp.then().log().all();
		resp.then().statusCode(200);
		
	}

}
