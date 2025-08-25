package restTutorial;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class pathAndQueryParameter {
	
	@Test
	void testQueryAndPathParameter() {
		//https://reqres.in/api/users?page=2
		
		given()
		.relaxedHTTPSValidation()
		.pathParam("mypath", "users")  //Path parameters  | Path parameter is just like variable.
		.queryParam("page", 2)      //Query Parameter"   
		
		
		.when()
		.get("https://reqres.in/api/{mypath}")   //Query parameter go along with request
		
		.then()
		.statusCode(200)
		.log().all();
		
				
		
	}

}
