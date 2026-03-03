package za.co.jsdtsolutions.grade9naturalscience;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;


import java.util.ArrayList;
import java.util.List;

public class MarchTests2023 extends AppCompatActivity implements QuestionAnswerAdapter.OnFavoriteChangeListener {

    private AdView adViewHeader;
    private AdView adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_march_tests2023);

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // Initialize and load header AdView
        adViewHeader = findViewById(R.id.adViewHeader);
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewHeader.loadAd(adRequest);

        // Initialize and load footer AdView
        adViewFooter = findViewById(R.id.adViewFooter);
        adViewFooter.loadAd(adRequest);

        // Initialize RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Prepare question-answer data
        List<QuestionAnswer> questionAnswers = new ArrayList<>();
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q11, R.drawable.mar23a11));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q12, R.drawable.mar23a12));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q13, R.drawable.mar23a13));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q21, R.drawable.mar23a21));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q22, R.drawable.mar23a22));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q23, R.drawable.mar23a23));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q31, R.drawable.mar23a31));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q32, R.drawable.mar23a32));
        questionAnswers.add(new QuestionAnswer(R.drawable.mar23q33, R.drawable.mar23a33));

        // Set adapter with Context, questionAnswers list, and OnFavoriteChangeListener
        QuestionAnswerAdapter adapter = new QuestionAnswerAdapter(this, questionAnswers, this);
        recyclerView.setAdapter(adapter);
    }

    // Implement the onFavoriteChanged method from the OnFavoriteChangeListener interface
    @Override
    public void onFavoriteChanged() {
        // Handle any specific actions needed when a favorite is changed
        // For example, you might want to refresh the data or update the UI
    }

    @Override
    protected void onPause() {
        if (adViewHeader != null) {
            adViewHeader.pause();
        }
        if (adViewFooter != null) {
            adViewFooter.pause();
        }
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adViewHeader != null) {
            adViewHeader.resume();
        }
        if (adViewFooter != null) {
            adViewFooter.resume();
        }
    }

    @Override
    protected void onDestroy() {
        if (adViewHeader != null) {
            adViewHeader.destroy();
        }
        if (adViewFooter != null) {
            adViewFooter.destroy();
        }
        super.onDestroy();
    }
}
