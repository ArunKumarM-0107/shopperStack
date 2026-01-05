package com.shopperstack.addresses;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopprtstack.endpoints.Addresses;

import io.restassured.response.Response;

public class GetSingleAddress extends BaseAPIClass {

	@Test(dependsOnMethods = "com.shopperstack.addresses.AddAddress.addAddress")
	public void getSingleAddress() {
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec)
		.auth().oauth2(Login.jwtToken)
		.pathParam("shopperId", Login.shopperId)
		.pathParam("addressId", AddAddress.addressId)
		.get(Addresses.getSingleAddress);
		
		resp.then().log().all();
		resp.then().statusCode(200);
	}
}
