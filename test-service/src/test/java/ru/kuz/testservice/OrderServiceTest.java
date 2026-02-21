package ru.kuz.testservice;


import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class OrderServiceTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "http://localhost:8081";
        RestAssured.basePath = "/api/v1/orders";
    }

    @Test
    void getOrder_ShouldReturnOrder() {
        when()
                .get("/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", notNullValue())
                .body("productName", notNullValue())
                .body("quantity", greaterThan(0))
                .body("status", anyOf(is("CREATED"), is("DELIVERED")));
    }

    @Test
    void getOrder_ShouldReturnNotFound() {
        when()
                .get("/1111")
                .then()
                .statusCode(404);
    }

    @Test
    void getOrdersByUser_ShouldReturnList() {
        when()
                .get("/user/3")
                .then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)))
                .body("[0].userId", equalTo(3));
    }

    @Test
    void getOrdersByUser_ShouldReturnNotFound() {
        when()
                .get("/user/3333")
                .then()
                .statusCode(404);
    }

}
