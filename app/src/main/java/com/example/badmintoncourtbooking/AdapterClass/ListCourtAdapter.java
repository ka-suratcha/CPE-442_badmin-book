package com.example.badmintoncourtbooking.AdapterClass;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.badmintoncourtbooking.ActivityClass.DetailActivity;
import com.example.badmintoncourtbooking.EncapsulationClass.ListCourt;
import com.example.badmintoncourtbooking.R;
import com.example.badmintoncourtbooking.SharedPreference;

import java.util.ArrayList;

public class ListCourtAdapter extends RecyclerView.Adapter<ListCourtAdapter.ListCourtViewHolder> {

    private static final String COURT_NAME = "court_name";
    private final ArrayList<ListCourt> mCourtData;
    private final Context mContext;

    public ListCourtAdapter(Context context, ArrayList<ListCourt> courtData) {
        this.mContext = context;
        this.mCourtData = courtData;
    }

    @NonNull
    @Override
    public ListCourtAdapter.ListCourtViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ListCourtViewHolder(LayoutInflater.from(mContext).inflate(R.layout.list_court_card_view, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ListCourtViewHolder holder, int position) {
        ListCourt currentCourt = mCourtData.get(position);
        holder.bindTo(currentCourt);
    }

    @Override
    public int getItemCount() {
        return mCourtData.size();
    }

    class ListCourtViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private final ImageView mLogoImage;
        private final TextView mAddressInfo;

        public ListCourtViewHolder(View itemView) {
            super(itemView);
            mLogoImage = itemView.findViewById(R.id.logoImage);
            mAddressInfo = itemView.findViewById(R.id.addressInfo);
            itemView.setOnClickListener(this);
        }

        public void bindTo(ListCourt currentCourt) {
            mLogoImage.setImageResource(currentCourt.getImageResource());
            mAddressInfo.setText(currentCourt.getAddressInfo());
            mAddressInfo.setTextColor(currentCourt.getColor());
        }

        @Override
        public void onClick(View view) {
            ListCourt currentCourt = mCourtData.get(getAdapterPosition());
            Intent intent = new Intent(mContext, DetailActivity.class);
            intent.putExtra("logo_image", currentCourt.getImageResource());
            intent.putExtra("address_info", currentCourt.getAddressInfo());
            intent.putExtra("detail", currentCourt.getDetail());
            intent.putExtra("color", currentCourt.getColor());
            SharedPreference preference = new SharedPreference();
            preference.setStr(mContext, COURT_NAME, currentCourt.getCourtName());
            Pair[] pair = new Pair[2];
            pair[0] = new Pair<View, String>(mLogoImage, "logo");
            pair[1] = new Pair<View, String>(mAddressInfo, "address");
            ActivityOptions options = ActivityOptions.makeSceneTransitionAnimation((Activity) mContext, pair);
            mContext.startActivity(intent, options.toBundle());
        }
    }
}



