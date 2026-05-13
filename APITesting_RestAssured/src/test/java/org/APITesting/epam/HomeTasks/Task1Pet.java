package org.APITesting.epam.HomeTasks;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.APITesting.epam.HomeTasks.model.Category;
import org.APITesting.epam.HomeTasks.model.Pet;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;

public class Task1Pet {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io";
        RestAssured.basePath = "/v2";
        RestAssured.requestSpecification = new RequestSpecBuilder().setContentType(ContentType.JSON).setAccept(ContentType.JSON).build();
    }

    @Test
    void testTask1() {
        Category category = new Category(1, "dog");
        Pet pet = new Pet(12345, "snoopie", category, "pending");
        given().body(pet).when().post("/pet").then().assertThat().statusCode(200);

        Response response = get("/pet/12345");
        int statusCode = response.statusCode();
        String contentType = response.getContentType();
        Pet resultPet = response.as(Pet.class);
        Assert.assertEquals(statusCode, 200);
        Assert.assertEquals(contentType, "application/json");
        Assert.assertEquals(resultPet.getName(), "snoopie");
        Assert.assertEquals(resultPet.getCategory().getName(), "dog");
        Assert.assertEquals(resultPet.getStatus(), "pending");

    }


}