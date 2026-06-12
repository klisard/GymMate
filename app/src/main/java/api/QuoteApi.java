package api;

import models.Quote;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

public interface QuoteApi {
    //Fetch random quote(s) from API Ninjas.
    @Headers("X-Api-Key: ghFPRJRl4jSn7tkhtqfmLg==nTI2ezhzeF5uiBnd")
    @GET("v1/quotes")
    Call<List<Quote>> getQuotes(
            @Query("fitness") String category
    );
}
