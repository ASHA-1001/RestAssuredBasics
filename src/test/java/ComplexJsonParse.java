import Requestpayloads.payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ComplexJsonParse {
    @Test
    public static void complexJson() {

        JsonPath js = new JsonPath(payload.coursePrice());

        // Print No of courses returned by API
        int count = js.getInt("courses.size()");
        System.out.println("count of courses: " + count);

        // Print Purchase Amount
        int amount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase Amount: " + amount);

        //Print Title of the first course
        String getfirstcourseTitle = js.get("courses[0].title");
        System.out.println("FirstCourseTitle: " + getfirstcourseTitle);

        String getSecondcourseTitle = js.get("courses[1].title");
        System.out.println("FirstCourseTitle: " + getSecondcourseTitle);

        //Print All course titles and their respective Prices
        for (int i = 0; i < count; i++) {
            String courseTitle = js.get("courses[" + i + "].title");    //i is a variable to write a variable in between String gie like this "+i+"
            int coursePrice = js.getInt("courses[" + i + "].price"); //or
            //  System.out.println(js.get("courses["+i+"].price").toString());   //if we give like this whatever arguments you are passing & convert to String whatever you give it will convert to String

            System.out.println("courseTitles: " + courseTitle);
            System.out.println("coursePrices: " + coursePrice);
        }

        //Print no of copies sold by RPA Course
        System.out.println("Sold By RPA: " + js.get("courses[2].copies").toString());  //today it is index 2 if later it change means u need to write in dynamic

        for (int i = 0; i < count; i++) {
            String courseTitle = js.get("courses[" + i + "].title");
            if (courseTitle.equalsIgnoreCase("RPA")) {
                //copies sold
                int copies_count = js.getInt("courses[" + i + "].copies");
                System.out.println("Copies sold by RPA: " + copies_count);
                break;      //once we found the element the loop should stops so to stop we need to use break
            }
        }

    }
    //Verify if Sum of all Course prices matches with Purchase Amount
        @Test
        public static void sumOfAllCoursePrices(){
        int sum = 0;
            JsonPath js = new JsonPath(payload.coursePrice());
            int count = js.getInt("courses.size()");

            for(int i =0;i<count;i++){
              int price =  js.getInt("courses["+i+"].price");
              int copies = js.getInt("courses["+i+"].copies");
              int amount = price * copies;
              System.out.println("Amount: " +amount);
              sum = sum+amount;
            }
          System.out.println("Total Sum:"+sum);
          int purchased_amount =  js.getInt("dashboard.purchaseAmount");
          Assert.assertEquals(sum, purchased_amount);





        }

    }


