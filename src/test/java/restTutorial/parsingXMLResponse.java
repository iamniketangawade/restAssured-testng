package restTutorial;


//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.util.Iterator;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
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

	 void testXMLResponse1() {
		 //Apporch2
		
		 Response rest=given()
		.relaxedHTTPSValidation()
		
		.when()
		.get("http://localhost:3000/books");
		 
		 Assert.assertEquals(rest.getStatusCode(), equalTo("200"));
		 Assert.assertEquals("Content-Type","application/xml; charset=utf-8");
		 rest.xmlPath().get("Books.book[0].author").toString();   //Convert obj. to string 
	 }
	 
	@Test
	void testXMLResponse2() {
		 //Apporch2
		
		 Response rest=given()
		.relaxedHTTPSValidation()
		
		.when()
		.get("http://localhost:3000/books");
		 
		XmlPath xo= new XmlPath(rest.asString());
		
		List<String> lt= xo.getList("books.book");
		 
		Assert.assertEquals(lt.size(),3);
		
		List<String> title= xo.getList("books.book.title");
		
		boolean flag =false;
		
		for(String a: title) {  
			
			if(a.equals("Learning Java")) {
				flag=true;
				break;
			}
		}
		Assert.assertEquals(flag,true);

		 
		 
		 
	 }


}
