package restTutorial;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.net.ResponseCache;

public class parsingResponceBody {
	
	

	void jsonResponce() {
		
		given()
		.contentType("application/json")

		.when()
		.get("http://localhost:3000/bookstore")
		
		.then()
		.statusCode(200)
		.header("Content-Type","application/json")
		.body("books[0].genres[0]",equalTo("Programming"))
		.log().headers()
		;

	}
	
	
	void jsonResponceApporch2() {

		
		Response rest=given()
		.contentType("application/json")

		.when()
		.get("http://localhost:3000/bookstore");

		//Using TestNg assert
		
		Assert.assertEquals(rest.getStatusCode(),200);
		Assert.assertEquals(rest.contentType(),"application/json");
		
		Assert.assertEquals(rest.jsonPath().get("books[0].genres[0]"),"Programming" );

		String data =rest.jsonPath().get("books[0].genres[0]").toString();
		Assert.assertEquals(data, "Programming");
		
	}
	
	void jsonResponceApporch3() {
		//searching 
		
		Response rest=given()
		.contentType(ContentType.JSON)

		.when()
		.get("http://localhost:3000/bookstore");
		
		//JSON Object
		JSONObject jo =new JSONObject(rest.asString());           //rest.asString : converting response object to string
		
		for(int i=0;i<jo.getJSONArray("books").length();i++) {   //jo.getJSONArray("book").length() ::for number array length in book
			
			String title =jo.getJSONArray("books").getJSONObject(i).get("title").toString();
			String price =jo.getJSONArray("books").getJSONObject(i).get("price").toString();
			System.out.println(title);
			System.out.println(price);
		}
		

	}
	

	void jsonResponceApporch4() {
		//searching 
		
		Response rest=given()
		.contentType(ContentType.JSON)

		.when()
		.get("http://localhost:3000/bookstore");
		
		//JSON Object
		JSONObject jo =new JSONObject(rest.asString());           //rest.asString : converting response object to string
		boolean status=false;
		
		for(int i=0;i<jo.getJSONArray("books").length();i++) {   //jo.getJSONArray("book").length() ::for number array length in book
			
			String title =jo.getJSONArray("books").getJSONObject(i).get("title").toString();
			
			if(title.equals("Selenium for QA Engineers")) {
				status=true;
				System.out.println(title +" :: is found in JSON");
				break;
				
			}
			else {
				System.out.println(title +" :: is  Not found in JSON");
			}
			

		}
		

	}
	@Test
	void jsonResponceApporch5() {
		//total price
		
		Response rest=given()
		.contentType(ContentType.JSON)

		.when()
		.get("http://localhost:3000/bookstore");
		
		//JSON Object
		JSONObject jo =new JSONObject(rest.asString());           //rest.asString : converting response object to string
		double totalprice=0;
		
		for(int i=0;i<jo.getJSONArray("books").length();i++) {   //jo.getJSONArray("book").length() ::for number array length in book
			
			String price =jo.getJSONArray("books").getJSONObject(i).get("price").toString();
			 
			totalprice=totalprice +Double.parseDouble(price);
			
			
		}
		System.out.println("total books prices :: " +totalprice);
		Assert.assertEquals(totalprice, "1900");

	}
	
	

}
