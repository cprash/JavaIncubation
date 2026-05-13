package org.APITesting.epam.HomeTasks;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class Task2Weather {
    private final String APP_ID = "67036a35f4e7ba7e097b86c6a1bbcc99";

    @BeforeClass
    void setup() {
        RestAssured.baseURI = "http://api.openweathermap.org";
        RestAssured.basePath = "/data/2.5";
        RestAssured.requestSpecification = new RequestSpecBuilder().
                setContentType(ContentType.JSON).build();
    }

    @Test
    public void weatherWithStateAndLatLon() {
        Response stateWeather = given().
                log().all().
                pathParams("your_key", APP_ID).
        when().
                get("/weather?q=hyderabad&appid={your_key}").
        then().
                assertThat().statusCode(200).
                extract().response();

        String longitude = stateWeather.path("coord.lon").toString();
        String latitude = stateWeather.path("coord.lat").toString();

        given().
                log().all().
                pathParam("lat", latitude).
                pathParam("lon", longitude).
                pathParam("your_key", APP_ID).
       when().
                get("https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={your_key}").
       then().
                assertThat().statusCode(200).
                body("name", equalTo("Hyderabad")).
                body("sys.country", equalTo("IN")).
                body("main.temp_min", greaterThan(0F)).
                body("main.temp", greaterThan(0F));
    }
}
