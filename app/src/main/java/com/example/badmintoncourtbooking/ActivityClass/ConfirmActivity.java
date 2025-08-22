package com.example.badmintoncourtbooking.ActivityClass;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.badmintoncourtbooking.AdapterClass.BookingAdapter;
import com.example.badmintoncourtbooking.DialogFragmentClass.DatePickerFragment;
import com.example.badmintoncourtbooking.DialogFragmentClass.TimePickerFragment;
import com.example.badmintoncourtbooking.EncapsulationClass.Booking;
import com.example.badmintoncourtbooking.EncapsulationClass.InfoBook;
import com.example.badmintoncourtbooking.OptionsMenu;
import com.example.badmintoncourtbooking.R;
import com.example.badmintoncourtbooking.SharedPreference;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

public class ConfirmActivity extends OptionsMenu implements BookingAdapter.OnClickListener {

    private static final String LOG_TAG = ConfirmActivity.class.getSimpleName();
    private static final String USERNAME = "username";
    private static final String COURT_NAME = "court_name";
    private static final String COURT_NUMBER = "court_number";
    private final ArrayList<Booking> mBookingData = new ArrayList<>();
    private final Calendar mCalendar = Calendar.getInstance();
    private static final Integer START_TIME = 8;
    private static final Integer END_TIME = 8;
    private static final Integer ITEM = 12;
    private int mRedColor, mBlackColor;
    private final ArrayList<Integer> mPosition = new ArrayList<>();
    private final ArrayList<Drawable> getGreenColor = new ArrayList<>();
    private Button mSelectDate, mSelectTime;
    private TextView mShowResult;
    private ProgressBar mProgressBar;
    private RecyclerView mRecyclerView;
    private BookingAdapter mAdapter;
    private FirebaseFirestore mFireStore;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confrim);

        // Get Color form colors.xml and get drawable
        mRedColor = ContextCompat.getColor(this, R.color.red);
        mBlackColor = ContextCompat.getColor(this, R.color.black);

        // Initialize Firebase Firestore and Firebase Auth
        mFireStore = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // Initialize Views
        mSelectDate = findViewById(R.id.datePickerButton);
//        mSelectTime = findViewById(R.id.timePickerButton);
        mShowResult = findViewById(R.id.showResult);
        mProgressBar = findViewById(R.id.progressBar);

        for (int i = 0; i < ITEM; i++)
            mBookingData.add(new Booking((START_TIME + i) + " AM " + "- " + (END_TIME + i + 1) + " PM"));

        mRecyclerView = findViewById(R.id.bookingRecyclerView);
        mRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        mAdapter = new BookingAdapter(this, mBookingData, this);
        mRecyclerView.setAdapter(mAdapter);
        mSelectDate.setText(getTodayDate());
//        mSelectTime.setText(getCurrentTime());
    }

    public void courtConfirm(View view) {
        int isSelected = mAdapter.getSelectedItem().size();
        String warningMessage = "Please select a time!";
        if (isSelected == 0) {
            mShowResult.setText(warningMessage);
            mShowResult.setTextColor(mRedColor);
        } else {
            addBookingData(isSelected);
            mProgressBar.setVisibility(View.VISIBLE);
        }
    }

    private void addBookingData(int allSelected) {
        FirebaseUser mCurrentUser = mAuth.getCurrentUser();
        SharedPreference preference = new SharedPreference();
        String mUsername = preference.getStr(this, USERNAME);
        String mLocation = preference.getStr(this, COURT_NAME);
        String mCourtNum = preference.getStr(this, COURT_NUMBER);
        String mDate = mSelectDate.getText().toString();
        ArrayList<String> mTime = mAdapter.getSelectedItem();
        String mHour = (allSelected > 1) ? allSelected + " Hours" : allSelected + " Hour";
        String mPrice = checkPrice(allSelected);
        boolean isBook = true;

        InfoBook book = new InfoBook(mUsername, mLocation, mCourtNum, mDate, mTime, mHour, mPrice, isBook);
        mFireStore.collection("booking").document(mCurrentUser.getUid()).set(book).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                mProgressBar.setVisibility(View.INVISIBLE);
                if (task.isSuccessful()) {
                    displayToast("Successfully Booked!");
                    Booking booking = new Booking();
                    ImageView mLogoDrawable = findViewById(R.id.logoSelect);
                    for (int i = 0; i < mAdapter.getSelectedItem().size(); i++) {     // Indexes: 12
                        getGreenColor.add(ResourcesCompat.getDrawable(getResources(), R.drawable.ic_select_confirm_green, null));
                        if (!booking.isSelected()) {
//                            mLogoDrawable.setImageDrawable(getGreenColor.set(i, getGreenColor.get(i)));
//                            mAdapter.notifyItemChanged(mPosition.get(i));
//                            displayLog((getGreenColor.get(i) + " " + Arrays.toString(mPosition.toArray())));
                        }
                    }
                } else {
                    displayToast("Booking Failed!");
                    displayLog(String.valueOf(task.getException()));
                }
            }
        });
    }

    public String checkPrice(int price) {
        // Check Price for each stadium.
        Booking book = new Booking();
        price--;
        if (book.isSelected()) price--;
        else price++;
        return String.format(Locale.getDefault(), "%,d", price * 200) + " Baht";
    }

    @Override
    public void OnBookingClick(@NonNull Booking currentBook, int position) {
        int getSelected = mAdapter.getSelectedItem().size();
        String getAllTotal;
        mPosition.add(position);

        if (currentBook.isSelected()) getSelected--;
        else getSelected++;
        String totalPrice = String.format(Locale.getDefault(), "%,d", getSelected * 200);
        getAllTotal = "Total: " + getSelected + " hours and " + totalPrice + " Baht.";

        if (getSelected <= 0) getAllTotal = "";
        else if (getSelected == 1) getAllTotal = "Total: 1 hour and 200 Baht.";
        mShowResult.setText(getAllTotal);
        mShowResult.setTextColor(mBlackColor);
    }

    public void showDatePicker(View view) {
        DialogFragment dFragment = new DatePickerFragment();
        dFragment.show(getSupportFragmentManager(), getString(R.string.date_picker));
    }

    public void showTimePicker(View view) {
        DialogFragment dFragment = new TimePickerFragment();
        dFragment.show(getSupportFragmentManager(), getString(R.string.time_picker));
    }

    public void processDatePickerResult(int year, int month, int day) {
        String selectDate = formatDateString(month, day, year);
        mSelectDate.setText(selectDate);
    }

    public void processTimePickerResult(int hour, int minute, String am_pm) {
        String selectTime = formatTimeString(hour, minute, am_pm);
        mSelectTime.setText(selectTime);
    }

    private String formatDateString(int month, int day, int year) {
        return (getMonthFormat(month + 1) + " " + day + " " + year);
    }

    private String formatTimeString(int hour, int minute, String am_pm) {
        return (checkDigit(hour) + ":" + checkDigit(minute) + " " + am_pm);
    }

    private String getTodayDate() {
        int year = mCalendar.get(Calendar.YEAR);
        int month = mCalendar.get(Calendar.MONTH);
        int day = mCalendar.get(Calendar.DAY_OF_MONTH);
        return formatDateString(month, day, year);
    }

    private String getCurrentTime() {
        int hour = mCalendar.get(Calendar.HOUR);
        int minute = mCalendar.get(Calendar.MINUTE);
        String am_pm = (mCalendar.get(Calendar.AM_PM) == Calendar.AM) ? "AM" : "PM";
        return formatTimeString(hour, minute, am_pm);
    }

    private String getMonthFormat(int month) {
        String[] arrayMonth = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
        String getMonth = "";
        for (int i = 0; month != i; i++)
            getMonth = arrayMonth[i];
        return getMonth;
    }

    private String checkDigit(int number) {
        return (number <= 9) ? "0" + number : String.valueOf(number);
    }

    private void displayToast(String message) {
        Toast.makeText(this, message + "", Toast.LENGTH_SHORT).show();
    }

    private void displayLog(String message) {
        Log.d(LOG_TAG, message + "");
    }
}