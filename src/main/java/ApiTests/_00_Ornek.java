package ApiTests;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class _00_Ornek {

    @Test
    public void test1(){
        RestAssured.baseURI = "https://gorest.in/public/v2";

        String json =
                """
                """;

        given().
                body(json).
                header("Authorization", "Bearer demo-token")
                .contentType(ContentType.JSON).
        when().
                post("/").
        then().
                log().body();
    }

}
