package com.shopperstack.order;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import com.shopperstack.Login.Login;
import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.ExcelFileUtility;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.pojoUtility.AddressPojo;
import com.shopperstack.pojoUtility.OrderPojo;
import com.shopprtstack.endpoints.Order;

import io.restassured.response.Response;

public class PlaceOrder extends BaseAPIClass {
	public static String orderId;

	@Test(dependsOnMethods = "com.shopperstack.wishList.AddAProductToWishList.addAProductToWL")
	public void placeOrder() throws Throwable {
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

		AddressPojo adress = new AddressPojo(1, buildinginfo, city, country, landmark, name, phone, pincode, state,
				streetInfo, type);
		OrderPojo order = new OrderPojo(adress, "COD");

		Response resp = given().relaxedHTTPSValidation().auth().oauth2(Login.jwtToken)
				.pathParam("shopperId", Login.shopperId).body(order).when().post(Order.placeOrder);

		resp.then().log().all();
		orderId = new JSONUtility().getDataOnJsonPath(resp, ".data.orderId");
	}
}
