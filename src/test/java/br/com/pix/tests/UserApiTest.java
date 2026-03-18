package br.com.pix.tests;


import br.com.pix.base.BaseApiTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserApiTest extends BaseApiTest {

    @Test(description = "Validar consulta de usuário por id",groups = {"aceitacao"})
    public void shouldGetUserById() {

        Response response =
                given()
                        .log().all()
                        .spec(requestSpec)
                        .contentType(ContentType.JSON)
                        .pathParam("id", 2)
                        .when()
                        .get("/users/{id}")
                        .then()
                        .log().all()
                        .extract()
                        .response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 2);
        Assert.assertEquals(response.jsonPath().getString("username"), "Antonette");
    }

    @Test(description = "Validar criação de usuário",groups = {"funcional"})
    public void shouldCreateUser() {

        String payload = """
            {
              "title": "foo",
              "body": "bar",
              "userId": 1
            }
            """;

        Response response =
                given()
                        .log().all()
                        .spec(requestSpec)
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post("/posts")
                        .then()
                        .log().all()
                        .extract()
                        .response();

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("title"), "foo");
        Assert.assertEquals(response.jsonPath().getString("body"), "bar");
        Assert.assertEquals(response.jsonPath().getInt("userId"), 1);
    }
}