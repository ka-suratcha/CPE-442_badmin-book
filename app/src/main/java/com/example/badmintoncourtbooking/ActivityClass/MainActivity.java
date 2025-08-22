package com.example.badmintoncourtbooking.ActivityClass;

import android.content.res.TypedArray;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.badmintoncourtbooking.EncapsulationClass.ListCourt;
import com.example.badmintoncourtbooking.AdapterClass.ListCourtAdapter;
import com.example.badmintoncourtbooking.OptionsMenu;
import com.example.badmintoncourtbooking.R;

import java.util.ArrayList;

public class MainActivity extends OptionsMenu {

    private final ArrayList<ListCourt> mCourtData = new ArrayList<>();
    private RecyclerView mRecyclerView;
    private ListCourtAdapter mAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeCard();

        mRecyclerView = findViewById(R.id.listRecyclerView);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mAdapter = new ListCourtAdapter(this, mCourtData);
        mRecyclerView.setAdapter(mAdapter);
    }

    private void initializeCard() {
        TypedArray mLogoImage = getResources().obtainTypedArray(R.array.logo_images);
        TypedArray mColor = getResources().obtainTypedArray(R.array.color_list);
        String[] mCourtName = getResources().getStringArray(R.array.court_name);
        String[] mAddressInfo = getResources().getStringArray(R.array.address_info);
        String[] mDetail = getResources().getStringArray(R.array.court_details);

        mCourtData.clear();
        for (int i = 0; i < mAddressInfo.length; i++) {
            mCourtData.add(new ListCourt(mLogoImage.getResourceId(i, 0), mCourtName[i], mAddressInfo[i], mDetail[i], mColor.getColor(i, 0)));
        }
        mLogoImage.recycle();
        mColor.recycle();
    }
}