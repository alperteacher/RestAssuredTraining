package ApiTests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class PATCH_EditUserData {


    @Test
    public void test1(){
        RestAssured.baseURI = "https://gorest.in/public/v2";

        String json =
                """
                    {
                        "email": "testertwo@gmail.com"
                    }
                """;

        given().
                body(json).
                header("Authorization", "Bearer demo-token")
                .contentType(ContentType.JSON).
        when().
                patch("/users/1026").
        then().
                log().body();
    }
}
