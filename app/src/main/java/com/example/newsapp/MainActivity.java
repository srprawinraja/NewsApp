package com.example.newsapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.newsapp.fragments.ExplorerFragment;
import com.example.newsapp.fragments.HomeFragment;
import com.example.newsapp.fragments.ProfileFragment;
import com.example.newsapp.fragments.SavedFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

       // if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .replace(R.id.fragment_container, HomeFragment.class, null)
                    .commit();
       // }
        bottomNavigationView = findViewById(R.id.navigation);
        bottomNavigationView.setOnItemSelectedListener(
                (item) -> {
                   if(item.getItemId()==R.id.action_home){
                       if (savedInstanceState == null) {
                           getSupportFragmentManager().beginTransaction()
                                   .setReorderingAllowed(true)
                                   .add(R.id.fragment_container, HomeFragment.class, null)
                                   .commit();
                       }
                       return true;
                   } else if(item.getItemId()==R.id.action_explorer){
                       if (savedInstanceState == null) {
                           getSupportFragmentManager().beginTransaction()
                                   .setReorderingAllowed(true)
                                   .replace(R.id.fragment_container, ExplorerFragment.class, null)
                                   .commit();
                       }
                       return true;
                   } else if(item.getItemId()==R.id.action_save){
                       if (savedInstanceState == null) {
                           getSupportFragmentManager().beginTransaction()
                                   .setReorderingAllowed(true)
                                   .replace(R.id.fragment_container, SavedFragment.class, null)
                                   .commit();
                       }
                       return true;
                   } else if(item.getItemId()==R.id.action_profile){
                       if (savedInstanceState == null) {
                           getSupportFragmentManager().beginTransaction()
                                   .setReorderingAllowed(true)
                                   .replace(R.id.fragment_container, ProfileFragment.class, null)
                                   .commit();
                       }
                       return true;
                   }
                    return false;
                }
        );

    }
}