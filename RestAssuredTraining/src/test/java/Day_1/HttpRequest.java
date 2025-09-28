package Day_1;
/*given()
 * when()
 * then()
 */

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class HttpRequest {
	PostRequestbody obj = new PostRequestbody();
	UpdatedBody obj1 = new UpdatedBody();
	String id;
	@Test(priority=1)
	void getUsers() 
	{
		given()
	
		.when()
			.get("https://api.restful-api.dev/objects/"+id)
		.then()
			.statusCode(200)
			.log().all();
	}
	
	@Test(priority=1)
	void createUser() {
		
		
		id = given()
		.header("Content-Type","application/json")
		.body(obj.requestbody())
		
		.when()
		.post("https://api.restful-api.dev/objects")
		.jsonPath().getString("id");
		
//		.then()
//		.statusCode(200)
//		.log().all();
		
	}
	@Test(priority=2,dependsOnMethods = {"createUser"})
	void updateUser() {
		given()
		.header("Content-Type","application/json")
		.body(obj1.Updatedbody())
		.when()
		.put("https://api.restful-api.dev/objects/"+id)
		.then()
		.statusCode(200)
		.log().all();
		
	}
	@Test(priority=4,dependsOnMethods = {"createUser"})
	void DeleteUser() {
		when()
		.delete("https://api.restful-api.dev/objects/"+id)
		.then()
		.statusCode(200)
		.log().all();
	}
	
}
