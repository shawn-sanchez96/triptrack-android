package com.shawn.vacationscheduler.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.shawn.vacationscheduler.R;
import com.shawn.vacationscheduler.entities.Vacation;

import java.util.List;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {

    public interface OnVacationClickListener {
        void onVacationClick(Vacation vacation);
    }

    public void setVacations(List<Vacation> vacations) {
        this.vacations = vacations;
        notifyDataSetChanged();
    }

    private List<Vacation> vacations;
    private OnVacationClickListener listener;

    public VacationAdapter(List<Vacation> vacations, OnVacationClickListener listener) {
        this.vacations = vacations;
        this.listener = listener;
    }

    @Override
    public int getItemCount() {
        return vacations.size();
    }

    @Override
    public void onBindViewHolder(VacationViewHolder holder, int position) {

        Vacation vacation = vacations.get(position);

        holder.titleTextView.setText(vacation.getTitle());
        holder.hotelTextView.setText(vacation.getHotel());
        holder.datesTextView.setText(vacation.getStartDate() + " - " + vacation.getEndDate());
        holder.itemView.setOnClickListener(v -> {
            listener.onVacationClick(vacation);
        });
    }

    @Override
    public VacationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.vacation_list_item, parent, false);

        return new VacationViewHolder(view);
    }

    public static class VacationViewHolder extends RecyclerView.ViewHolder {

        private final TextView titleTextView;
        private final TextView hotelTextView;
        private final TextView datesTextView;

        public VacationViewHolder(View itemView) {
            super(itemView);

            titleTextView = itemView.findViewById(R.id.vacationTitleTextView);
            hotelTextView = itemView.findViewById(R.id.vacationHotelTextView);
            datesTextView = itemView.findViewById(R.id.vacationDatesTextView);

        }

    }

}

