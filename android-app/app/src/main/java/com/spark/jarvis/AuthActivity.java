package com.spark.jarvis;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * Authentication Activity for SPARK Jarvis
 * Handles passkey verification
 */
public class AuthActivity extends AppCompatActivity {
    
    private static final String CORRECT_PASSKEY = "SPARK@02";
    private static final int MAX_ATTEMPTS = 3;
    
    private TextInputEditText passkeyEditText;
    private MaterialButton authenticateButton;
    private MaterialButton cancelButton;
    
    private int attemptCount = 0;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        
        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        
        initializeViews();
        setupEventHandlers();
    }
    
    private void initializeViews() {
        passkeyEditText = findViewById(R.id.passkeyEditText);
        authenticateButton = findViewById(R.id.authenticateButton);
        cancelButton = findViewById(R.id.cancelButton);
    }
    
    private void setupEventHandlers() {
        authenticateButton.setOnClickListener(v -> attemptAuthentication());
        cancelButton.setOnClickListener(v -> finish());
        
        // Handle enter key
        passkeyEditText.setOnEditorActionListener((v, actionId, event) -> {
            attemptAuthentication();
            return true;
        });
    }
    
    private void attemptAuthentication() {
        String enteredPasskey = passkeyEditText.getText().toString().trim();
        
        if (enteredPasskey.equals(CORRECT_PASSKEY)) {
            // Authentication successful
            Toast.makeText(this, "Authentication successful", Toast.LENGTH_SHORT).show();
            
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
            
        } else {
            // Authentication failed
            attemptCount++;
            
            if (attemptCount >= MAX_ATTEMPTS) {
                Toast.makeText(this, getString(R.string.access_denied), Toast.LENGTH_LONG).show();
                finish();
            } else {
                String message = getString(R.string.auth_failed) + 
                    " Attempt " + attemptCount + " of " + MAX_ATTEMPTS;
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                passkeyEditText.setText("");
                passkeyEditText.setError("Incorrect passkey");
            }
        }
    }
    
    @Override
    public void onBackPressed() {
        // Prevent going back from auth screen
        finish();
    }
} 