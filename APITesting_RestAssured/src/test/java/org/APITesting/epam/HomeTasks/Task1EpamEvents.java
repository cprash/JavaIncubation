package org.APITesting.epam.HomeTasks;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class Task1EpamEvents {

    @BeforeClass
    void setup() {
        RestAssured.baseURI = "https://events.epam.com";
        RestAssured.basePath = "/api/v2";
        RestAssured.requestSpecification = new RequestSpecBuilder().
                setContentType(ContentType.JSON).build();
    }

    @Test
    public void getEvents() {
        Response events =
        given().
                get("/events").
        then().
                assertThat().statusCode(200).
                extract().response();

        System.out.println(events.getBody());

    }
}
