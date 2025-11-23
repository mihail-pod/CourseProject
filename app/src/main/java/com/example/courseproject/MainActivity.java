package com.example.courseproject;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.courseproject.api.LibriVoxApi;
import com.example.courseproject.api.RetrofitClient;
import com.example.courseproject.api.model.Book;
import com.example.courseproject.api.model.BooksResponse;
import com.example.courseproject.R;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CourseProjectMain";
    private LibriVoxApi api;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        api = RetrofitClient.getApi();

        fetchAllBooks();
        //fetchAllBooksSortedByAuthor();
        //fetchAllBooksSortedByTitle();
        //fetchBookById("52");
    }

    // ================================================================
    // 1) Получить весь доступный список книг (limit = 50)
    // ================================================================
    private void fetchAllBooks() {
        Log.d(TAG, "Запрос: получить все книги (лимит 50)");

        Call<BooksResponse> call = api.getAllBooks(10, 50, "json");

        call.enqueue(new Callback<BooksResponse>() {
            @Override
            public void onResponse(Call<BooksResponse> call, Response<BooksResponse> response) {
                if (!response.isSuccessful()) {
                    Log.e(TAG, "Код ошибки = " + response.code());
                    return;
                }

                BooksResponse body = response.body();
                if (body == null || body.books == null) {
                    Log.e(TAG, "Пустой ответ");
                    return;
                }

                Log.d(TAG, "Полученные книги: " + body.books.size());
                for (Book b : body.books) {
                    Log.d(TAG, "Книга: " + b.title + " | Автор: " + getAuthorsString(b));
                }
            }

            @Override
            public void onFailure(Call<BooksResponse> call, Throwable t) {
                Log.e(TAG, "Отказ: " + t.getMessage());
            }
        });
    }

    // ================================================================
    // 2) Сортировка по авторам
    // ================================================================
    private void fetchAllBooksSortedByAuthor() {
        Log.d(TAG, "Запрос: получить все книги (сортировать по автору)");

        Call<BooksResponse> call = api.getAllBooks(0, 50, "json");

        call.enqueue(new Callback<BooksResponse>() {
            @Override
            public void onResponse(Call<BooksResponse> call, Response<BooksResponse> response) {
                if (!response.isSuccessful()) {
                    Log.e(TAG, "Код ошибки = " + response.code());
                    return;
                }

                BooksResponse body = response.body();
                if (body == null || body.books == null) {
                    Log.e(TAG, "Пустой ответ");
                    return;
                }

                List<Book> list = body.books;

                Collections.sort(list, new Comparator<Book>() {
                    @Override
                    public int compare(Book b1, Book b2) {
                        return getAuthorsString(b1).compareToIgnoreCase(getAuthorsString(b2));
                    }
                });

                Log.d(TAG, "Отсортированные по Автору:");
                for (Book b : list) {
                    Log.d(TAG, getAuthorsString(b) + " — " + b.title);
                }
            }

            @Override
            public void onFailure(Call<BooksResponse> call, Throwable t) {
                Log.e(TAG, "Отказ: " + t.getMessage());
            }
        });
    }

    // ================================================================
    // 3) Сортировка по названию
    // ================================================================
    private void fetchAllBooksSortedByTitle() {
        Log.d(TAG, "Запрос: получить все книги (сортированные по названию)");

        Call<BooksResponse> call = api.getAllBooks(0, 50, "json");

        call.enqueue(new Callback<BooksResponse>() {
            @Override
            public void onResponse(Call<BooksResponse> call, Response<BooksResponse> response) {
                if (!response.isSuccessful()) {
                    Log.e(TAG, "Код ошибки = " + response.code());
                    return;
                }

                BooksResponse body = response.body();
                if (body == null || body.books == null) {
                    Log.e(TAG, "Пустой ответ");
                    return;
                }

                List<Book> list = body.books;

                Collections.sort(list, new Comparator<Book>() {
                    @Override
                    public int compare(Book b1, Book b2) {
                        return b1.title.compareToIgnoreCase(b2.title);
                    }
                });

                Log.d(TAG, "Отсортированные по названию:");
                for (Book b : list) {
                    Log.d(TAG, b.title + " — " + getAuthorsString(b));
                }
            }

            @Override
            public void onFailure(Call<BooksResponse> call, Throwable t) {
                Log.e(TAG, "Отказ: " + t.getMessage());
            }
        });
    }

    // ================================================================
    // 4) Поиск книги по ID
    // ================================================================
    private void fetchBookById(String id) {
        Log.d(TAG, "Запрос: получить книгу по Id = " + id);

        Call<BooksResponse> call = api.getAudiobookById(id, "json");

        call.enqueue(new Callback<BooksResponse>() {
            @Override
            public void onResponse(Call<BooksResponse> call, Response<BooksResponse> response) {
                if (!response.isSuccessful()) {
                    Log.e(TAG, "Код ошибки = " + response.code());
                    return;
                }

                BooksResponse body = response.body();
                if (body == null || body.books == null || body.books.isEmpty()) {
                    Log.e(TAG, "Книга не найдена");
                    return;
                }

                Book b = body.books.get(0);
                Log.d(TAG, "Книга найдена:");
                Log.d(TAG, "ID: " + b.id);
                Log.d(TAG, "Название: " + b.title);
                Log.d(TAG, "Автор: " + getAuthorsString(b));
                Log.d(TAG, "Язык: " + b.language);
                Log.d(TAG, "Аннотация: " + b.description);
            }

            @Override
            public void onFailure(Call<BooksResponse> call, Throwable t) {
                Log.e(TAG, "Отказ: " + t.getMessage());
            }
        });
    }

    // ================================================================
    // ВСПОМОГАТЕЛЬНЫЙ МЕТОД — Получить строку авторов
    // ================================================================
    private String getAuthorsString(Book b) {
        if (b.authors == null || b.authors.isEmpty()) return "Неизвестный";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < b.authors.size(); i++) {
            if (i > 0) sb.append("; ");
            sb.append(b.authors.get(i).toString());
        }
        return sb.toString();
    }
}
