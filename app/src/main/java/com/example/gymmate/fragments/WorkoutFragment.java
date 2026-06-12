package com.example.gymmate.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gymmate.R;
import com.example.gymmate.WorkoutDetailActivity;
import com.example.gymmate.adapters.WorkoutAdapter;
import java.util.Arrays;
import java.util.List;

//Displays a RecyclerView of workout names.
public class WorkoutFragment extends Fragment implements WorkoutAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private WorkoutAdapter adapter;
    private List<String> workoutList = Arrays.asList(
            "Push Ups", "Squats", "Lunges", "Plank", "Burpees", "Bench Press"
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_workout, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewWorkouts);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new WorkoutAdapter(workoutList, this);
        recyclerView.setAdapter(adapter);

        return view;
    }

    //Called when user taps a workout item
    @Override
    public void onItemClick(String workoutName) {
        Intent intent = new Intent(getActivity(), WorkoutDetailActivity.class);
        intent.putExtra("WORKOUT_NAME", workoutName);
        startActivity(intent);
    }
}
