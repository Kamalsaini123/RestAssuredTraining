package Day_2;

import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class WaytoCreatePostRequestBodyUsingPOJO {
	POJOClass Data = new POJOClass();
	@Test(priority=2)
	void GetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}
	@Test(priority=3)
	void PostUsingJsonOrg() {
		Data.setName("Mangeram Saini");
		Data.setId(7);
		Data.setAge(55);
		Data.setGender("Male");
		Data.setEmail("mangeramsaini1998@gmail.com");
		given()
		.header("Content-Type","application/json")
		.body(Data)
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201)
		.log().all();
	}
	@Test(priority=1)
	void DeleteMetod() {
		when()
		.delete("http://localhost:3000/students/"+3)
		.then()
		.statusCode(200)
		.log().all();
	}
	@Test(priority=5)
	void postGetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}
}
