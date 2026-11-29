package com.ashwani.fincore.dto.request;

public class UserUpdateRequestDto {
    private String name;
    private String email;

    public UserUpdateRequestDto(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public UserUpdateRequestDto() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
