import Requestpayloads.payload;
import Requestpayloads.ReusableMethods;
import  io.restassured.RestAssured;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class AddPlace {

    //Using Request Specification Request SpecBuilder
    RequestSpecBuilder req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON)
            .addQueryParam("key", "qaclick123");

    RequestSpecification reqspec = req.build();

//  RequestSpecification respec  = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON)
//            .addQueryParam("key", "qaclick123").build();


    //Using  Response Specification Response SpecBuilder
   ResponseSpecification resspec  =new ResponseSpecBuilder().expectContentType(ContentType.JSON)
            .expectStatusCode(200).build();

    @Test
    public void addPlace(){
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        given().log().all().queryParam("key", "qaclick123")
                .header("content-Type", "application/json")
                .body("{\n" +
                        "    \"location\": {\n" +
                        "        \"lat\": -38.383494,\n" +
                        "        \"lng\": 33.427362\n" +
                        "    },\n" +
                        "    \"accuracy\": 50,\n" +
                        "    \"name\": \"AshaR\",\n" +
                        "    \"phone_number\": \"(+91) 983 893 3937\",\n" +
                        "    \"address\": \"29, side layout, cohen 09\",\n" +
                        "    \"types\": [\n" +
                        "        \"shoe park\",\n" +
                        "        \"shop\"\n" +
                        "    ],\n" +
                        "    \"website\": \"http://google.com\",\n" +
                        "    \"language\": \"English\"\n" +
                        "}").when().post("maps/api/place/add/json").then().statusCode(200).log().all();


    }

    @Test
    public void addPlaceToValidateResponse(){
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        given().log().all().queryParam("key", "qaclick123")
                .header("content-Type", "application/json")
                .body("{\n" +
                        "    \"location\": {\n" +
                        "        \"lat\": -38.383494,\n" +
                        "        \"lng\": 33.427362\n" +
                        "    },\n" +
                        "    \"accuracy\": 50,\n" +
                        "    \"name\": \"AshaR\",\n" +
                        "    \"phone_number\": \"(+91) 983 893 3937\",\n" +
                        "    \"address\": \"29, side layout, cohen 09\",\n" +
                        "    \"types\": [\n" +
                        "        \"shoe park\",\n" +
                        "        \"shop\"\n" +
                        "    ],\n" +
                        "    \"website\": \"http://google.com\",\n" +
                        "    \"language\": \"English\"\n" +
                        "}").when().post("maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200)
                .body("scope", equalTo("APP")).header("Server","Apache/2.4.52 (Ubuntu)");

    }

    @Test
    public void addPlaceUsingthroughMethod(){

        RequestSpecification res =   given().log().all().spec(reqspec)
                .body(payload.AddPlace());

       Response response = res.when().post("maps/api/place/add/json").then().spec(resspec).extract().response();

   String responseString = response.asString();
   System.out.println(responseString);


//     Response res =   given().log().all().spec(reqspec)
//               .body(payload.AddPlace())
//                .when().post("maps/api/place/add/json").then().log().all().assertThat().statusCode(200)
//                .body("scope", equalTo("APP")).header("Server","Apache/2.4.52 (Ubuntu)");

    }

    @Test
    public void addPlaceToValidateResponseAndExtractid(){

        //Add Place-->Update Place with New Address-->Get Place to validate if New address is present in response


        RestAssured.baseURI = "https://rahulshettyacademy.com";
       String response =  given().log().all().queryParam("key", "qaclick123")
                .header("content-Type", "application/json").body(payload.AddPlace())
                .when().post("maps/api/place/add/json").then().assertThat().statusCode(200)
                .body("scope", equalTo("APP")).header("Server","Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();

       System.out.println(response);

       JsonPath js = new JsonPath(response);  //for parsing JSON
        String place_id = js.getString("place_id");

        System.out.println("Place_id: "+place_id);


        //Update Place
String newAddress = "Bangalore_Ecity";
        given().log().all().queryParam("key","qaclick123").header("content-Type","application/json")
                .body("{\n" +
                        "\"place_id\":\""+place_id+"\",\n" +
                        "\"address\":\""+newAddress+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}").when().put("maps/api/place/update/json")
                .then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));


        //Retrieve Place - GetPlace for Get no need to send header because we are not sending body
//        given().log().all().queryParam("key","qaclick123").queryParam("place_id",place_id)
//                .when().get("maps/api/place/get/json").then().assertThat().log().all().statusCode(200).body("address", equalTo("70 winter walk, USA"));


      String getPlaceResponse =   given().log().all().queryParam("key","qaclick123").queryParam("place_id",place_id)
                .when().get("maps/api/place/get/json").then().assertThat().log().all().statusCode(200).extract().response().asString();

      JsonPath js_get = ReusableMethods.rawToJson(getPlaceResponse);
      String actual_address = js_get.getString("address");
      System.out.println(actual_address);
        Assert.assertEquals(actual_address,newAddress);

    }

}