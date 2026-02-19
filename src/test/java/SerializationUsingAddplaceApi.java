import POJO.AddPlacepojocalss;
import POJO.location;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SerializationUsingAddplaceApi {

    @Test
    public void AddPlaceUsingPojoClass() {

        AddPlacepojocalss ad = new AddPlacepojocalss();
        ad.setAccuracy(50);
        ad.setAddress("29, side layout, cohen 09");
        ad.setLanguage("Telugu");
        ad.setPhone_number("(+91) 983 893 3937");
        ad.setWebsite("https://rahulshettyacademy.com");
        ad.setName("Fronline View");

        List<String> mylist = new ArrayList<String>();
        mylist.add("shoe park");
        mylist.add("shop");

        ad.setTypes(mylist);

        location l = new location();
        ad.setLocation(l);
        l.setLat(-38.383494);
        l.setLng(33.427362);
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        given().log().all().queryParam("key", "qaclick123")
                .header("content-Type", "application/json")
                .body(ad).when().post("maps/api/place/add/json").then().statusCode(200).log().all();





    }
}

