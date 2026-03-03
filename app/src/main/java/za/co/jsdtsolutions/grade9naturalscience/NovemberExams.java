package za.co.jsdtsolutions.grade9naturalscience;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.LoadAdError;

public class NovemberExams extends AppCompatActivity {

    private AdView adViewFooter;
    private RewardedAd rewardedAd;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "UnlockPrefs";
    private static final long UNLOCK_DURATION = 24 * 60 * 60 * 1000; // 24 hours in milliseconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_november_exams);

        // Initialize AdMob
        MobileAds.initialize(this, initializationStatus -> {});
        adViewFooter = findViewById(R.id.adViewFooter);

        // Load Banner Ads
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewFooter.loadAd(adRequest);

        // Initialize rewarded ad
        loadRewardedAd();

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Setup buttons
        setupButtons();
    }

    private void setupButtons() {
        // Unlocked buttons for the first three activities
        findViewById(R.id.button_november_exams_2024).setOnClickListener(v -> openActivity(NovemberExams2024.class));
        findViewById(R.id.button_november_exams_2023).setOnClickListener(v -> openActivity(NovemberExams2023.class));
        findViewById(R.id.button_november_exams_2022).setOnClickListener(v -> openActivity(NovemberExams2022.class));
        findViewById(R.id.button_november_exams_2021).setOnClickListener(v -> openActivity(NovemberExams2021.class));
    }

    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }

    private void setupLockedButton(int buttonId, String key, Class<?> activityClass) {
        Button button = findViewById(buttonId);

        long unlockTimestamp = sharedPreferences.getLong(key, 0);
        long currentTime = System.currentTimeMillis();
        boolean isUnlocked = (currentTime - unlockTimestamp) < UNLOCK_DURATION;

        if (isUnlocked) {
            button.setOnClickListener(v -> openActivity(activityClass));
        } else {
            button.setText(button.getText() + " 🔒");
            button.setOnClickListener(v -> showRewardedAd(button, key, activityClass));
        }
    }

    private void loadRewardedAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(this, "ca-app-pub-1270794040007434/6194897667", adRequest, new RewardedAdLoadCallback() {
            @Override
            public void onAdLoaded(RewardedAd ad) {
                rewardedAd = ad;
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                rewardedAd = null;
                Toast.makeText(NovemberExams.this, "Failed to load ad. Please try again later.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showRewardedAd(Button button, String key, Class<?> activityClass) {
        if (rewardedAd != null) {
            rewardedAd.show(this, rewardItem -> {
                // Ad watched successfully, unlock the button
                sharedPreferences.edit().putLong(key, System.currentTimeMillis()).apply();
                button.setText(button.getText().toString().replace(" 🔒", ""));
                button.setOnClickListener(v -> openActivity(activityClass));
                Toast.makeText(this, "Unlocked for 24 hours!", Toast.LENGTH_SHORT).show();
                loadRewardedAd(); // Load a new ad
            });
        } else {
            Toast.makeText(this, "Ad not loaded yet. Please try again.", Toast.LENGTH_SHORT).show();
            loadRewardedAd();
        }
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
