package za.co.jsdtsolutions.grade9naturalscience;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.gms.ads.MobileAds;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.UpdateAvailability;

public class MainActivity extends AppCompatActivity {

    private AppUpdateManager appUpdateManager;
    private static final int REQUEST_CODE_UPDATE = 123;
    private ImageButton supportUsIcon;
    private ConsentInformation consentInformation;
    private ConsentForm consentForm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // Initialize and request user consent
        initializeConsentManagement();

        // Show disclaimer pop-up if not already accepted
        checkAndShowDisclaimer();

        // Set up GridLayout Cards and click listeners
        setCardClickListeners();

        // Set up Support Us Icon Button
        supportUsIcon = findViewById(R.id.support_us_icon);
        supportUsIcon.setOnClickListener(v -> openActivity(SupportUs.class));

        // Set up Favorite Icon Button
        ImageButton favoriteButton = findViewById(R.id.favorite_icon);
        favoriteButton.setOnClickListener(v -> openActivity(Favorite.class));

        // Check for app updates
        checkForAppUpdates();
    }

    private void initializeConsentManagement() {
        // Create parameters for GDPR compliance
        ConsentRequestParameters params = new ConsentRequestParameters.Builder()
                .setTagForUnderAgeOfConsent(false) // Change to true if the app is child-directed
                .build();

        // Get consent information
        consentInformation = UserMessagingPlatform.getConsentInformation(this);

        // Request consent information update
        consentInformation.requestConsentInfoUpdate(
                this,
                params,
                () -> {
                    // Check if consent form is available
                    if (consentInformation.isConsentFormAvailable()) {
                        loadConsentForm();
                    }
                },
                formError -> {
                    // Log or handle the error properly
                    Toast.makeText(MainActivity.this, "Consent info update failed: " + formError.getMessage(), Toast.LENGTH_SHORT).show();
                }
        );
    }

    private void loadConsentForm() {
        UserMessagingPlatform.loadConsentForm(
                this,
                consentForm -> {
                    this.consentForm = consentForm;

                    // Show the consent form if required
                    if (consentInformation.getConsentStatus() == ConsentInformation.ConsentStatus.REQUIRED) {
                        consentForm.show(
                                MainActivity.this,
                                formError -> {
                                    // Handle dismissal or errors
                                    if (formError != null) {
                                        Toast.makeText(MainActivity.this, "Consent form error: " + formError.getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                }
                        );
                    }
                },
                formError -> {
                    // Handle error in loading consent form
                    Toast.makeText(this, "Error loading consent form: " + formError.getMessage(), Toast.LENGTH_SHORT).show();
                }
        );
    }

    private void checkAndShowDisclaimer() {
        SharedPreferences preferences = getSharedPreferences("DisclaimerPrefs", MODE_PRIVATE);
        boolean isDisclaimerAccepted = preferences.getBoolean("isAccepted", false);

        if (!isDisclaimerAccepted) {
            new AlertDialog.Builder(this)
                    .setTitle("Disclaimer")
                    .setMessage("By using this app, you agree to the terms and conditions outlined in the disclaimer. Please read the disclaimer carefully before proceeding.")
                    .setPositiveButton("I Accept", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            SharedPreferences.Editor editor = preferences.edit();
                            editor.putBoolean("isAccepted", true);
                            editor.apply();
                            dialog.dismiss();
                        }
                    })
                    .setNegativeButton("Exit", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            finish();
                        }
                    })
                    .setCancelable(false)
                    .show();
        }
    }

    private void setCardClickListeners() {
        GridLayout gridLayout = findViewById(R.id.gridLayout);
        for (int i = 0; i < gridLayout.getChildCount(); i++) {
            CardView cardView = (CardView) gridLayout.getChildAt(i);
            cardView.setOnClickListener(view -> {
                switch (view.getId()) {
                    case R.id.card_practice_problems:
                        openActivity(PracticeProblems.class);
                        break;
                    case R.id.card_march_tests:
                        openActivity(MarchTests.class);
                        break;
                    case R.id.card_june_exams:
                        openActivity(JuneExams.class);
                        break;
                    case R.id.card_september_tests:
                        openActivity(SeptemberTests.class);
                        break;
                    case R.id.card_november_exams:
                        openActivity(NovemberExams.class);
                        break;
                    case R.id.card_assessor:
                        openPlayStore("com.tshepo.assesment_builder");
                        break;
                    case R.id.card_eduregister:
                        openPlayStore("app.jsdteduregister.co");
                        break;
                    case R.id.card_disclaimer:
                        openActivity(Disclaimer.class);
                        break;
                    default:
                        break;
                }
            });
        }
    }

    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(MainActivity.this, activityClass);
        startActivity(intent);
    }

    private void openPlayStore(String packageName) {
        try {
            // Try to open in Google Play Store app
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=" + packageName));
            intent.setPackage("com.android.vending");
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            // If Play Store app is not installed, open in browser
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));
            startActivity(intent);
        }
    }

    private void checkForAppUpdates() {
        appUpdateManager = AppUpdateManagerFactory.create(this);
        Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();

        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                    && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                try {
                    appUpdateManager.startUpdateFlowForResult(
                            appUpdateInfo, AppUpdateType.FLEXIBLE, MainActivity.this, REQUEST_CODE_UPDATE);
                } catch (IntentSender.SendIntentException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (appUpdateManager != null) {
            appUpdateManager.getAppUpdateInfo().addOnSuccessListener(appUpdateInfo -> {
                if (appUpdateInfo.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS) {
                    try {
                        appUpdateManager.startUpdateFlowForResult(
                                appUpdateInfo, AppUpdateType.FLEXIBLE, MainActivity.this, REQUEST_CODE_UPDATE);
                    } catch (IntentSender.SendIntentException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}
