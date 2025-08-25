  package restTutorial;

//Static Imports
//RestAssured need to add manual below three packages for methods.
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONTokener;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.google.gson.JsonObject;

import groovy.json.JsonToken;

//Different ways to create POST requests
  //1) Post request using hashmap 

  
  
public class creatingPostRequestPayload {
	

	  //1) Post request using hashmap
	/*
	@Test
	void testPostCreateUser() {
		
		HashMap<Object, Object> user = new HashMap<>();
		
		user.put("name","Annu");
		user.put("location","france");
		user.put("phonenumber","989897898");
		
		String[] courseArray= {"C","C++"}; //Create array first add data in and then passed.
		user.put("course",courseArray);
		
		
		given()
		.contentType("application/json")
		.body(user)
		
		.when()
		.post("http://localhost:3000/students")
		
		.then()
		.statusCode(201)
		.body("name", equalTo("Annu"))
		.body("location", equalTo("france"))
		.body("course[0]", equalTo("C"))
		.header("Content-Type","application/json")
		.log().all();
	}

	
	
	//2) Post request using org.json
	//JsonObject user =new JsonObject<>();
	//.body(user.toString())
	
	
	//3) Post request using POJO class
	@Test
	void testpojoUsePOST() {
		
		pojoClass data =new pojoClass();
		data.setName("nike");
		data.setLocation("Pune");
		data.setPhone("978979898");
		
		String courseArray[]= {"Jaava","C--"};
		data.setCourese(courseArray);
		
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("http://localhost:3000/students")
		
		.then()
		.body("name", equalTo("nike"))
		.body("location", equalTo("Pune"))

		.header("Content-Type","application/json")
		.log().all();
		
	
	
	}
		*/
	//4) Post request using External file.
	@Test
	void testExternalFile() throws FileNotFoundException {
		
		File fl =new File("C:\\Users\\Niketan.Gawade\\Documents\\API\\PostmanTesting\\file.json");
		FileReader fr=new FileReader(fl);
		
		JSONTokener jt =new JSONTokener(fr);
		JSONPObject data =new JSONPObject(null, jt);
		
		given()
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		.post("http://localhost:3000/students")
		
		.then()
		.statusCode(201)
		.log().all();
		
	}


}
