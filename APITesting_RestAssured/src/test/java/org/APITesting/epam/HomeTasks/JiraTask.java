package org.APITesting.epam.HomeTasks;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.post;

public class JiraTask {
    public static class Task6JIRA {

        @BeforeClass
        void setup() {
            RestAssured.baseURI = "https://rahulsharma21291.atlassian.net/rest/api/2";
            //RestAssured.requestSpecification = new RequestSpecBuilder().
              //      setContentType(ContentType.JSON).build();

        }

        @Test
        public void jiraOps() {
            //Create and Issue
            String postBody = "{\n" +
                    "    \"fields\": {\n" +
                    "        \"project\": {\n" +
                    "            \"key\": \"REST\"\n" +
                    "        },\n" +
                    "        \"summary\": \"REST ye merry gentlemen.\",\n" +
                    "        \"description\": \"Creating of an issue using project keys and issue type names using the REST API\",\n" +
                    "        \"issuetype\": {\n" +
                    "            \"name\": \"Bug\"\n" +
                    "        }\n" +
                    "    }\n" +
                    "}";
            Response events =
                    given().
                            header("Authorization", "Basic cmFodWxzaGFybWEyMTI5MUBnbWFpbC5jb206QVRBVFQzeEZmR0YwVDBIWGl1SDZkcTQ5dF90QnJHZ3h4eFpSNUpCMUlGcVpNWWZORDMzaXp3RzhRZ0txWlJ2WjZaT181VFp6VlVnT21BLVA0TFBkVHptMmRKbGlMVTJjdHMxMnl4ZFl6b0kwM1JMd0t4YU9LRm15aGpEZjF0WThSQzBDdFg3V3NZQjhWRnYyb1FzLVJCb20yMHEtUUlpOXhqZjc2Ul90QUZfbWhRZnRKcHdEeUhBPTBDODc3QUM5").
                            body(postBody).
                            contentType(ContentType.JSON).
                    when().
                            post("/issue").
                    then().
                            assertThat().statusCode(201).log().all().
                            extract().response();

            String bugID = events.path("key");

            //Update Issue Details
            String updatedBody="{\n" +
                    "    \"fields\" : {\n" +
                    "        \"summary\": \"Updated Summary\",\n" +
                    "        \"description\": \"Updated Description\"\n" +
                    "    }\n" +
                    "}";
            given().
                    header("Authorization", "Basic cmFodWxzaGFybWEyMTI5MUBnbWFpbC5jb206QVRBVFQzeEZmR0YwVDBIWGl1SDZkcTQ5dF90QnJHZ3h4eFpSNUpCMUlGcVpNWWZORDMzaXp3RzhRZ0txWlJ2WjZaT181VFp6VlVnT21BLVA0TFBkVHptMmRKbGlMVTJjdHMxMnl4ZFl6b0kwM1JMd0t4YU9LRm15aGpEZjF0WThSQzBDdFg3V3NZQjhWRnYyb1FzLVJCb20yMHEtUUlpOXhqZjc2Ul90QUZfbWhRZnRKcHdEeUhBPTBDODc3QUM5").
                    body(updatedBody).
                    contentType(ContentType.JSON).
            when().
                    put("/issue/"+bugID).
            then().
                    assertThat().statusCode(204).log().all();

            //Get Issue Details
            given().
                    header("Authorization", "Basic cmFodWxzaGFybWEyMTI5MUBnbWFpbC5jb206QVRBVFQzeEZmR0YwVDBIWGl1SDZkcTQ5dF90QnJHZ3h4eFpSNUpCMUlGcVpNWWZORDMzaXp3RzhRZ0txWlJ2WjZaT181VFp6VlVnT21BLVA0TFBkVHptMmRKbGlMVTJjdHMxMnl4ZFl6b0kwM1JMd0t4YU9LRm15aGpEZjF0WThSQzBDdFg3V3NZQjhWRnYyb1FzLVJCb20yMHEtUUlpOXhqZjc2Ul90QUZfbWhRZnRKcHdEeUhBPTBDODc3QUM5").
                    body(updatedBody).
                    contentType(ContentType.JSON).
            when().
                    get("/issue/"+bugID).
            then().
                    assertThat().statusCode(200).log().all();

            //Attachment
            given().
                    header("Authorization", "Basic cmFodWxzaGFybWEyMTI5MUBnbWFpbC5jb206QVRBVFQzeEZmR0YwVDBIWGl1SDZkcTQ5dF90QnJHZ3h4eFpSNUpCMUlGcVpNWWZORDMzaXp3RzhRZ0txWlJ2WjZaT181VFp6VlVnT21BLVA0TFBkVHptMmRKbGlMVTJjdHMxMnl4ZFl6b0kwM1JMd0t4YU9LRm15aGpEZjF0WThSQzBDdFg3V3NZQjhWRnYyb1FzLVJCb20yMHEtUUlpOXhqZjc2Ul90QUZfbWhRZnRKcHdEeUhBPTBDODc3QUM5").
                    header("X-Atlassian-Token","no-check").
                    multiPart(new File("abc.txt")).
            when().
                    post("/issue/"+bugID+"/attachments").
            then().
                    assertThat().statusCode(200);

            //Delete
            given().
                    header("Authorization", "Basic cmFodWxzaGFybWEyMTI5MUBnbWFpbC5jb206QVRBVFQzeEZmR0YwVDBIWGl1SDZkcTQ5dF90QnJHZ3h4eFpSNUpCMUlGcVpNWWZORDMzaXp3RzhRZ0txWlJ2WjZaT181VFp6VlVnT21BLVA0TFBkVHptMmRKbGlMVTJjdHMxMnl4ZFl6b0kwM1JMd0t4YU9LRm15aGpEZjF0WThSQzBDdFg3V3NZQjhWRnYyb1FzLVJCb20yMHEtUUlpOXhqZjc2Ul90QUZfbWhRZnRKcHdEeUhBPTBDODc3QUM5").
                    contentType(ContentType.JSON).
                    when().
                    delete("/issue/"+bugID).
                    then().
                    assertThat().statusCode(204).log().all();



        }
    }
}
