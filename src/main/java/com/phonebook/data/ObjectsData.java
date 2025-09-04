package com.phonebook.data;

import com.phonebook.dto.AuthRequestDto;
import com.phonebook.dto.ContactDto;

public class ObjectsData {

    public static AuthRequestDto auth = AuthRequestDto.builder()
            .username("igreck25@mail.com")
            .password("Igreck$123")
            .build();

    public static ContactDto contactDto = ContactDto.builder()
            .name("Hank")
            .lastName("Klein")
            .email("klann1@gm.com")
            .phone("01234567891")
            .address("Freiburg")
            .description("Driver")
            .build();
}
