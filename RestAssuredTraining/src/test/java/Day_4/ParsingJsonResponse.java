package Day_4;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class ParsingJsonResponse {
	
	//@Test(priority=1)
	void TestJsonData() {
		//Apporach 1
		given()
		.contentType("ContentType.JSON")
		.when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.header("Content-Type","application/json")
		.body("[6].email", equalTo("mangeshwarsaini2000@gmail.com"));

		//Approach 2
		Response res = (Response) given()
				.contentType(ContentType.JSON)
				.when()
				.get("http://localhost:3000/students");
				Assert.assertEquals(res.getStatusCode(),200);
		        Assert.assertEquals(res.header("Content-Type"),"application/json");
				Assert.assertEquals(res.jsonPath().get("[6].email").toString(),"mangeshwarsaini2000@gmail.com");
	}
	@Test(priority=2)
	void TestJsonDataValidation() {
		//Approach 2
		Response res = (Response) given()
				.contentType("ContentType.JSON")
				.when()
				.get("http://localhost:3000/Market");
		JSONObject jo = new JSONObject(res.toString()); //coverting json response to json object type
		for(int i=0;i<jo.getJSONArray("{").length();i++){
			String obj1 =  jo.getJSONArray("{").getJSONObject(i).get("email").toString();
			System.out.println(obj1);
		}
	}
}
