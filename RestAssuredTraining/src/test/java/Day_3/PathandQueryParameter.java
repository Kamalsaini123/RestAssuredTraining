package Day_3;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class PathandQueryParameter {
	
	//https://reqres.in/api/users?page=2&id=7

	@Test
	void PathandQueryParameter() {
		
		given()
		.pathParam("mypath", "students")
		.queryParam("id",7)
		.when()
			.get("http://localhost:3000/{mypath}")
		.then()
		.statusCode(200)
		.log().all();
	}
	
}
