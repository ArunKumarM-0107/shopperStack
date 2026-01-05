package com.shopperstack.Login;
import static io.restassured.RestAssured.*;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopperstack.base.utility.BaseAPIClass;
import com.shopperstack.generic.utility.JSONUtility;
import com.shopperstack.pojoUtility.LoginPojo;
import com.shopprtstack.endpoints.LoginEndPoints;

import io.restassured.response.Response;

public class Login extends BaseAPIClass {
	public static String jwtToken;
	public static int shopperId;
	@Test
	public void loginTest() throws Throwable {
		
		LoginPojo lp = new LoginPojo(flib.readData("email"),flib.readData("password") ,flib.readData("role") );
		
		Response resp = given().relaxedHTTPSValidation().spec(reqSpec).
		body(lp).when().post(LoginEndPoints.login);
		
		resp.then().log().all();
		resp.then().statusCode(200);
		resp.then().time(Matchers.greaterThan(300L)).and().time(Matchers.lessThan(3500L));
		JSONUtility jsonLib = new JSONUtility();
		boolean emailVerification = jsonLib.verifyDataInResponse(resp,"$.data.email" , flib.readData("email"));
		Assert.assertTrue(emailVerification, "not verified");
		String token = jsonLib.getDataOnJsonPath(resp, "$.data.jwtToken");
		int id = jsonLib.getDataOnJsonPath(resp, "$.data.userId");
		shopperId = id;
		jwtToken = token;
		System.out.println(jwtToken);
		System.out.println(shopperId);
		
	}
}
