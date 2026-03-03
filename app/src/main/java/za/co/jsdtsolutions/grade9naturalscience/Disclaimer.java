package za.co.jsdtsolutions.grade9naturalscience;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Disclaimer extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disclaimer);

        Button acceptButton = findViewById(R.id.btn_accept);
        Button declineButton = findViewById(R.id.btn_decline);

        acceptButton.setOnClickListener(v -> handleAcceptance());
        declineButton.setOnClickListener(v -> handleDecline());
    }

    private void handleAcceptance() {
        // Save acceptance in SharedPreferences
        SharedPreferences preferences = getSharedPreferences("DisclaimerPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean("isAccepted", true);
        editor.apply();

        // Show a confirmation message
        Toast.makeText(this, "Thank you for accepting the disclaimer!", Toast.LENGTH_SHORT).show();

        // Navigate to MainActivity
        Intent intent = new Intent(Disclaimer.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private void handleDecline() {
        // Show a confirmation dialog before exiting
        new AlertDialog.Builder(this)
                .setTitle("Decline Disclaimer")
                .setMessage("You must accept the disclaimer to use this app. Do you want to exit?")
                .setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .setCancelable(false)
                .show();
    }
}
