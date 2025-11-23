package com.example.courseproject.api.model;

import com.google.gson.annotations.SerializedName;

public class Author {
    @SerializedName("id")
    public String id;

    @SerializedName("first_name")
    public String firstName;

    @SerializedName("last_name")
    public String lastName;

    @SerializedName("dob")
    public String dob;

    @SerializedName("dod")
    public String dod;

    @Override
    public String toString() {
        return (lastName != null ? lastName : "") + (firstName != null ? ", " + firstName : "");
    }
}
