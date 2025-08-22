package com.example.badmintoncourtbooking.AdapterClass;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.badmintoncourtbooking.EncapsulationClass.Booking;
import com.example.badmintoncourtbooking.R;

import java.util.ArrayList;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final ArrayList<Booking> mBookingItem;
    private final OnClickListener OnBookingClick;
    private final Context mContext;

    public interface OnClickListener {      //Member method of BookingAdapter class
        void OnBookingClick(Booking currentBook, int position);
    }

    public BookingAdapter(Context context, ArrayList<Booking> bookingItem, OnClickListener OnBookingClick) {
        this.mContext = context;
        this.mBookingItem = bookingItem;
        this.OnBookingClick = OnBookingClick;
    }

    @NonNull
    @Override
    public BookingAdapter.BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new BookingViewHolder(LayoutInflater.from(mContext)
                .inflate(R.layout.booking_confirm_card_view, parent, false), OnBookingClick);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking currentBook = mBookingItem.get(position);
        holder.bindTo(currentBook);
    }

    @Override
    public int getItemCount() {
        return mBookingItem.size();
    }

    public ArrayList<String> getSelectedItem() {
        ArrayList<String> selectedItem = new ArrayList<>();
        for (Booking booking : mBookingItem)
            if (booking.isSelected()) {
                String allSelectedTime = booking.getDuringTime();
                selectedItem.add(allSelectedTime);
            }
        return selectedItem;
    }

    class BookingViewHolder extends RecyclerView.ViewHolder {

        private final CardView mCardLayout;
        private final ImageView mLogoSelect;
        private final TextView mDuringTime;
        private final OnClickListener OnBookingClick;

        public BookingViewHolder(View itemView, OnClickListener OnBookingClick) {
            super(itemView);
            mCardLayout = itemView.findViewById(R.id.bookingCardView);
            mLogoSelect = itemView.findViewById(R.id.logoSelect);
            mDuringTime = itemView.findViewById(R.id.duringTime);
            this.OnBookingClick = OnBookingClick;
        }

        public void bindTo(@NonNull Booking currentBook) {
            mDuringTime.setText(currentBook.getDuringTime());
            mCardLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    OnBookingClick.OnBookingClick(currentBook, getAdapterPosition());
                    Drawable getGrayColor = ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.ic_select_confirm_gray, null);
                    Drawable getBlueColor = ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.ic_select_confirm_blue, null);
                    if (currentBook.isSelected()) {
                        currentBook.setSelected(false);
                        mLogoSelect.setImageDrawable(getGrayColor);
                        mCardLayout.setBackgroundResource(R.drawable.booking_select);
                    } else {
                        currentBook.setSelected(true);
                        mLogoSelect.setImageDrawable(getBlueColor);
                        mCardLayout.setBackgroundResource(R.drawable.booking_selected);
                    }
                }
            });
        }
    }
}
