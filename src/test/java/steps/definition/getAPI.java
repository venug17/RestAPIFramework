package steps.definition;

import java.util.List;
import java.util.Map;

import org.interfaces.APIConstants;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class getAPI {
	APIConstants apiConst;
	Response respMsg;
	
	@Given("Do a Get call with url")
	public void do_a_get_call_with(DataTable datatable) {
	    // Write code here that turns the phrase above into concrete actions
		List<Map<String, String>> dMap = datatable.asMaps(String.class, String.class);
		for(Map<String, String> callMap: dMap)
		{
			respMsg = get(apiConst.URL+callMap.get("call"));
			   Assert.assertEquals(respMsg.then().extract().statusCode(), Integer.parseInt(callMap.get("status")));
			   System.out.println(respMsg.getStatusCode()+" is equal to "+callMap.get("status"));
			}
		}
	   
	@Given("Do A Get call with url and param")
	public void do_a_get_call_with_data(DataTable datatable) {
	    // Write code here that turns the phrase above into concrete actions
		List<Map<String, String>> dMap = datatable.asMaps(String.class, String.class);
		for(Map<String, String> callMap: dMap)
		{
			respMsg = given().baseUri(apiConst.URL).
						header("x-api-key","reqres-free-v1").
						pathParam("id", callMap.get("param")).
						when().get(callMap.get("call")+"/{id}");
			   Assert.assertEquals(respMsg.then().extract().statusCode(), 200);
			   System.out.println(respMsg.getStatusCode()+" is equal to 200");
			}
		}
//	@Then("verify the status code status")
//	public void verify_the_status(String status) {
//	    // Write code here that turns the phrase above into concrete actions
//		System.out.println(status);
//		int statuscode = respMsg.then().extract().statusCode();
//	    Assert.assertEquals(statuscode, Integer.parseInt(status));
//	}


}
