package com.example.serviceb;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.emptyOrNullString;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class MessageResourceTest {

    @Test
    void messageReturnsExpectedPayload() {
        given()
                .when()
                .get("/api/message")
                .then()
                .statusCode(200)
                .body("service", equalTo("service-b"))
                .body("message", equalTo("pong"))
                .body("correlationId", not(emptyOrNullString()));
    }

    @Test
    void propagatesInboundCorrelationId() {
        String correlationId = "test-correlation-id-123";

        given()
                .header(CorrelationIdFilter.HEADER, correlationId)
                .when()
                .get("/api/message")
                .then()
                .statusCode(200)
                .header(CorrelationIdFilter.HEADER, equalTo(correlationId))
                .body("correlationId", equalTo(correlationId));
    }

    @Test
    void generatesCorrelationIdWhenMissing() {
        String generatedId = given()
                .when()
                .get("/api/message")
                .then()
                .statusCode(200)
                .header(CorrelationIdFilter.HEADER, notNullValue())
                .header(CorrelationIdFilter.HEADER, not(emptyOrNullString()))
                .body("correlationId", not(emptyOrNullString()))
                .extract()
                .header(CorrelationIdFilter.HEADER);

        given()
                .when()
                .get("/api/message")
                .then()
                .statusCode(200)
                .header(CorrelationIdFilter.HEADER, is(not(equalTo(generatedId))));
    }
}
