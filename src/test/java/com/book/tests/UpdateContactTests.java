package com.book.tests;

import com.book.core.TestBase;
import com.phonebook.dto.ContactDto;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.auth;
import static com.phonebook.data.ObjectsData.contactDto;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class UpdateContactTests extends TestBase {

    String token;
    String id;

    @BeforeMethod
    public void preRequest(){

        String responseToken =given()
                .contentType(ContentType.JSON)
                .body(auth)
                .when()
                .post("user/login/usernamepassword")
                .then().statusCode(200)
                .extract().path("token");

        token = responseToken;

        String message = given()
                .header(AUTH, token)
                .contentType(ContentType.JSON)
                .body(contactDto)
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(200)
                .extract().path("message");
    }

    @Test
    public void addContactForUpdateTest(){
        given()
                .header(AUTH, token)
                .contentType(ContentType.JSON)
                .body(ContactDto.builder()
                        .id("1")
                        .name("Ilias")
                        .lastName("Reisser")
                        .email("ilress32@gm.com")
                        .phone("01234213453456")
                        .address("Schworstadt")
                        .description("Manager"))
                .when()
                .post("contacts")
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("message", containsString("Contact was added!"));
    }

    @Test
    public void updateContactSuccessTest(){
        id = "1";
       String message =
                given()
                .header(AUTH, token)
                .when()
                .put("contacts/" + contactDto.getName())
                .then()
                .assertThat().statusCode(203)
                        .extract().path("message");
        System.out.println(message);
    }
}

