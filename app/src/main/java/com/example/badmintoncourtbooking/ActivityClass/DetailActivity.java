package com.example.badmintoncourtbooking.ActivityClass;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.badmintoncourtbooking.OptionsMenu;
import com.example.badmintoncourtbooking.R;

public class DetailActivity extends OptionsMenu {

    private ImageView mLogoImage;
    private TextView mAddressInfo, mDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        mLogoImage = findViewById(R.id.logoImageDetail);
        mAddressInfo = findViewById(R.id.addressDetail);
        mDetail = findViewById(R.id.detail);

        mLogoImage.setImageResource(getIntent().getIntExtra("logo_image", 0));
        mAddressInfo.setText(getIntent().getStringExtra("address_info"));
        mDetail.setText(getIntent().getStringExtra("detail"));
        mAddressInfo.setTextColor(getIntent().getIntExtra("color", 0));
    }

    public void launchCourt(View view) {
        startActivity(new Intent(this, CourtActivity.class));
    }

}