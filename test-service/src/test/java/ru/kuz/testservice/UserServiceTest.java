package ru.kuz.testservice;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UserServiceTest {

    @BeforeAll
    static void setup() {
        // Базовый URL тестируемого сервиса
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/v1/persons";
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
