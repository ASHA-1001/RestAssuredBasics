
import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;


public class BugTestTopassAttachmennt {

    @Test
    public void sendFile() {
        RestAssured.baseURI = "https://aachantaasha.atlassian.net/";
       String create_response = given().log().all().
                header("Content-Type", "application/json").header("Authorization", "Basic YWFjaGFudGFhc2hhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAyVHEtS3loR2pwV2czNmRWQ0NXZmllZGUzNEstclBMTWNXbjRHZVE4U2xfVU44MXNzTXVUbnhkTmtEYmNaYVpOVlZnQk9uRXZMU0ppMnFrWGlmaXI4M3JJVUxHWWhOem9FM0VvNTVzYWpFZEloU0d4bUlkRXVlVnlXOWdiZFIxYllMaFZIRVZvbXRaekFzeXJLZjM2dTNIZ1ZHNzlqX0M2ZzZNY1MtWWlsSGM9MjVDNDFFREY=")
                .body("{\n" +
                        "    \"fields\": {\n" +
                        "        \"project\": {\n" +
                        "            \"key\": \"SCRUM\"\n" +
                        "        },\n" +
                        "        \"summary\": \"Links are not working\",\n" +
                        "        \"issuetype\": {\n" +
                        "            \"name\": \"Bug\"\n" +
                        "        }\n" +
                        "    }\n" +
                        "}").when().post("rest/api/3/issue").then().log().all().assertThat().statusCode(201).extract().response().asString();
        JsonPath js = new JsonPath(create_response);
       String issue_id =  js.getString("id");
       System.out.println(issue_id);

//Add attachement
       String add_attachement = given().log().all()
               .header("X-Atlassian-Token", "no-check")
               .header("Content-Type", "multipart/form-data")
               .header("Authorization", "Basic YWFjaGFudGFhc2hhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAyVHEtS3loR2pwV2czNmRWQ0NXZmllZGUzNEstclBMTWNXbjRHZVE4U2xfVU44MXNzTXVUbnhkTmtEYmNaYVpOVlZnQk9uRXZMU0ppMnFrWGlmaXI4M3JJVUxHWWhOem9FM0VvNTVzYWpFZEloU0d4bUlkRXVlVnlXOWdiZFIxYllMaFZIRVZvbXRaekFzeXJLZjM2dTNIZ1ZHNzlqX0M2ZzZNY1MtWWlsSGM9MjVDNDFFREY=")
               .pathParam("key",issue_id)
               .multiPart("file", new File("C:/Users/Asharaghu/Downloads/jira.png")).log().all().post("rest/api/3/issue/{key}/attachments")
               .then().log().all().assertThat().statusCode(200).extract().asString();
    }
}
