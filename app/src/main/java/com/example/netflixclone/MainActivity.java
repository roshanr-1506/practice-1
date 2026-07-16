package com.example.netflixclone;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView trendingRecycler, popularRecycler;
    MovieAdapter trendingAdapter, popularAdapter;
    ArrayList<Movie> trendingList, popularList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        trendingRecycler = findViewById(R.id.trendingRecycler);
        popularRecycler = findViewById(R.id.popularRecycler);

        trendingRecycler.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        popularRecycler.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        trendingList = new ArrayList<>();
        popularList = new ArrayList<>();

        // Sample Data
        trendingList.add(new Movie("Movie 1", R.drawable.ic_launcher_background));
        trendingList.add(new Movie("Movie 2", R.drawable.ic_launcher_background));
        trendingList.add(new Movie("Movie 3", R.drawable.ic_launcher_background));
        trendingList.add(new Movie("Movie 4", R.drawable.ic_launcher_background));

        popularList.add(new Movie("Popular 1", R.drawable.ic_launcher_background));
        popularList.add(new Movie("Popular 2", R.drawable.ic_launcher_background));
        popularList.add(new Movie("Popular 3", R.drawable.ic_launcher_background));
        popularList.add(new Movie("Popular 4", R.drawable.ic_launcher_background));

        trendingAdapter = new MovieAdapter(this, trendingList);
        popularAdapter = new MovieAdapter(this, popularList);

        trendingRecycler.setAdapter(trendingAdapter);
        popularRecycler.setAdapter(popularAdapter);
    }
}
