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

public class NovemberExams2024 extends AppCompatActivity implements QuestionAnswerAdapter.OnFavoriteChangeListener {

    private AdView adViewHeader;
    private AdView adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_november_exams2024);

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
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q1, R.drawable.nov24a1));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q2, R.drawable.nov24a2));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q3, R.drawable.nov24a3));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q4, R.drawable.nov24a4));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q5, R.drawable.nov24a5));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q6, R.drawable.nov24a6));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q7, R.drawable.nov24a7));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q8, R.drawable.nov24a8));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q9, R.drawable.nov24a9));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q10, R.drawable.nov24a10));
        questionAnswers.add(new QuestionAnswer(R.drawable.nov24q11, R.drawable.nov24a11));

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
