import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiAutomationTest {

    // Artık açık kaynaklı ve key istemeyen JSONPlaceholder API'sini kullanıyoruz
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    @Test
    public void testGetEndpoint() {
        RestAssured.baseURI = BASE_URL;

        given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200) // 200 OK doğrulama
                .time(lessThan(5000L)) // Yanıt süresi kontrolü (esnek tutuldu)
                .body("id", equalTo(2)) // Gövde verisinde id'nin 2 olduğunu doğrulama
                .body("email", equalTo("Shanna@melissa.tv")); // Örnek veriyi doğrulama
    }

    @Test
    public void testPostEndpoint() {
        RestAssured.baseURI = BASE_URL;

        String requestBody = "{ \"name\": \"i2i Academy\", \"job\": \"QA Engineer\" }";

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .statusCode(201) // 201 Created doğrulama
                .body("id", notNullValue()); // Sunucunun yeni bir ID oluşturduğunu doğrulama
    }
}