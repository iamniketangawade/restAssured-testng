package restTutorial;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Logging {
	
	@Test
	void testLogs() {
		
		given()
		.relaxedHTTPSValidation()
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		.then()
		.log().headers();
		
	}

}
