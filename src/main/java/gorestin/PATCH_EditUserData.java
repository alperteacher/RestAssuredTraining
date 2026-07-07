package gorestin;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static gorestin.HelperFunctions.getFakeEmail;
import static io.restassured.RestAssured.*;


public class PATCH_EditUserData {


    @Test
    public void test1(){
        String json =
                """
                    {
                        "email": "%s"
                    }
                """.formatted(getFakeEmail());

        given().
                body(json).
                header("Authorization", API_CONFIG.header).
                contentType(ContentType.JSON).
        when().
                patch("/users/"  + API_CONFIG.user_id).
        then().
                log().body();
    }
}
