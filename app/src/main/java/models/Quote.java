package models;

import com.google.gson.annotations.SerializedName;

public class Quote {
    // Maps the JSON field "quote" → this member
    @SerializedName("quote")
    private String text;

    // Maps the JSON field "author" → this member
    @SerializedName("author")
    private String author;

    public String getText() {
        return text;
    }

    public String getAuthor() {
        return author;
    }
}
