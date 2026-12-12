package com.example.indproject;

import android.os.Bundle;
import android.view.ViewGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.example.indproject.databinding.ActivityAuthorBinding;

public class AuthorActivity extends AppCompatActivity {

    private ActivityAuthorBinding _binding = null;

    private ActivityAuthorBinding getBinding() {
        if (_binding == null) {
            throw new IllegalStateException("Binding for ActivityAuthorBinding must not be null");
        }
        return _binding;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityAuthorBinding.inflate(getLayoutInflater());
        setContentView(getBinding().getRoot());

        applyWindowInsets();

        ActivityAuthorBinding binding = getBinding();
        binding.btnBack.setOnClickListener(view -> finish());
    }

    private void applyWindowInsets() {
        ActivityAuthorBinding binding = getBinding();
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (controller != null) {
            controller.setAppearanceLightStatusBars(false);
        }

        final int contentInitialBottom = binding.layoutAuthorContainer.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (view, windowInsets) -> {
            Insets systemBars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());

            ViewGroup.LayoutParams statusParams = binding.viewStatusBar.getLayoutParams();
            statusParams.height = systemBars.top;
            binding.viewStatusBar.setLayoutParams(statusParams);

            binding.layoutAuthorContainer.setPadding(
                    binding.layoutAuthorContainer.getPaddingLeft(),
                    binding.layoutAuthorContainer.getPaddingTop(),
                    binding.layoutAuthorContainer.getPaddingRight(),
                    contentInitialBottom + systemBars.bottom
            );

            return windowInsets;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        _binding = null;
    }
}