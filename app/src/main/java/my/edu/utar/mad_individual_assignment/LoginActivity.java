package my.edu.utar.mad_individual_assignment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "AppPrefs";
    private static final String KEY_PIN    = "VaultPin";
    private static final int    PIN_LENGTH = 4;

    // UI Elements
    private View dot1, dot2, dot3, dot4;
    private TextView tvTitle, tvSubtitle; // Removed tvStep

    // Variables to track PIN
    private final StringBuilder enteredPin = new StringBuilder();
    private String savedPin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Hide the top action bar to make it look clean
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_login);

        // 1. Link the Views from the XML
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);
        dot4 = findViewById(R.id.dot4);
        tvTitle = findViewById(R.id.tvTitle);
        tvSubtitle = findViewById(R.id.tvSubtitle);

        // 2. Check if a PIN already exists in the system
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        savedPin = prefs.getString(KEY_PIN, null);

        // 3. Update Text based on whether the user is registering or logging in
        if (savedPin == null) {
            tvTitle.setText("Create PIN");
            tvSubtitle.setText("Set a 4-digit PIN for your vault");
            // Removed tvStep references
        } else {
            tvTitle.setText("C1ick");
            tvSubtitle.setText("Enter your PIN to continue");
            // Removed tvStep references
        }

        refreshDots();

        // 4. Link the Numpad Buttons (0-9)
        int[] btnIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int i = 0; i < btnIds.length; i++) {
            final int digit = i; // Capture the digit
            findViewById(btnIds[i]).setOnClickListener(v -> onDigitPressed(String.valueOf(digit)));
        }

        // Link the Backspace Button
        findViewById(R.id.btnBackspace).setOnClickListener(v -> onBackspacePressed());
    }

    private void onDigitPressed(String digit) {
        if (enteredPin.length() < PIN_LENGTH) {
            enteredPin.append(digit);
            refreshDots();

            // When exactly 4 digits are entered, process it
            if (enteredPin.length() == PIN_LENGTH) {
                processPin();
            }
        }
    }

    private void onBackspacePressed() {
        if (enteredPin.length() > 0) {
            enteredPin.deleteCharAt(enteredPin.length() - 1);
            refreshDots();
        }
    }

    private void processPin() {
        if (savedPin == null) {
            // MODE: SETUP NEW PIN
            SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            prefs.edit().putString(KEY_PIN, enteredPin.toString()).apply();

            Toast.makeText(this, "PIN Set Successfully!", Toast.LENGTH_SHORT).show();
            launchMain();
        } else {
            // MODE: LOGIN VERIFICATION
            if (enteredPin.toString().equals(savedPin)) {
                Toast.makeText(this, "Unlocked!", Toast.LENGTH_SHORT).show();
                launchMain();
            } else {
                Toast.makeText(this, "Wrong PIN. Try again.", Toast.LENGTH_SHORT).show();
                enteredPin.setLength(0); // Clear entered PIN for retry
                refreshDots();
            }
        }
    }

    // Handles the UI animation of the PIN dots (Hollow vs Filled)
    private void refreshDots() {
        View[] dots = { dot1, dot2, dot3, dot4 };
        for (int i = 0; i < dots.length; i++) {
            GradientDrawable circle = new GradientDrawable();
            circle.setShape(GradientDrawable.OVAL);

            if (i < enteredPin.length()) {
                // Filled Blue Dot (For entered numbers)
                circle.setColor(0xFF2575FC);
                circle.setStroke(0, 0);
            } else {
                // Hollow Blue Ring (For empty slots)
                circle.setColor(0x00000000);
                circle.setStroke(5, 0xFF2575FC);
            }
            dots[i].setBackground(circle);
        }
    }

    private void launchMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish(); // Removes LoginActivity from the stack so back button doesn't return here
    }
}