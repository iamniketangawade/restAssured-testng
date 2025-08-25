package restTutorial;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;


public class httpRequest {
	
	int id;
	
	@Test(priority = 1)
	void getuser() {  //Test method  ::GET :: Getting list of user in page 2

		given()		
		.relaxedHTTPSValidation()
		.header("x-api-key","reqres-free-v1")
		.when()
			.get("https://reqres.in/api/users?page=2")
		
		.then()
			.statusCode(200)
			.body("page",equalTo(2))       //import static org.hamcrest.Matchers.*;
			.log().all();               //show response in console window

	}
	
	@Test(priority = 2)
	void postUser() {  //Test method  ::POST : Creating new user 
		
		HashMap<String, String> hash = new HashMap<>();
		hash.put("name", "Annu");
		hash.put("job", "QA");
		
		given()		
		.relaxedHTTPSValidation()
		.header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(hash)
		
		.when()
			.post("https://reqres.in/api/users")

		.then()
			.statusCode(201)
			.log().all();               //show response in console window

	}
	
	@Test(priority = 3)
	void postUserCaptureId() {  //Test method  ::POST : 
		
		HashMap<String, String> hash = new HashMap<>();
		hash.put("name", "Annu");
		hash.put("job", "QA");
		
		id=given()		
		.relaxedHTTPSValidation()
		.header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(hash)
		
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
	}

	@Test(priority = 4,dependsOnMethods = {"postUserCaptureId"})
	void updateUser() {  //Test method  ::POST : 
		
		HashMap<String, String> hash = new HashMap<>();
		hash.put("name", "Ketan");
		hash.put("job", "Dev");
		
		given()		
		.relaxedHTTPSValidation()
		.header("x-api-key","reqres-free-v1")
		.contentType("application/json")
		.body(hash)
		
		.when()
			.post("https://reqres.in/api/users" + id)
			
		.then()
		.statusCode(201)
		.log().all();
		
	}
	
	@Test(priority = 5)
	void deleteUser() {
		
		
		given()
		.relaxedHTTPSValidation()
		.header("x-api-key","reqres-free-v1")
		
		
		.when()
		.delete("https://reqres.in/api/users" + id)
		
		.then()
		.statusCode(204);
	}
	
	
	
	
}
