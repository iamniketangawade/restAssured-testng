package restTutorial;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;


public class cookiesAndHeaders {

	
	void testCookies() {
		
		
		 Response res=given()   //Create a variable 
		.relaxedHTTPSValidation()
		
		.when()
		.get("https://www.google.com/")
		;
		 
		 String cookie_value =res.getCookie("AEC");    //Pass cookie name 
		 System.out.println("Cookie value :: " +cookie_value);   //get cookie value
		 
		 
		 //Multiple cookies info
		 //get all cookies
		 Map<String, String> data =res.getCookies();
		 
			System.out.println(data.keySet());
			
			for(String cok : data.keySet()) {
				
			String cok_value =res.getCookie(cok);    //Pass cookie name 
			System.out.println("Cookie Key-value :: "+cok +" -- " +cookie_value);   //get cookie value
			}

	}
	
	void testHeader() {
	
		 given()   //Create a variable 
		.relaxedHTTPSValidation()
					
		.when()
		.get("https://www.google.com/")
		
		.then()
		.header("Content-Type", "text/html; charset=ISO-8859-1")
		.header("Server","gws");

	}
	
	@Test
	void testHeaderSingleInfo() {
		
		
		Response rest=given()   //Create a variable 
		.relaxedHTTPSValidation()
					
		.when()
		.get("https://www.google.com/");
		
		//Single header
		//String headvalue =rest.getHeader("Content-Type");
		//System.out.println(" header value :: " +headvalue);
		
		//Header = header :name :value
		//Headers =header :name:value |name:value
		
		//get multiple headers
		Headers myheaders =rest.getHeaders();
		
		for(Header head:myheaders) {
			System.out.println(head.getName() + " " +head.getValue());
		}
		
		//OR .logs().all()
		

	}
	
	
	}
	

