import POJO.LoginRequest;
import POJO.LoginResponse;
import POJO.OrderDetails;
import POJO.Orders;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class EcommerceAPITest {

    public static void main(String[] args) throws IOException {
//Created RequestSpecBuilder
        RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).build();
//Serializing the body
        //Login
        LoginRequest loginrequest = new LoginRequest();
        loginrequest.setUserEmail("restassuredautomation@gmail.com");
        loginrequest.setUserPassword("Restassured@1001");

        RequestSpecification reqlogin = given().log().all().spec(req).body(loginrequest);
        LoginResponse loginresponse = reqlogin.when().post("/api/ecom/auth/login")
                .then().log().all().extract().response().as(LoginResponse.class);

//retrieving token
       String authToken =  loginresponse.getToken();
        System.out.println(authToken);

//retrieving userId
        String user_id = loginresponse.getUserId();
        System.out.println(user_id);

        //Add Product
        RequestSpecification addproductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                                                .addHeader("authorization", authToken).build();

       RequestSpecification reqaddProduct =  given().log().all().spec(addproductBasereq).param("productName", "Laptop")
                .param("productAddedBy", user_id)
                .param("productCategory", "HP")
                .param("productSubCategory", "probook")
                .param("productPrice", "35000")
                .param("productDescription", "HP probook Laptop")
                .param("productFor", "women")
                .multiPart("productImage", new File("C:/Users/Asharaghu/Downloads/hp-probook.jpg"));

       String addProductres = reqaddProduct.when().post("/api/ecom/product/add-product")
                              .then().log().all().extract().response().asString();

       JsonPath js = new JsonPath(addProductres);
       String product_id = js.get("productId");

       //Create Order

        RequestSpecification createProductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", authToken).setContentType(ContentType.JSON).build();

        OrderDetails orderdetail = new OrderDetails();
        orderdetail.setCountry("India");
        orderdetail.setProductOrderedId(product_id);

        List<OrderDetails> orderdetailList = new ArrayList<OrderDetails>();
        orderdetailList.add(orderdetail);

        Orders orders = new Orders();
        orders.setOrders(orderdetailList);

      RequestSpecification createOrderreq =  given().log().all().spec(createProductBasereq).body(orders);
       String createorderResponse =  createOrderreq.when().post("/api/ecom/order/create-order").then().log().all().extract().response().asString();
       JsonPath js1 = new JsonPath(createorderResponse);
       String order_id = js1.getString("orders[0]");
        System.out.println(order_id);
       System.out.println(createorderResponse);


       //getOrderDetails
        RequestSpecification getOrderDetails = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", authToken).setContentType(ContentType.JSON)
                .addQueryParam("id",order_id).build();

        RequestSpecification getOrderDetailsreq =  given().log().all().spec(getOrderDetails);
        String getorderDeatilsResponse =  getOrderDetailsreq.when().get("/api/ecom/order/get-orders-details").then().log().all().extract().response().asString();
        JsonPath js2 = new JsonPath(getorderDeatilsResponse);
        String id = js2.getString("data._id");
        System.out.println(id);
        System.out.println(getorderDeatilsResponse);


        //DeleteProduct
        RequestSpecification deleteProductBasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", authToken).setContentType(ContentType.JSON).build();


       RequestSpecification deleteproductreq =  given().log().all().spec(deleteProductBasereq).pathParam("productId",product_id);
      String deleteproductResponse =  deleteproductreq.when().delete("/api/ecom/product/delete-product/{productId}")
              .then().log().all().extract().response().asString();

      JsonPath js3 = new JsonPath(deleteproductResponse);
        Assert.assertEquals("Product Deleted Successfully", js3.get("message"));



    }
}
