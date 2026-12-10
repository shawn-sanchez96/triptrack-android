package com.shawn.vacationscheduler.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.shawn.vacationscheduler.R;
import com.shawn.vacationscheduler.entities.Excursion;

import java.util.List;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {

    private List<Excursion> excursions;

    public interface OnExcursionClickListener {
        void onExcursionClick(Excursion excursion);
    }

    private OnExcursionClickListener listener;

    public ExcursionAdapter(
            List<Excursion> excursions,
            OnExcursionClickListener listener
    ) {
        this.excursions = excursions;
        this.listener = listener;
    }

    public static class ExcursionViewHolder extends RecyclerView.ViewHolder {

        TextView excursionTitleTextView;
        TextView excursionDateTextView;

        public ExcursionViewHolder(@NonNull View itemView) {
            super(itemView);

            excursionTitleTextView = itemView.findViewById(R.id.excursionTitleTextView);
            excursionDateTextView = itemView.findViewById(R.id.excursionDateTextView);
        }

    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.excursion_list_item, parent, false);

        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {

        Excursion currentExcursion = excursions.get(position);

        holder.excursionTitleTextView.setText(currentExcursion.getTitle());
        holder.excursionDateTextView.setText(currentExcursion.getDate());

        holder.itemView.setOnClickListener(v -> {
            listener.onExcursionClick(currentExcursion);
        });
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

}
