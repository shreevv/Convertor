package com.example.convertor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText amountEditText;
    private TextView resultTextView;
    private Spinner fromSpinner;
    private Spinner toSpinner;
    private Button convertButton;
    private ImageView swapImageView;

    private String[] currencies = {"INR", "USD", "JPY", "EUR"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Checking SharedPreferences for Dark Mode (Concept from your App16)
        SharedPreferences sP = getSharedPreferences("ThemePref", MODE_PRIVATE);
        boolean isDarkMode = sP.getBoolean("isDark", false);
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        amountEditText = findViewById(R.id.amountEditText);
        resultTextView = findViewById(R.id.resultTextView);
        fromSpinner = findViewById(R.id.fromSpinner);
        toSpinner = findViewById(R.id.toSpinner);
        convertButton = findViewById(R.id.convertButton);
        swapImageView = findViewById(R.id.swapImageView);

        // Using Built in Array Adapter (Concept from your App12 ListView)
        ArrayAdapter ad = new ArrayAdapter(this, android.R.layout.simple_list_item_1, currencies);
        fromSpinner.setAdapter(ad);
        toSpinner.setAdapter(ad);

        // Set default selection so they don't both start on INR
        toSpinner.setSelection(1);

        // Convert Button Click Listener
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String amountText = amountEditText.getText().toString();
                
                if (amountText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount = Double.parseDouble(amountText);
                String from = fromSpinner.getSelectedItem().toString();
                String to = toSpinner.getSelectedItem().toString();

                double result = calculateConversion(amount, from, to);
                
                // Displaying result exactly like your App1
                resultTextView.setText("Result: " + result + " " + to);
                Toast.makeText(MainActivity.this, "Converted Successfully", Toast.LENGTH_SHORT).show();
            }
        });

        // Swap Button Click Listener
        swapImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int fromIndex = fromSpinner.getSelectedItemPosition();
                int toIndex = toSpinner.getSelectedItemPosition();
                
                fromSpinner.setSelection(toIndex);
                toSpinner.setSelection(fromIndex);
            }
        });
    }

    // Method to handle the math
    private double calculateConversion(double amount, String from, String to) {
        // First convert the 'from' currency to a base currency (USD)
        double amountInUSD = amount;
        if (from.equals("INR")) amountInUSD = amount / 83.0;
        else if (from.equals("JPY")) amountInUSD = amount / 150.0;
        else if (from.equals("EUR")) amountInUSD = amount / 0.92;

        // Then convert the USD to the 'to' currency
        if (to.equals("USD")) return amountInUSD;
        else if (to.equals("INR")) return amountInUSD * 83.0;
        else if (to.equals("JPY")) return amountInUSD * 150.0;
        else if (to.equals("EUR")) return amountInUSD * 0.92;

        return amount; // Fallback if they are the same
    }

    // Creating the top menu (Exact code structure from your App10)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Handling menu clicks (Exact code structure from your App10)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Opening Settings", Toast.LENGTH_SHORT).show();
            // Explicit Intent (Concept from your App9)
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}