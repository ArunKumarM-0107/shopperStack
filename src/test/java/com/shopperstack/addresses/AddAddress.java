package com.shopperstack.addresses;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import com.shopperstack.Login.Login;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.ExcelFileUtility;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.pojoUtility.AddressPojo;
import com.shopprtstack.endpoints.Addresses;

import io.restassured.response.Response;

public class AddAddress extends BaseAPIClass {
	public static  int addressId;
	@Test(dependsOnMethods = "com.shopperstack.Login.Login.loginTest")
	public void addAddress() throws Throwable {
		ExcelFileUtility elib = new ExcelFileUtility();
		
		String buildinginfo = elib.getData("Sheet1", 1, 1);
		String city = elib.getData("Sheet1", 1, 2);
		String country = elib.getData("Sheet1", 1, 3);
		String landmark = elib.getData("Sheet1", 1, 4);
		String name = elib.getData("Sheet1", 1, 5);
		String phone = elib.getData("Sheet1", 1, 6);
		String pincode = elib.getData("Sheet1", 1, 7);
		String state = elib.getData("Sheet1", 1, 8);
		String streetInfo = elib.getData("Sheet1", 1, 8);
		String type = elib.getData("Sheet1", 1, 9);
		
		AddressPojo adress =
				new AddressPojo(1, buildinginfo, city, country, landmark, name, phone, pincode, state, streetInfo, type);
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec)
		.pathParam("shopperId", Login.shopperId).
		auth().oauth2(Login.jwtToken).
		body(adress).
		when().post(Addresses.add);
		
		resp.then().log().all();
		resp.then().statusCode(201);
		addressId = new JSONUtility().getDataOnJsonPath(resp, "data.addressId");
		System.out.println(addressId);
		
	}
}
