package com.example.courseproject.api;

import com.example.courseproject.api.model.BooksResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface LibriVoxApi {
    @GET("api/feed/audiobooks/")
    Call<BooksResponse> getAudiobookById(
            @Query("id") String id,
            @Query("format") String format
    );

    @GET("api/feed/audiobooks/")
    Call<BooksResponse> getAllBooks(
            @Query("offset") int offset,
            @Query("limit") int limit,
            @Query("format") String format
    );

}
