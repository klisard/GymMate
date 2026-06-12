// app/src/main/java/com/example/gymmate/fragments/TipsFragment.java
package com.example.gymmate.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.gymmate.R;
import api.QuoteApi;
import models.Quote;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class TipsFragment extends Fragment {

    private static final String TAG = "TipsFragment";

    private TextView tvQuote, tvAuthor;
    private ProgressBar progressBar;
    private View quoteContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tips, container, false);
        tvQuote = view.findViewById(R.id.tvQuote);
        tvAuthor = view.findViewById(R.id.tvAuthor);
        progressBar = view.findViewById(R.id.progressBar);
        quoteContainer = view.findViewById(R.id.quoteContainer);

        fetchRandomQuote(); //"fitness" to fetch fitness quotes
        return view;
    }

    private void fetchRandomQuote() {
        progressBar.setVisibility(View.VISIBLE);
        quoteContainer.setVisibility(View.GONE);

        // Build Retrofit with API Ninjas base URL
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.api-ninjas.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        QuoteApi api = retrofit.create(QuoteApi.class);
        //null or "" to get a random quote; or "fitness" for fitness‐related quotes
        Call<List<Quote>> call = api.getQuotes(null);

        call.enqueue(new Callback<List<Quote>>() {
            @Override
            public void onResponse(@NonNull Call<List<Quote>> call,
                                   @NonNull Response<List<Quote>> response) {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<Quote> quotes = response.body();
                    if (quotes.isEmpty()) {
                        Toast.makeText(getContext(), "No quotes returned", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Pick the first quote in the list
                    Quote q = quotes.get(0);
                    tvQuote.setText("\"" + q.getText() + "\"");

                    String authorText = q.getAuthor();
                    if (authorText == null || authorText.trim().isEmpty()) {
                        tvAuthor.setText("- Unknown");
                    } else {
                        tvAuthor.setText("- " + authorText);
                    }

                    quoteContainer.setVisibility(View.VISIBLE);
                } else {
                    int code = response.code();
                    String message = response.message();
                    Log.e(TAG, "API response not successful: code=" + code + " message=" + message);
                    Toast.makeText(getContext(),
                            "Failed to load quote (code " + code + ")", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Quote>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.e(TAG, "Network error fetching quotes", t);
                Toast.makeText(getContext(),
                        "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
