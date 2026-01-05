package com.shopperstack.generic.utility;

import java.util.List;

import com.jayway.jsonpath.JsonPath; 

import io.restassured.response.Response;


public class JSONUtility {

	FileUtility flib = new FileUtility();
	
	public <T> T getDataOnJsonPath(Response resp, String jsonPath) {
        return JsonPath.read(resp.asString(), jsonPath);
    }

	public boolean verifyDataInResponse(Response resp, String path, String expectedData) {
	    boolean flag = false;

	    Object actualData = JsonPath.read(resp.asString(), path);

	    if (actualData instanceof List) {

	        List<?> list = (List<?>) actualData;

	        for (Object data : list) {
	            if (expectedData.equals(String.valueOf(data))) {
	                System.out.println(expectedData + " is available");
	                flag = true;
	                break;
	            }
	        }

	    } else {
	        if (expectedData.equals(String.valueOf(actualData))) {
	            System.out.println(expectedData + " is available");
	            flag = true;
	        } else {
	            System.out.println(expectedData + " is not available");
	        }
	    }

	    return flag;
	}

	
	

}
