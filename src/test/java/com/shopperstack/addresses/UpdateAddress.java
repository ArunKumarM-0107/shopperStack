package com.shopperstack.addresses;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import com.shopperstack.Login.Login;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.ExcelFileUtility;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.generic.utility.JavaUtility;
import com.shopperstack.pojoUtility.AddressPojo;
import com.shopprtstack.endpoints.Addresses;

import io.restassured.response.Response;

public class UpdateAddress extends BaseAPIClass {

	@Test(dependsOnMethods = "com.shopperstack.addresses.AddAddress.addAddress")
	public void updatAddress() throws Throwable {

		ExcelFileUtility elib = new ExcelFileUtility();

		String buildinginfo = elib.getData("Sheet1", 1, 1);
		String city = elib.getData("Sheet1", 1, 2);
		String country = elib.getData("Sheet1", 1, 3);
		String landmark = elib.getData("Sheet1", 1, 4);
		String name = elib.getData("Sheet1", 1, 5) +""+ new JavaUtility().generateRandomNum();
		String phone = elib.getData("Sheet1", 1, 6);
		String pincode = elib.getData("Sheet1", 1, 7);
		String state = elib.getData("Sheet1", 1, 8);
		String streetInfo = elib.getData("Sheet1", 1, 8);
		String type = elib.getData("Sheet1", 1, 9);

		AddressPojo adress = new AddressPojo(1, buildinginfo, city, country, landmark, name , phone, pincode, state,
				streetInfo, type);
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
		auth().oauth2(Login.jwtToken).
		pathParam("shopperId", Login.shopperId).
		pathParam("addressId", AddAddress.addressId)
		.body(adress)
		.when().put(Addresses.update);
		
		resp.then().log().all();
		resp.then().statusCode(200);
		boolean actName = new JSONUtility().verifyDataInResponse(resp, "data.name",name);
		Assert.assertTrue(actName, "name is not verified");
		
	}
}
