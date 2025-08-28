package restTutorial;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;




public class fileUpload {
	
	void singleFileUpload() {
		
		//Single file upload
		File file=new File("C:\\Users\\Niketan.Gawade\\Documents\\API\\PostmanTesting\\Test1.txt");
		
		given()
		.multiPart("file" ,file)
		.contentType("multipart/form-data")
		
		.when()
		.post("http://localhost:8080/uploadFile")
		
		.then()
		.statusCode(200)
		.body("fileName",equalTo("Test1.txt"))
		.log().all();
		;
	}

	@Test
	void multipleFileUpload() {
		
		//Single file upload
		File file1=new File("C:\\Users\\Niketan.Gawade\\Documents\\API\\PostmanTesting\\Test1.txt");
		File file2=new File("C:\\Users\\Niketan.Gawade\\Documents\\API\\PostmanTesting\\Test2.txt");

		
		given()
		.multiPart("files" ,file1)
		.multiPart("files" ,file2)
		.contentType("multipart/form-data")
		
		.when()
		.post("http://localhost:8080/uploadMultipleFiles")
		
		.then()
		.statusCode(200)
		.body("[0].fileName",equalTo("Test1.txt"))
		.body("[1].fileName",equalTo("Test2.txt"))
		.log().all();
		;
	}

}
