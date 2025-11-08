import  io.restassured.RestAssured;
import io.restassured.config.SSLConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;


import static io.restassured.RestAssured.*;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.json.simple.JSONObject;



public class API {
	
	static String JKS_PATH = "path/to/your/truststore.jks";
	static String JKS_PASS = "yourJksPassword";
	static String PKCS12_PATH = "path/to/your/keystore.p12";
	static String PKCS12_PASS = "yourPkcs12Password";


	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
	//post 	
        JSONObject js = new JSONObject();
		js.put("name", "vinoth");
		js.put("id", "1");
		js.put("email", "vinoth@1");
		js.put("status", "active");


		RestAssured.baseURI="www.bmw.qa.com";
		RestAssured.basePath="data/car";

		RequestSpecification reqsep = RestAssured.given();
		reqsep.headers("Authorization", "Bearer 123456").
	contentType(ContentType.JSON);
		reqsep.body(js.toJSONString());


		Response response = reqsep.post();

		JsonPath jsonPath = response.jsonPath();
		jsonPath.getString("name[0]");

		System.out.println(response.statusCode());

		Assert.assertEquals(response.statusCode(),201);
		
		RestAssured.useRelaxedHTTPSValidation();

		RestAssured.config = RestAssured.config().sslConfig(SSLConfig.sslConfig()
		  .trustStore(JKS_PATH, JKS_PASS).trustStoreType("JKS")
		        .keyStore(PKCS12_PATH, PKCS12_PASS).keystoreType("PKCS12"));
		RestAssured.useRelaxedHTTPSValidation();
		
//Get
		
        RequestSpecification httpRequest = RestAssured.given();
        httpRequest.header("Content-Type", "application/json");
        httpRequest.header("Authorization", "Bearer...");

        // Send the request
        Response responsee = httpRequest.get("/users/Y3vWa8QwjK0DW6NmvB4HsXIV9gHg1q");

        // Extract the response body
        String responseBody = responsee.getBody().asString();

        // Validate the response body contains a specific string
        Assert.assertTrue(responseBody.contains("firstName"));

        // Parse the response body as JSON
        JsonPath jsonPathEvaluator = responsee.jsonPath();
        String firstName = jsonPathEvaluator.get("firstName");

        // Assert specific values
        Assert.assertTrue(firstName.equalsIgnoreCase("Sergey"));
        
    //GETSTATUS CODE
        
        RequestSpecification requestSpec = RestAssured.given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .header("Content-Type", "application/json");

            // Send a GET request and capture the response
            Response response1 = requestSpec.get("/posts/1");

            // Get the status code from the response
            int statusCode = response1.getStatusCode();

            // Print the status code
            System.out.println("Status Code: " + statusCode);
            
    		Assert.assertEquals(response1.getStatusCode(),201);

        
        given().
       body(responseBody).
    when().
        get("/some/api/endpoint"). // Mock API call, you can use a real endpoint or omit this for standalone validation
    then().
        body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema.json"));
}

    

	}


