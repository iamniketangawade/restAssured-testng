package restTutorial;


//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;


public class parsingXMLResponse {
	

	 void testXMLResponse() {
		 //Apporch1 
		
		given()
		.relaxedHTTPSValidation()
		
		.when()
		.get("http://localhost:3000/books")
		
		.then()
		.statusCode(200)
		.header("Content-Type","application/xml; charset=utf-8")
		.body("Books.book[0].author", equalTo("John Doe"))            //this is will returning all the names
		;
		
		 
	 }
	@Test
	 void testXMLResponse1() {
		 //Apporch2
		
		 Response rest=given()
		.relaxedHTTPSValidation()
		
		.when()
		.get("http://localhost:3000/books");
		 
		 Assert.assertEquals(rest.getStatusCode(), equalTo("200"));
		 Assert.assertEquals("Content-Type","application/xml; charset=utf-8");
		 rest.xmlPath().get("Books.book[0].author").toString();
		 
	 }

}
