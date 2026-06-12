package com.example.gymmate.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gymmate.DatabaseHelper;
import com.example.gymmate.ProgressItem;
import com.example.gymmate.R;
import com.example.gymmate.adapters.ProgressAdapter;
import java.util.List;

//Displays user's saved progress from SQLite in a RecyclerView.
public class ProgressFragment extends Fragment {

    private RecyclerView recyclerView;
    private ProgressAdapter adapter;
    private DatabaseHelper dbHelper;

    public ProgressFragment() { /* Required empty constructor */ }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_progress, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewProgress);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        dbHelper = new DatabaseHelper(getContext());
        List<ProgressItem> progressList = dbHelper.getAllProgress();

        adapter = new ProgressAdapter(progressList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
