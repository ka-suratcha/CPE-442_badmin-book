package com.example.badmintoncourtbooking.ActivityClass;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.example.badmintoncourtbooking.AdapterClass.CourtAdapter;
import com.example.badmintoncourtbooking.OptionsMenu;
import com.example.badmintoncourtbooking.R;
import com.example.badmintoncourtbooking.SharedPreference;

import java.util.ArrayList;

public class CourtActivity extends OptionsMenu {

    private static final String LOG_TAG = CourtActivity.class.getSimpleName();
    private static final String COURT_NAME = "court_name";
    private static final Integer MAX_NUM = 999;
    private final ArrayList<String> mCourtData = new ArrayList<>();
    private RecyclerView mRecyclerView;
    private CourtAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_court);

        addCourtNumber();

        mRecyclerView = findViewById(R.id.courtRecyclerView);
        mRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        mAdapter = new CourtAdapter(this, mCourtData);
        mRecyclerView.setAdapter(mAdapter);
    }

    private void addCourtNumber() {
        SharedPreference preference = new SharedPreference();
        String mLocation = preference.getStr(this, COURT_NAME);
        String[] mCourtName = getResources().getStringArray(R.array.court_name);
        String[] mCourtNum = getResources().getStringArray(R.array.court_details);

        for (int i = 0; i < mCourtNum.length; i++) {
            for (int j = 0; j < MAX_NUM; j++) {
                String mCourt = "Number of courts: " + j + " courts";
                if (mCourtName[i].contains(mLocation) && mCourtNum[i].contains(mCourt)) {
                    displayLog(mLocation + " : " + mCourt);
                    for (int k = 0; k < j; k++)
                        mCourtData.add("Court " + (k + 1));
                }
            }
        }
    }

    private void displayToast(String message) {
        Toast.makeText(this, message + "", Toast.LENGTH_SHORT).show();
    }

    private void displayLog(String message) {
        Log.d(LOG_TAG, message + "");
    }
}