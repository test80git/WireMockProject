package ru.kuz.testservice.util;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import io.restassured.RestAssured;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;

public class WireMockUtil {

    private static WireMockServer wireMockServer;
    private static boolean useWireMock = true; // Флаг для включения/выключения


    public static void wireMockUtil() {
        // Читаем флаг из системных свойств
        useWireMock = Boolean.parseBoolean(System.getProperty("use.wiremock", "true"));
        // Базовый URL тестируемого сервиса
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/v1/persons";
        // Если используем WireMock
        if (useWireMock) {
            startWireMock();
        } else {
            System.out.println("WireMock отключён, тесты идут на реальный order-service");
        }
    }

    public static void tearDown(){
        if (wireMockServer != null && wireMockServer.isRunning()) {
            wireMockServer.stop();
            System.out.println("🛑 WireMock остановлен");
        }
    }

    private static void startWireMock() {
        // Запускаем WireMock на порту 8081 (как настоящий order-service)
        wireMockServer = new WireMockServer(8081);
        wireMockServer.start();
        WireMock.configureFor("localhost", 8081);
        // проверка, что сервер запущен
        System.out.println("WireMock running: " + wireMockServer.isRunning());

        // Настраиваем мок для получения заказов пользователя
        stubFor(WireMock.get(WireMock.urlPathMatching("/api/v1/orders/user/\\d+"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                    [
                                        {
                                            "id": 1,
                                            "userId": 1,
                                            "productName": "Тестовый продукт",
                                            "quantity": 2,
                                            "price": 1500,
                                            "status": "CREATED"
                                        }
                                    ]
                                """)));

        // Настраиваем мок для получения конкретного заказа
        stubFor(WireMock.get(WireMock.urlPathMatching("/api/v1/orders/1"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                    {
                                        "id": 1,
                                        "userId": 1,
                                        "productName": "Продукт из WireMock",
                                        "quantity": 1,
                                        "price": 500,
                                        "status": "DELIVERED"
                                    }
                                """)));
    }


}
