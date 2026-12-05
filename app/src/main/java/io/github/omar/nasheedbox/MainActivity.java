package io.github.omar.nasheedbox;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

import com.google.android.material.button.MaterialButtonToggleGroup;

import io.github.omar.nasheedbox.databinding.ActivityMainBinding;
import io.github.omar.nasheedbox.databinding.FragmentHomeBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private FragmentHomeBinding homeBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        homeBinding = FragmentHomeBinding.inflate(getLayoutInflater());
        setContentView(homeBinding.getRoot());

        // Link SearchBar and SearchView for Material 3 search view behavior
        homeBinding.searchView.setupWithSearchBar(homeBinding.searchBar);

        // Force selection so marquee starts immediately on launch
        homeBinding.txtMixNasheedName.setSelected(true);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.binding = null;
        this.homeBinding = null;
    }
}
