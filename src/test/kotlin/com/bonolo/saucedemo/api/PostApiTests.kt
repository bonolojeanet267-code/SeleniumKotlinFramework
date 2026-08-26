package com.bonolo.saucedemo.api

import io.restassured.RestAssured
import io.restassured.http.ContentType
//import io.restassured.module.jsv.JsonSchemaValidator
import org.hamcrest.Matchers.*
import org.testng.annotations.BeforeClass
import org.testng.annotations.Test

class PostApiTests {

    @BeforeClass
    fun setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com"
    }

    @Test(description = "GET all posts returns 200 and a non-empty list")
    fun getAllPostsSucceeds() {
        RestAssured.given()
            .`when`().get("/posts")
            .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
    }

    @Test(description = "GET single post returns correct fields")
    fun getSinglePostReturnsExpectedFields() {
        RestAssured.given()
            .pathParam("id", 1)
            .`when`().get("/posts/{id}")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", notNullValue())
            .body("title", not(emptyString()))
    }

    @Test(description = "GET non-existent post returns 404")
    fun getNonExistentPostReturns404() {
        RestAssured.given()
            .`when`().get("/posts/99999")
            .then()
            .statusCode(404)
    }

    @Test(description = "POST creates a new post and returns 201")
    fun createPostSucceeds() {
        val requestBody = mapOf(
            "title" to "QA Automation with Kotlin",
            "body" to "Testing REST Assured with Kotlin against JSONPlaceholder",
            "userId" to 1
        )

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .`when`().post("/posts")
            .then()
            .statusCode(201)
            .body("title", equalTo(requestBody["title"]))
            .body("id", notNullValue())
    }

    @Test(description = "PUT updates an existing post")
    fun updatePostSucceeds() {
        val updatedBody = mapOf(
            "id" to 1,
            "title" to "Updated title",
            "body" to "Updated body content",
            "userId" to 1
        )

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(updatedBody)
            .`when`().put("/posts/1")
            .then()
            .statusCode(200)
            .body("title", equalTo("Updated title"))
    }

    @Test(description = "DELETE removes a post and returns 200")
    fun deletePostSucceeds() {
        RestAssured.given()
            .`when`().delete("/posts/1")
            .then()
            .statusCode(200)
    }
}