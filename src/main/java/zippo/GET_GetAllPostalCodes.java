package zippo;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GET_GetAllPostalCodes {

    @Test
        public void test1(){
            RestAssured.baseURI = "https://api.zippopotam.us";

            given().
            when().
                    get("/tr/35430").
            then().
                    log().body();
        }

}


