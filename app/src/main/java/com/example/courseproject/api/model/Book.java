package com.example.courseproject.api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Book {
    @SerializedName("id")
    public String id;

    @SerializedName("title")
    public String title;

    @SerializedName("description")
    public String description;

    @SerializedName("url_text_source")
    public String urlTextSource;

    @SerializedName("language")
    public String language;

    @SerializedName("copyright_year")
    public String copyrightYear;

    @SerializedName("num_sections")
    public String numSections;

    @SerializedName("url_rss")
    public String urlRss;

    @SerializedName("url_zip_file")
    public String urlZipFile;

    @SerializedName("url_project")
    public String urlProject;

    @SerializedName("url_librivox")
    public String urlLibrivox;

    @SerializedName("url_other")
    public String urlOther;

    @SerializedName("totaltime")
    public String totaltime;

    @SerializedName("totaltimesecs")
    public Integer totaltimesecs;

    @SerializedName("authors")
    public List<Author> authors;

    @Override
    public String toString() {
        String authorsStr = "";
        if (authors != null && !authors.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Author a : authors) {
                if (sb.length() > 0) sb.append("; ");
                sb.append(a.toString());
            }
            authorsStr = sb.toString();
        }
        return "Book{id=" + id + ", title=" + title + ", authors=[" + authorsStr + "], language=" + language + "}";
    }
}
