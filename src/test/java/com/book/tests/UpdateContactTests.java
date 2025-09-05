package com.book.tests;

import com.book.core.TestBase;
import com.phonebook.dto.ContactDto;
import com.phonebook.endpoints.ContactApi;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.phonebook.data.ObjectsData.auth;
import static com.phonebook.data.ObjectsData.contactDto;
import static com.phonebook.endpoints.AuthApi.login;
import static com.phonebook.endpoints.ContactApi.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class UpdateContactTests extends TestBase {

    String id;
    String token;

    @BeforeMethod
    public void preRequest(){
        String responseToken =login(auth).statusCode(200)
                .extract().path("token");

        token = responseToken;

        String message = addContact(AUTH, token,contactDto)
                .assertThat().statusCode(200)
                .extract().path("message");

        String[] split=message.split(": ");
        id = split[1];
    }

    @Test
    public void updateContactSuccessTest(){

        ContactDto newContact = ContactDto.builder()
                .id(id)
                .name("Vaness")
                .lastName("Rogg")
                .email("inoster123@gmail.com")
                .phone("0123412341234")
                .address("Lisabon")
                .description("Manager")
                .build();
        given()
                .header(AUTH, token)
                .contentType(ContentType.JSON)
                .body(newContact)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("message", equalTo("Contact was updated"));
    }

    @Test
    public void updateContactWithWrongIdTest(){
        ContactDto updateContactWrongId = ContactDto.builder()
                .id("2345franker34567")
                .name("Leon")
                .lastName("Serafimer")
                .email("ranke12@gm.com")
                .phone("0912345677445")
                .address("Patagonia")
                .description("extrasens")
                .build();

        given()
                .header(AUTH, token)
                .contentType(ContentType.JSON)
                .body(updateContactWrongId)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(400)
                .assertThat().body("message",containsString("not found in your contacts!"));
    }
}

