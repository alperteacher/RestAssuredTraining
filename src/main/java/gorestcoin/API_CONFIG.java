package gorestcoin;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class API_CONFIG {

    public static int user_id;
    public static String header = "Bearer demo-token";


    @BeforeSuite
    public void setURL(){
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
    }

}
