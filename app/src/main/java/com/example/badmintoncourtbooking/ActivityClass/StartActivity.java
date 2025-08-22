package com.example.badmintoncourtbooking.ActivityClass;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import de.hdodenhof.circleimageview.CircleImageView;

import com.daimajia.androidanimations.library.Techniques;
import com.daimajia.androidanimations.library.YoYo;
import com.example.badmintoncourtbooking.R;

public class StartActivity extends AppCompatActivity {

    private Animation mImageAni, mTitleAni;
    private CircleImageView mImage;
    private TextView mTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);
/*        View decorView = getWindow().getDecorView();      (Multiple Line)
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions); */

        // Hide both the navigation bar and the status bar. (One Line)
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN);

        //Animations
        mImageAni = AnimationUtils.loadAnimation(this, R.anim.picture_animation);
        mTitleAni = AnimationUtils.loadAnimation(this, R.anim.title_animation);

        //Element Views
        mImage = findViewById(R.id.logo);
        mTitle = findViewById(R.id.title_logo);

        //Set Animations to Element Views
        mImage.setAnimation(mImageAni);
        mTitle.setAnimation(mTitleAni);
        mTitleAni.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                YoYo.with(Techniques.Shake)
                        .duration(500)
                        .repeat(1)
                        .playOn(mTitle);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(StartActivity.this, LoginActivity.class);
                ActivityOptions options = ActivityOptions.makeSceneTransitionAnimation(StartActivity.this, mImage, "logo");
                startActivity(intent, options.toBundle());
                finish();
            }
        }, 2000);

    }
}