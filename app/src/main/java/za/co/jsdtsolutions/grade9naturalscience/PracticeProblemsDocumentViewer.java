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

public class PracticeProblemsDocumentViewer extends AppCompatActivity {
    private AdView adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_practice_problems_document_viewer);

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // Load Banner Ads
        adViewFooter = findViewById(R.id.adViewFooter);
        loadBannerAds();

        // Get the topic name from the intent
        String topic = getIntent().getStringExtra("TOPIC");

        // Check if the topic is null or empty
        if (topic == null || topic.isEmpty()) {
            // Handle the case where the topic is not provided
            finish(); // Close the activity
            return;
        }

        // Prepare the list of question-answer pairs
        List<QuestionAnswer> questionAnswers = getQuestionsForTopic(topic);

        // Set up the RecyclerView to display the questions and answers
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        QuestionAnswerAdapter adapter = new QuestionAnswerAdapter(this, questionAnswers, null);
        recyclerView.setAdapter(adapter);
    }

    // Method to load banner ads
    private void loadBannerAds() {
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewFooter.loadAd(adRequest);
    }

    // Manage the lifecycle of the AdViews
    @Override
    protected void onPause() {
        if (adViewFooter != null) adViewFooter.pause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adViewFooter != null) adViewFooter.resume();
    }

    // Method to get the list of question-answer pairs based on the topic
    private List<QuestionAnswer> getQuestionsForTopic(String topic) {
        List<QuestionAnswer> questionAnswers = new ArrayList<>();

        switch (topic) {
            case "Multiple Choice Term 1 and 2":
                questionAnswers.add(new QuestionAnswer(R.drawable.jun25q11, R.drawable.jun25a11));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q1, R.drawable.jun24a1));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q1, R.drawable.jun23a1));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q11, R.drawable.jun22a11));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar25q11, R.drawable.mar25a11));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q11, R.drawable.mar24a11));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q11, R.drawable.mar23a11));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q1, R.drawable.mar22a1));
                break;

            case "Terminology Term 1 and 2":
                questionAnswers.add(new QuestionAnswer(R.drawable.jun25q12, R.drawable.jun25a12));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q2, R.drawable.jun24a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q2, R.drawable.jun23a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q12, R.drawable.jun22a12));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar25q12, R.drawable.mar25a12));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q12, R.drawable.mar24a12));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q12, R.drawable.mar23a12));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q2, R.drawable.mar22a2));
                break;


            case "Matching Table Term 1 and 2":
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q3, R.drawable.jun24a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q3, R.drawable.jun23a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q13, R.drawable.jun22a13));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q13, R.drawable.mar24a13));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q13, R.drawable.mar23a13));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q3, R.drawable.mar22a3));
                break;


            case "Life and Living":
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q2, R.drawable.jun22a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q3, R.drawable.jun22a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q4, R.drawable.jun22a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q5, R.drawable.jun22a5));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar25q2, R.drawable.mar25a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q14, R.drawable.mar24a14));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q2, R.drawable.mar24a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q3, R.drawable.mar24a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q4, R.drawable.mar24a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q5, R.drawable.mar24a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar24q6, R.drawable.mar24a6));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q21, R.drawable.mar23a21));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q22, R.drawable.mar23a22));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q23, R.drawable.mar23a23));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q31, R.drawable.mar23a31));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q32, R.drawable.mar23a32));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar23q33, R.drawable.mar23a33));

                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q4, R.drawable.mar22a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q5, R.drawable.mar22a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.mar22q6, R.drawable.mar22a6));
                break;


            case "Matter and Materials":
                questionAnswers.add(new QuestionAnswer(R.drawable.jun25q2, R.drawable.jun25a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun25q3, R.drawable.jun25a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun25q4, R.drawable.jun25a4));

                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q4, R.drawable.jun24a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q5, R.drawable.jun24a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q6, R.drawable.jun24a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q7, R.drawable.jun24a7));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q8, R.drawable.jun24a8));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun24q9, R.drawable.jun24a9));

                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q4, R.drawable.jun23a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q5, R.drawable.jun23a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q6, R.drawable.jun23a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q7, R.drawable.jun23a7));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q8, R.drawable.jun23a8));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun23q9, R.drawable.jun23a9));

                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q6, R.drawable.jun22a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.jun22q7, R.drawable.jun22a7));
                break;


            case "Multiple Choice Term 3 and 4":
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q1, R.drawable.nov24a1));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q1, R.drawable.nov23a1));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q1, R.drawable.nov22a1));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q1, R.drawable.nov21a1));

                questionAnswers.add(new QuestionAnswer(R.drawable.sep25q11, R.drawable.sep25a11));
                break;


            case "Terminology Term 3 and 4":
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q2, R.drawable.nov24a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q2, R.drawable.nov23a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q2, R.drawable.nov22a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q2, R.drawable.nov21a2));
                break;


            case "Matching Table Term 3 and 4":
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q3, R.drawable.nov24a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q3, R.drawable.nov23a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q3, R.drawable.nov22a3));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q3, R.drawable.nov21a3));

                questionAnswers.add(new QuestionAnswer(R.drawable.sep25q12, R.drawable.sep25a12));
                break;


            case "Energy and Change":
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q4, R.drawable.nov24a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q5, R.drawable.nov24a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q6, R.drawable.nov24a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q7, R.drawable.nov24a7));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q8, R.drawable.nov24a8));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q4, R.drawable.nov23a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q5, R.drawable.nov23a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q6, R.drawable.nov23a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q7, R.drawable.nov23a7));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q4, R.drawable.nov22a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q5, R.drawable.nov22a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q6, R.drawable.nov22a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q7, R.drawable.nov22a7));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q4, R.drawable.nov21a4));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q5, R.drawable.nov21a5));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q6, R.drawable.nov21a6));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q7, R.drawable.nov21a7));

                questionAnswers.add(new QuestionAnswer(R.drawable.sep25q2, R.drawable.sep25a2));
                questionAnswers.add(new QuestionAnswer(R.drawable.sep25q3, R.drawable.sep25a3));
                break;


            case "Planet Earth and Beyond":
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q9, R.drawable.nov24a9));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q10, R.drawable.nov24a10));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov24q11, R.drawable.nov24a11));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q8, R.drawable.nov23a8));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q9, R.drawable.nov23a9));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov23q10, R.drawable.nov23a10));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q8, R.drawable.nov22a8));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q9, R.drawable.nov22a9));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov22q10, R.drawable.nov22a10));

                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q8, R.drawable.nov21a8));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q9, R.drawable.nov21a9));
                questionAnswers.add(new QuestionAnswer(R.drawable.nov21q10, R.drawable.nov21a10));
                break;
            default:
                break;
        }

        return questionAnswers;
    }
}
