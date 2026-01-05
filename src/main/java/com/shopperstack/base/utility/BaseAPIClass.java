package com.shopperstack.base.utility;

import org.testng.annotations.BeforeSuite;

import com.shopperstack.generic.utility.FileUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIClass {

	public FileUtility flib = new FileUtility();
	protected static RequestSpecification reqSpec ;
	protected static ResponseSpecification resSpec;

	@BeforeSuite
	public void congigueBS() throws Throwable {
		
		
		//configue all common reusable request specification
		RequestSpecBuilder reqSpecbuild = new RequestSpecBuilder()
				.setBaseUri(flib.readData("BaseUri"))
				.setContentType(ContentType.JSON);
		reqSpec = reqSpecbuild.build();
		
		//configue all common validational statement 
		ResponseSpecBuilder resSpecbuild = new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON);
		resSpec = resSpecbuild.build();
		
	}
	
	
}
