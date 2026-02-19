import Requestpayloads.ReusableMethods;
import Requestpayloads.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class LibraryApi {

    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle){

        RestAssured.baseURI = "http://216.10.245.166";

        String response = given().log().all().header("content-Type", "application/json")
                         .body(payload.addBook(isbn,aisle)).when().post("Library/Addbook.php").then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = ReusableMethods.rawToJson(response);
      String id =   js.get("ID");
      System.out.println(id);

    }

    @DataProvider(name = "BooksData")
    public Object[][] getData(){

        return new Object[][] {{"adcbg","1001"},{"wety","24567"}};

    }

    @Test(dataProvider = "BooksData")
    public void deleteBook(String isbn, String aisle){
        RestAssured.baseURI = "http://216.10.245.166";

        String response = given().log().all().header("content-Type", "application/json")
                .body(payload.addBook(isbn,aisle)).when().post("Library/Addbook.php").then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = ReusableMethods.rawToJson(response);
        String id =   js.get("ID");
        System.out.println(id);

        String deletePayload = "{\n" +
                "    \"ID\": \""+id+"\"\n" +
                "}";

        String response1 =   given().log().all().header("content-Type", "application/json").body(deletePayload).when().post("Library/DeleteBook.php").then().log().all().
                assertThat().statusCode(200).extract().response().asString();

        JsonPath js1 = ReusableMethods.rawToJson(response1);
        String msg =   js1.getString("msg");
        System.out.println(msg);
    }
    @Test
    public void AddBookUsingExternalStaticFileforBody() throws IOException {
       // C:\Users\Asharaghu\IdeaProjects\addBook.json
            //content of the fileto String-> content of file can convert into Byte-> Byte data to String
        RestAssured.baseURI = "http://216.10.245.166";

        String response = given().log().all().header("content-Type", "application/json")
                .body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Asharaghu\\IdeaProjects\\addBook.json")))).when().post("Library/Addbook.php").then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = ReusableMethods.rawToJson(response);
        String id =   js.get("ID");
        System.out.println(id);

    }

}
