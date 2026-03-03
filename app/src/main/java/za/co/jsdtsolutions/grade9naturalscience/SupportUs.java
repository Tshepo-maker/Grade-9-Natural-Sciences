package za.co.jsdtsolutions.grade9naturalscience;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;

import java.util.ArrayList;
import java.util.List;

public class SupportUs extends AppCompatActivity implements PurchasesUpdatedListener {

    private BillingClient billingClient;
    private ProductDetails bronzeProduct, silverProduct, goldProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support_us);

        // Initialize buttons
        Button bronzeButton = findViewById(R.id.button_bronze);
        Button silverButton = findViewById(R.id.button_silver);
        Button goldButton = findViewById(R.id.button_gold);
        ImageView facebookIcon = findViewById(R.id.facebook_icon);
        ImageView tiktokIcon = findViewById(R.id.tiktok_icon);

        // Set click listeners for the buttons
        bronzeButton.setOnClickListener(v -> purchaseProduct(bronzeProduct, "bronze"));
        silverButton.setOnClickListener(v -> purchaseProduct(silverProduct, "silver"));
        goldButton.setOnClickListener(v -> purchaseProduct(goldProduct, "gold"));

        // Set click listeners for social media icons
        facebookIcon.setOnClickListener(this::openFacebook);
        tiktokIcon.setOnClickListener(this::openTikTok);

        // Set up BillingClient
        billingClient = BillingClient.newBuilder(this)
                .setListener(this)
                .enablePendingPurchases()
                .build();

        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingServiceDisconnected() {
                // Try to reconnect to billing service
            }

            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    queryProductDetails();
                }
            }
        });
    }

    // Query available products in the Play Store
    private void queryProductDetails() {
        List<QueryProductDetailsParams.Product> productList = new ArrayList<>();
        productList.add(QueryProductDetailsParams.Product.newBuilder()
                .setProductId("bronze_coupon")
                .setProductType(BillingClient.ProductType.INAPP)
                .build());
        productList.add(QueryProductDetailsParams.Product.newBuilder()
                .setProductId("silver_coupon")
                .setProductType(BillingClient.ProductType.INAPP)
                .build());
        productList.add(QueryProductDetailsParams.Product.newBuilder()
                .setProductId("gold_coupon")
                .setProductType(BillingClient.ProductType.INAPP)
                .build());

        QueryProductDetailsParams params = QueryProductDetailsParams.newBuilder()
                .setProductList(productList)
                .build();

        billingClient.queryProductDetailsAsync(params, new ProductDetailsResponseListener() {
            @Override
            public void onProductDetailsResponse(@NonNull BillingResult billingResult, @NonNull List<ProductDetails> productDetailsList) {
                for (ProductDetails product : productDetailsList) {
                    switch (product.getProductId()) {
                        case "bronze_coupon":
                            bronzeProduct = product;
                            break;
                        case "silver_coupon":
                            silverProduct = product;
                            break;
                        case "gold_coupon":
                            goldProduct = product;
                            break;
                    }
                }
            }
        });
    }

    // Initiate the purchase flow
    private void purchaseProduct(ProductDetails productDetails, String couponType) {
        if (productDetails != null) {
            List<BillingFlowParams.ProductDetailsParams> productDetailsParamsList = new ArrayList<>();
            productDetailsParamsList.add(
                    BillingFlowParams.ProductDetailsParams.newBuilder()
                            .setProductDetails(productDetails)
                            .build()
            );

            BillingFlowParams billingFlowParams = BillingFlowParams.newBuilder()
                    .setProductDetailsParamsList(productDetailsParamsList)
                    .build();

            billingClient.launchBillingFlow(this, billingFlowParams);

            // Save the type of coupon purchased (bronze, silver, or gold) to SharedPreferences
            saveCouponType(couponType);
        } else {
            Toast.makeText(this, "Product not available", Toast.LENGTH_SHORT).show();
        }
    }

    // Save the coupon type in SharedPreferences
    private void saveCouponType(String couponType) {
        SharedPreferences preferences = getSharedPreferences("PurchasePrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("coupon_type", couponType);
        editor.apply();
    }

    // Handle the result of the purchase
    @Override
    public void onPurchasesUpdated(@NonNull BillingResult billingResult, @Nullable List<Purchase> purchases) {
        if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK && purchases != null) {
            for (Purchase purchase : purchases) {
                handlePurchase(purchase);
            }
        } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.USER_CANCELED) {
            Toast.makeText(this, "Purchase canceled", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error: " + billingResult.getDebugMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Handle the successful purchase
    private void handlePurchase(Purchase purchase) {
        if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
            AcknowledgePurchaseParams acknowledgeParams = AcknowledgePurchaseParams.newBuilder()
                    .setPurchaseToken(purchase.getPurchaseToken())
                    .build();
            billingClient.acknowledgePurchase(acknowledgeParams, billingResult -> {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    Toast.makeText(this, "Purchase successful!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    // Function to open TikTok
    private void openTikTok(View view) {
        String tiktokUrl = "https://www.tiktok.com/@jsdt_solutions?_t=8qtvLYKFIYw&_r=1"; // Replace with your TikTok profile URL if available
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(tiktokUrl));
        intent.setPackage("com.zhiliaoapp.musically");
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // If TikTok app is not installed, open in browser
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(tiktokUrl)));
        }
    }

    // Function to open X (Twitter)
    // Function to open Facebook
    private void openFacebook(View view) {
        String facebookUrl = "https://www.facebook.com/SoundSolutionsTutors"; // Replace with your Facebook profile URL if available
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(facebookUrl));
        intent.setPackage("com.facebook.katana"); // Facebook app package name
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // If Facebook app is not installed, open in browser
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(facebookUrl)));
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (billingClient != null) {
            billingClient.endConnection();
        }
    }
}
