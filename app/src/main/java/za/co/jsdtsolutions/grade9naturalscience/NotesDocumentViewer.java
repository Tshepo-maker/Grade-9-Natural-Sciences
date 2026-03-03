package za.co.jsdtsolutions.grade9naturalscience;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class NotesDocumentViewer extends AppCompatActivity {

    private AdView adViewHeader, adViewFooter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes_document_viewer);

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this, initializationStatus -> {});

        // Load header and footer ads
        adViewHeader = findViewById(R.id.adViewHeader);
        adViewFooter = findViewById(R.id.adViewFooter);
        loadBannerAds();

        // Get the image resource ID passed from MainActivity
        int imageResId = getIntent().getIntExtra("IMAGE_RES_ID", -1);

        // Display the image in the ImageView
        ImageView imageView = findViewById(R.id.imageView);
        if (imageResId != -1) {
            imageView.setImageResource(imageResId);
        }
    }

    // Load banner ads into AdViews
    private void loadBannerAds() {
        AdRequest adRequest = new AdRequest.Builder().build();
        adViewHeader.loadAd(adRequest);
        adViewFooter.loadAd(adRequest);
    }

    // Manage AdView lifecycle
    @Override
    protected void onPause() {
        if (adViewHeader != null) adViewHeader.pause();
        if (adViewFooter != null) adViewFooter.pause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adViewHeader != null) adViewHeader.resume();
        if (adViewFooter != null) adViewFooter.resume();
    }

    @Override
    protected void onDestroy() {
        if (adViewHeader != null) adViewHeader.destroy();
        if (adViewFooter != null) adViewFooter.destroy();
        super.onDestroy();
    }
}
