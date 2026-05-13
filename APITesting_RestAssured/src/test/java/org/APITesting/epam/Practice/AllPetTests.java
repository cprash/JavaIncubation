package org.APITesting.epam.Practice;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import org.APITesting.epam.HomeTasks.model.Category;
import org.APITesting.epam.HomeTasks.model.Pet;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class AllPetTests {
    @BeforeClass
    public void setup() {
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://petstore.swagger.io")
                .setBasePath("/v2")
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    public void allPetTests() {
        Category dog = new Category(1, "Dog");
        Pet newPet = new Pet(12345, "ScoobyDoo", dog, "Pending");
        int id = given().body(newPet).when().post("/pet").then().extract().as(Pet.class).getId();
        String strId = String.valueOf(id);
        System.out.println(strId);

        given().pathParams("newPetID", strId).get("/pet/{newPetID}").then().assertThat().statusCode(200)
                .body("status", equalTo("Pending"))
                .body("name", equalTo("ScoobyDoo"));

        newPet.setStatus("available");
        newPet.setId(Integer.parseInt(strId));
        given().body(newPet).when().put("/pet").then().assertThat().statusCode(200);

        given().pathParams("newPetID", strId).get("/pet/{newPetID}").then().assertThat().statusCode(200)
                .body("status", equalTo("available"))
                .body("name", equalTo("ScoobyDoo"));

        given().pathParams("newPetid", strId).when().delete("/pet/{newPetid}").then().statusCode(200);

        given().header("api_key","special-key").pathParam("newPetid", strId).when().get("/pet/{newPetid}").then().statusCode(200);


    }
}
