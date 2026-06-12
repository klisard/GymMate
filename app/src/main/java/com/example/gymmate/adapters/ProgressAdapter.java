package com.example.gymmate.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gymmate.ProgressItem;
import com.example.gymmate.R;
import java.util.List;

//Adapter for displaying progress items in a RecyclerView.
public class ProgressAdapter extends RecyclerView.Adapter<ProgressAdapter.ProgressViewHolder> {

    private List<ProgressItem> progressList;

    public ProgressAdapter(List<ProgressItem> progressList) {
        this.progressList = progressList;
    }

    @NonNull
    @Override
    public ProgressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_progress, parent, false);
        return new ProgressViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProgressViewHolder holder, int position) {
        ProgressItem item = progressList.get(position);
        holder.tvDate.setText(item.getDate());
        holder.tvWorkout.setText("Workout: " + item.getWorkout());
        holder.tvReps.setText("Reps: " + item.getReps());
    }

    @Override
    public int getItemCount() {
        return progressList.size();
    }

    static class ProgressViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvWorkout, tvReps;

        ProgressViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvProgressDate);
            tvWorkout = itemView.findViewById(R.id.tvProgressWorkout);
            tvReps = itemView.findViewById(R.id.tvProgressReps);
        }
    }
}
