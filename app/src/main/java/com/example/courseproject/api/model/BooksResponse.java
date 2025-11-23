package com.example.courseproject.api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BooksResponse {
    @SerializedName("books")
    public List<Book> books;
}
