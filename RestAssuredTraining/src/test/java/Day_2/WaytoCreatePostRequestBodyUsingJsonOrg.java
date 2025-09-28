package Day_2;

import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class WaytoCreatePostRequestBodyUsingJsonOrg {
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
		JSONObject Data = new JSONObject();
		Data.put("id","6");
		Data.put("name","Mimlesh");
		Data.put("age","51");
		Data.put("gender","Female");
		Data.put("email","mimleshsaini1998@gmail.com");
		given()
		.header("Content-Type","application/json")
		.body(Data.toString())
		.when()
		.post("http://localhost:3000/students")
		.then()
		.statusCode(201)
		.log().all();
	}
	@Test(priority=1)
	void DeleteMetod() {
		when()
		.delete("http://localhost:3000/students/"+"77ba")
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
