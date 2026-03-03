package za.co.jsdtsolutions.grade9naturalscience;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class Notes extends AppCompatActivity {

    private Button buttonPaper1, buttonPaper2;
    private LinearLayout paper1Layout, paper2Layout;
    private AdView adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // Load Footer AdView
        adViewFooter = findViewById(R.id.adViewFooter);
        loadBannerAd();



        /*
        // Set click listeners for Paper 1 topics
        findViewById(R.id.button_animal_nutrition).setOnClickListener(v -> openImageViewer(R.drawable.t1u1an));
        findViewById(R.id.button_digestion_in_non).setOnClickListener(v -> openImageViewer(R.drawable.t1u2dnrr));
        findViewById(R.id.button_all_about_feed).setOnClickListener(v -> openImageViewer(R.drawable.t1u3ffp));

        findViewById(R.id.button_animal_production_systems).setOnClickListener(v -> openImageViewer(R.drawable.t2u1aps));
        findViewById(R.id.button_animal_shelter).setOnClickListener(v -> openImageViewer(R.drawable.t2u2as));
        findViewById(R.id.button_behaviour_and_handling).setOnClickListener(v -> openImageViewer(R.drawable.t2u3bha));

        findViewById(R.id.button_the_male_production).setOnClickListener(v -> openImageViewer(R.drawable.t3u1tmrs));
        findViewById(R.id.button_the_female_production).setOnClickListener(v -> openImageViewer(R.drawable.t3u2tfrs));
        findViewById(R.id.button_naturing_mating_and).setOnClickListener(v -> openImageViewer(R.drawable.t3u3nm));
        findViewById(R.id.button_fertilisation_and_pregnancy).setOnClickListener(v -> openImageViewer(R.drawable.t3u4fap));
        findViewById(R.id.button_the_birth_process).setOnClickListener(v -> openImageViewer(R.drawable.t3u5tbp));
        findViewById(R.id.button_lactation).setOnClickListener(v -> openImageViewer(R.drawable.t3u6lac));

        findViewById(R.id.button_animal_health).setOnClickListener(v -> openImageViewer(R.drawable.t4u1ah));
        findViewById(R.id.button_animal_diseases).setOnClickListener(v -> openImageViewer(R.drawable.t4u2ah));
        findViewById(R.id.button_plant_and_metallic).setOnClickListener(v -> openImageViewer(R.drawable.t4u3pfa));
        findViewById(R.id.button_parasites_in_farms).setOnClickListener(v -> openImageViewer(R.drawable.t4u4pmsp));

        findViewById(R.id.button_basic_genetic_concerpts).setOnClickListener(v -> openImageViewer(R.drawable.t5u1bgc));
        findViewById(R.id.button_patterns_oh_inheritance).setOnClickListener(v -> openImageViewer(R.drawable.t5u2poi));
        findViewById(R.id.button_variation_and_mutation).setOnClickListener(v -> openImageViewer(R.drawable.t5u3vam));
        findViewById(R.id.button_selection_and_breeding).setOnClickListener(v -> openImageViewer(R.drawable.t5u4sab));
        findViewById(R.id.button_genetic_modification).setOnClickListener(v -> openImageViewer(R.drawable.t5u5gm));

        findViewById(R.id.button_land_as_an).setOnClickListener(v -> openImageViewer(R.drawable.t6u1an));
        findViewById(R.id.button_labour_as_an).setOnClickListener(v -> openImageViewer(R.drawable.t6u2lab));
        findViewById(R.id.button_capital_as_an).setOnClickListener(v -> openImageViewer(R.drawable.t6u3cap));
        findViewById(R.id.button_management_as_an).setOnClickListener(v -> openImageViewer(R.drawable.t6u4man));

        findViewById(R.id.button_what_is_agricultural).setOnClickListener(v -> openImageViewer(R.drawable.t7u1wam));
        findViewById(R.id.button_agricultural_marketing_systems).setOnClickListener(v -> openImageViewer(R.drawable.t7u2ams));

        findViewById(R.id.button_agricultural_enterpreneurship).setOnClickListener(v -> openImageViewer(R.drawable.t8u1ae));
        findViewById(R.id.button_agri_business_plan).setOnClickListener(v -> openImageViewer(R.drawable.t8u2abp));


         */

    }

    private void setActiveButton(Button button) {
        button.setBackgroundColor(ContextCompat.getColor(this, R.color.BlueJsdt));
        button.setTextColor(ContextCompat.getColor(this, android.R.color.white));
    }

    // Method to set a button as inactive
    private void setInactiveButton(Button button) {
        button.setBackgroundColor(ContextCompat.getColor(this, android.R.color.black));
        button.setTextColor(ContextCompat.getColor(this, android.R.color.white));
    }

    // Load banner ad into Footer AdView
    private void loadBannerAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewFooter.loadAd(adRequest);
    }

    // Open ImageViewerActivity with the selected image
    private void openImageViewer(int imageResId) {
        Intent intent = new Intent(this, NotesDocumentViewer.class);
        intent.putExtra("IMAGE_RES_ID", imageResId); // Pass the image resource ID
        startActivity(intent);
    }

    // Manage AdView lifecycle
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
