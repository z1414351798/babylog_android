package com.z.babylog.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.z.babylog.R;
import com.z.babylog.adapter.RecordAdapter;
import com.z.babylog.fragment.AlbumFragment;
import com.z.babylog.fragment.HomeFragment;
import com.z.babylog.viewModel.RecordViewModel;


public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, new HomeFragment())
                .commit();

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if(item.getItemId() == R.id.menu_home){

                fragment = new HomeFragment();

            } else if(item.getItemId() == R.id.menu_add){

                startActivity(new Intent(this, AddRecordActivity.class));
                return true;

            } else if(item.getItemId() == R.id.menu_album){

                fragment = new AlbumFragment();
            }

            if(fragment != null){

                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.container, fragment)
                        .commit();
            }

            return true;
        });
    }
}