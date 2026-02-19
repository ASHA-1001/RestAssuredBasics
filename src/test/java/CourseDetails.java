import POJO.Api;
import POJO.GetCourseResponsePojoclass;
import POJO.WebAutomation;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class CourseDetails {
    String [] coursetitles = {"Selenium Webdriver Java", "Cypress", "Protractor"};

    @Test
    public void getOAuthtoken() {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String response = given()
                .formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type", "client_credentials")
                .formParams("scope", "trust")
                .when().post("oauthapi/oauth2/resourceOwner/token")
                .then().log().all().assertThat().statusCode(200).extract().asString();

        JsonPath js = new JsonPath(response);
        String access_token = js.getString("access_token");
        System.out.println(access_token);

        //   String getCourseDetails = given().queryParam("access_token", access_token)
//           .when().get("/oauthapi/getCourseDetails").then().log().all().assertThat().statusCode(401).extract().asString();


        GetCourseResponsePojoclass getCourseDetails = given().queryParams("access_token", access_token)  //for getCourseDetails we need to create object return will type will be Object means GetCourseResponsePojoclass class name
                .when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourseResponsePojoclass.class);    //here in the u are pulling the method getmethod using java class


        System.out.println(getCourseDetails.getLinkedIn());
        System.out.println(getCourseDetails.getInstructor());
//        System.out.println(getCourseDetails.getCourses().getApi().get(1).getCourseTitle());
//        System.out.println(getCourseDetails.getCourses().getApi().get(1).getPrice());

        //get the course names of WebAutomation
        ArrayList<String> al = new ArrayList<String>();
        List<WebAutomation> web_automation = getCourseDetails.getCourses().getWebAutomation();
        for (int j = 0; j < web_automation.size(); j++){
            al.add(web_automation.get(j).getCourseTitle());
        }

       // converting Array to ArrayList
      List<String> expected_list = Arrays.asList(coursetitles);
        Assert.assertTrue(al.equals(expected_list));

        for (int j = 0; j < web_automation.size(); j++) {
            String courseTitle = web_automation.get(j).getCourseTitle();
            if (courseTitle.contains("Selenium Webdriver Java") || courseTitle.contains("Cypress") || courseTitle.contains("Protractor")) {
                System.out.println(web_automation.get(j).getCourseTitle());
                System.out.println(web_automation.get(j).getPrice());
            }
        }

            List<Api> api_courses = getCourseDetails.getCourses().getApi();
            for (int i = 0; i < api_courses.size(); i++) {
                if (api_courses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
                    System.out.println(api_courses.get(i).getPrice());
                }


            }


    }


}
