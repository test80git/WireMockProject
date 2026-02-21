package ru.kuz.wiremockservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/admin/wiremock")
public class WiremockServiceApplication {

    private WireMockServer wireMockServer;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) {
        SpringApplication.run(WiremockServiceApplication.class, args);
    }

    @PostConstruct
    public void startWireMock() {
        wireMockServer = new WireMockServer(
                WireMockConfiguration.options()
                        .port(8081)  // порт, на котором ждёт order-service
                        .usingFilesUnderClasspath("wiremock")
        );
        wireMockServer.start();
        WireMock.configureFor("localhost", 8081);
        System.out.println("✅ WireMock запущен на порту 8081.");
    }

    @PreDestroy
    public void stopWireMock() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }

    // API для управления моками
    @PostMapping("/stub")
    public String addStub(@RequestBody Object stubData) {
        try {
            // Преобразуем в JSON строку
            String stubJson = objectMapper.writeValueAsString(stubData);

            // Создаём мок для любого запроса на /api/v1/orders/user/{id}
            wireMockServer.stubFor(
                    WireMock.get(WireMock.urlPathMatching("/api/v1/orders/user/\\d+"))
                            .willReturn(WireMock.aResponse()
                                    .withStatus(200)
                                    .withHeader("Content-Type", "application/json")
                                    .withBody(stubJson))
            );

            return "Заглушка успешно добавлена";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    @DeleteMapping("/reset")
    public String reset() {
        wireMockServer.resetAll();
        return "Все заглушки сброшены";
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of(
                "running", wireMockServer.isRunning(),
                "port", wireMockServer.port(),
                "stubMappings", wireMockServer.getStubMappings().size()
        );
    }


    @PostMapping("/stub/order")
    public String addOrderStub(@RequestBody Object stubData) {
        try {
            String stubJson = objectMapper.writeValueAsString(stubData);

            wireMockServer.stubFor(
                    WireMock.get(WireMock.urlPathMatching("/api/v1/orders/user/\\d+"))
                            .willReturn(WireMock.aResponse()
                                    .withStatus(200)
                                    .withHeader("Content-Type", "application/json")
                                    .withBody(stubJson))
            );
            return "Корешок заказа успешно добавлен";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

}
