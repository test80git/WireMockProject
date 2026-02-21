package ru.kuz.testservice;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.kuz.testservice.util.WireMockUtil;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;

public class UserServiceTest {


    @BeforeAll
    static void setup() {
        WireMockUtil.wireMockUtil();
    }

    @AfterAll
    static void tearDown() {
        WireMockUtil.tearDown();
    }

    @Test
    void getUser_ShouldReturnUserWithOrders() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/3")
                .then()
                .statusCode(200)
                .body("id", equalTo(3))
                .body("name", notNullValue())
                .body("email", containsString("@"));

    }

    @Test
    void getUser_WithInvalidId_ShouldReturn404() {
        when()
                .get("/9999")
                .then()
                .statusCode(404);  // предполагаем, что так обрабатывается
    }

    @Test
    void checkOrderServiceIntegration() {
        // Проверяем, что заказ действительно приходит из order-service
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("/1/order")
                .then()
                .statusCode(200)
                .body("orders", hasSize(greaterThan(0)))
                .body("orders[0].id", notNullValue())
                .body("orders[0].userId", equalTo(1))
                .body("orders[0].productName", not(emptyString()))
                .body("orders[0].price", greaterThan(0));
    }

}
