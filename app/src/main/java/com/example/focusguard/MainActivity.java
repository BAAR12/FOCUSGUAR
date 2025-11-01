package com.example.focusguard;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.content.Context; // Added: Ensures Context is available for adapter
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.focusguard.databinding.ActivityMainBinding; // CRITICAL IMPORT

public class MainActivity extends AppCompatActivity {

    // Declare the binding variable
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // NOTE: We no longer call installSplashScreen here because it's handled in SplashActivity.
        super.onCreate(savedInstanceState);

        // 1. Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());

        // 2. Set the content view to the root of the binding
        setContentView(binding.getRoot());

        // 3. Apply window insets listener to the root view (which now has the ID 'main')
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 4. Setup the dropdown menu
        setupLoginAsDropdown();

        // 5. Setup basic button listeners (prevents null errors if buttons are clicked)
        setupListeners();
    }

    /**
     * Sets up the ArrayAdapter for the "Login as" Exposed Dropdown Menu.
     */
    private void setupLoginAsDropdown() {
        // Get the options from arrays.xml
        String[] loginOptions = getResources().getStringArray(R.array.login_as_options);

        // Create an adapter using a simple layout
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                loginOptions
        );

        // Set the adapter on the AutoCompleteTextView within the binding
        // Note: The ID in XML is loginAsAutoComplete
        binding.loginAsAutoComplete.setAdapter(adapter);

        // Set a default selection
        if (loginOptions.length > 0) {
            // Setting the text programmatically without filtering
            binding.loginAsAutoComplete.setText(loginOptions[0], false);
        }
    }

    /**
     * Placeholder listeners to confirm the views are clickable.
     */
    private void setupListeners() {
        // Example listener for the login button
        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // In a real app, you would add login logic here
                System.out.println("Login button clicked!");
            }
        });

        // Example listener for the register button
        binding.registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // In a real app, you would navigate to the registration screen here
                System.out.println("Register button clicked!");
            }
        });
    }
}
