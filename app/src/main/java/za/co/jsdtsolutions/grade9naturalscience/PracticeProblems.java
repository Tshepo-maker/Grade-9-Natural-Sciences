package za.co.jsdtsolutions.grade9naturalscience;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class PracticeProblems extends AppCompatActivity {

    private Button buttonPaper1, buttonPaper2;
    private LinearLayout paper1Layout, paper2Layout;
    private AdView adViewHeader, adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_practice_problems);

        // Initialize Mobile Ads
        MobileAds.initialize(this, initializationStatus -> {});

        // Load Banner Ads
        adViewFooter = findViewById(R.id.adViewFooter);
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewFooter.loadAd(adRequest);

        // Initialize buttons and layouts
        buttonPaper1 = findViewById(R.id.button_paper1);
        buttonPaper2 = findViewById(R.id.button_paper2);
        paper1Layout = findViewById(R.id.paper1Layout);
        paper2Layout = findViewById(R.id.paper2Layout);

        // Set initial active button
        setActiveButton(buttonPaper1);
        setInactiveButton(buttonPaper2);
        paper1Layout.setVisibility(View.VISIBLE);
        paper2Layout.setVisibility(View.GONE);

        // Set click listeners for Paper1 and Paper2 buttons
        buttonPaper1.setOnClickListener(v -> {
            setActiveButton(buttonPaper1);
            setInactiveButton(buttonPaper2);
            paper1Layout.setVisibility(View.VISIBLE);
            paper2Layout.setVisibility(View.GONE);
        });

        buttonPaper2.setOnClickListener(v -> {
            setActiveButton(buttonPaper2);
            setInactiveButton(buttonPaper1);
            paper1Layout.setVisibility(View.GONE);
            paper2Layout.setVisibility(View.VISIBLE);
        });

        // Set click listeners for each button in Paper1
        findViewById(R.id.button_multiple_choice_pp1).setOnClickListener(v -> openDocument("Multiple Choice Term 1 and 2"));
        findViewById(R.id.button_terminology_pp1).setOnClickListener(v -> openDocument("Terminology Term 1 and 2"));
        findViewById(R.id.button_matching_table_pp1).setOnClickListener(v -> openDocument("Matching Table Term 1 and 2"));
        findViewById(R.id.button_life_and_living).setOnClickListener(v -> openDocument("Life and Living"));
        findViewById(R.id.button_matter_and_materials).setOnClickListener(v -> openDocument("Matter and Materials"));

        findViewById(R.id.button_multiple_choice_pp2).setOnClickListener(v -> openDocument("Multiple Choice Term 3 and 4"));
        findViewById(R.id.button_terminology_pp2).setOnClickListener(v -> openDocument("Terminology Term 3 and 4"));
        findViewById(R.id.button_matching_table_pp2).setOnClickListener(v -> openDocument("Matching Table Term 3 and 4"));
        findViewById(R.id.button_energy_and_change).setOnClickListener(v -> openDocument("Energy and Change"));
        findViewById(R.id.button_planet_and_beyond).setOnClickListener(v -> openDocument("Planet Earth and Beyond"));
    }

    // Method to set a button as inactive
    private void setInactiveButton(Button button) {
        button.setBackgroundColor(ContextCompat.getColor(this, android.R.color.black));
        button.setTextColor(ContextCompat.getColor(this, android.R.color.white));
    }

    // Method to set a button as active
    private void setActiveButton(Button button) {
        button.setBackgroundColor(ContextCompat.getColor(this, R.color.BlueJsdt));
        button.setTextColor(ContextCompat.getColor(this, android.R.color.white));
    }

    // Method to open the document viewer
    private void openDocument(String topic) {
        Intent intent = new Intent(this, PracticeProblemsDocumentViewer.class);
        intent.putExtra("TOPIC", topic); // Pass the topic name to the next activity
        startActivity(intent);
    }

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

    @Override
    protected void onDestroy() {
        if (adViewFooter != null) adViewFooter.destroy();
        super.onDestroy();
    }
}
