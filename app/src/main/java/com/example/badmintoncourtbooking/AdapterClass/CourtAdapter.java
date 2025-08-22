package com.example.badmintoncourtbooking.AdapterClass;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.badmintoncourtbooking.ActivityClass.ConfirmActivity;
import com.example.badmintoncourtbooking.R;
import com.example.badmintoncourtbooking.SharedPreference;

import java.util.ArrayList;

public class CourtAdapter extends RecyclerView.Adapter<CourtAdapter.CourtViewHolder> {

    private static final String COURT_NUMBER = "court_number";
    private final ArrayList<String> mCourtItem;
    private final Context mContext;
    private String currentCourt;

    public CourtAdapter(Context context, ArrayList<String> courtItem) {
        this.mContext = context;
        this.mCourtItem = courtItem;
    }

    @NonNull
    @Override
    public CourtAdapter.CourtViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new CourtViewHolder(LayoutInflater.from(mContext).inflate(R.layout.booking_court_card_view, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull CourtViewHolder holder, int position) {
        currentCourt = mCourtItem.get(position);
        holder.mNumCourt.setText(currentCourt);
    }

    @Override
    public int getItemCount() {
        return mCourtItem.size();
    }

    class CourtViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private final TextView mNumCourt;

        public CourtViewHolder(View itemView) {
            super(itemView);
            mNumCourt = itemView.findViewById(R.id.numberCourt);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            currentCourt = mCourtItem.get(getAdapterPosition());
            SharedPreference preference = new SharedPreference();
            preference.setStr(mContext, COURT_NUMBER, currentCourt);
            mContext.startActivity(new Intent(mContext, ConfirmActivity.class));
        }
    }
}



