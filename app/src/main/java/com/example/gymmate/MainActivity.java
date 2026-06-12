package com.example.gymmate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.gymmate.fragments.ProgressFragment;
import com.example.gymmate.fragments.TipsFragment;
import com.example.gymmate.fragments.WorkoutFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Find BottomNavigationView in XML
        bottomNav = findViewById(R.id.bottom_navigation);

        //Show WorkoutFragment by default
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new WorkoutFragment())
                    .commit();
        }

        //Handle menu-item clicks via if/else instead of switch
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.nav_workout) {
                selectedFragment = new WorkoutFragment();
            }
            else if (id == R.id.nav_tips) {
                selectedFragment = new TipsFragment();
            }
            else if (id == R.id.nav_progress) {
                selectedFragment = new ProgressFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });
    }
}
