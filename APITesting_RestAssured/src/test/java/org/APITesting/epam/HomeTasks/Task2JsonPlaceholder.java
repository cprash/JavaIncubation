package org.APITesting.epam.HomeTasks;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.APITesting.epam.HomeTasks.model.Users;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.get;
import static org.hamcrest.Matchers.hasItems;

public class Task2JsonPlaceholder {
    @BeforeClass
    public void setup(){
        RestAssured.baseURI="https://jsonplaceholder.typicode.com";
        RestAssured.requestSpecification=new RequestSpecBuilder().setContentType(ContentType.JSON).setAccept(ContentType.JSON).build();
    }
    @Test
    public void testGet(){
        Response getUsers = get("/users");
        int statusCode = getUsers.statusCode();
        Users[] as = getUsers.as(Users[].class);
        Assert.assertTrue(as.length>3);
        getUsers.then().assertThat().statusCode(200).body("name",hasItems("Ervin Howell"));
    }

    }
