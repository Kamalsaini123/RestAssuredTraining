package Day_2;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class WaytoCreatePostRequestBodyUsingHashMap {
	@Test(priority=1)
	void GetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}
	@Test(priority=2)
	void PostUsingHashMap() {
		HashMap<String,String> Data = new HashMap<>();
		Data.put("id","5");
		Data.put("name","Mukul");
		Data.put("age","28");
		Data.put("gender","Male");
		Data.put("email","mukulsaini1998@gmail.com");
		given()
		.header("Content-Type","application/json")
		.body(Data)
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201)
		.log().all();
	}
	@Test(priority=3)
	void DeleteMetod() {
		when()
		.delete("http://localhost:3000/students/"+4)
		.then()
		.statusCode(200)
		.log().all();
	}
	@Test(priority=4)
	void postGetResponseBody() {
		when()
		.get("http://localhost:3000/students")
		.then()
		.statusCode(200)
		.log().all();
		}

}
