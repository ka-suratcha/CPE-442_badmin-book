package com.example.badmintoncourtbooking.ActivityClass;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.badmintoncourtbooking.R;
import com.example.badmintoncourtbooking.SharedPreference;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import de.hdodenhof.circleimageview.CircleImageView;

public class LoginActivity extends AppCompatActivity {

    private static final String LOG_TAG = LoginActivity.class.getSimpleName();
    private static final String USERNAME = "username";
    private CircleImageView mImage;
    private TextView mLogin, mSignup, mAccount;
    private EditText mEmail, mPassword;
    private Button mLaunch;
    private ProgressBar mProgressBar;
    private FirebaseAuth mAuth;
    private FirebaseFirestore mFireStore;
    private FirebaseUser mCurrentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        // Hide both the navigation bar and the status bar.
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN);

        // Initialize Firebase Firestore, Firebase Auth and get current user
        mFireStore = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();
        mCurrentUser = mAuth.getCurrentUser();

        // Initialize Views
        mImage = findViewById(R.id.logo);
        mLogin = findViewById(R.id.text_login);
        mSignup = findViewById(R.id.text_signup);
        mAccount = findViewById(R.id.text_account);
        mEmail = findViewById(R.id.inputEmail);
        mPassword = findViewById(R.id.inputPassword);
        mLaunch = findViewById(R.id.login_button);
        mProgressBar = findViewById(R.id.progressBar);

        setFocusEditText();
    }

    @Override
    protected void onStart() {
        super.onStart();
        updateUI(mCurrentUser);
    }

    private void updateUI(FirebaseUser user) {
        // Check if user is signed in (non-null) and update UI accordingly.
        if (user != null) {
            getUsername(user);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }

    private void getUsername(FirebaseUser user) {
        SharedPreference preference = new SharedPreference();

        mFireStore.collection("users").document(user.getUid()).get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot document = task.getResult();
                            if (document.exists()) {
                                String mUsername = document.getString(USERNAME);
                                preference.setStr(getApplicationContext(), USERNAME, mUsername);
                            } else displayLog(String.valueOf(task.getException()));
                        } else displayLog(String.valueOf(task.getException()));
                    }
                });
    }

    public void displayToast(String message) {
        Toast.makeText(this, message + "", Toast.LENGTH_SHORT).show();
    }

    private void displayLog(String message) {
        Log.d(LOG_TAG, message + "");
    }

    public void launchMain(View view) {
        String mGetEmail = mEmail.getText().toString().trim();
        String mGetPassword = mPassword.getText().toString().trim();
        String mEmailPattern = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";

        if (mGetEmail.isEmpty() && mGetPassword.isEmpty())
            displayToast("Email and Password can't be empty!");
        else if (mGetEmail.isEmpty())
            displayToast("Email can't be empty!");
        else if (mGetPassword.isEmpty())
            displayToast("Password can't be empty!");
        else if (!mGetEmail.matches(mEmailPattern))
            displayToast("Invalid email address!");
        else {
            loginUser(mGetEmail, mGetPassword);
            mProgressBar.setVisibility(View.VISIBLE);
        }
    }

    private void loginUser(String email, String password) {

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        mProgressBar.setVisibility(View.INVISIBLE);
                        if (task.isSuccessful()) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            updateUI(user);
                            displayToast("Successful Login!");
                        } else {
                            displayLog(String.valueOf(task.getException()));
                            displayToast("Your email or password is incorrect!");
                        }
                    }
                });
    }

    public void launchRegister(View view) {
        Intent intent = new Intent(this, RegisterActivity.class);
        Pair[] pair = new Pair[7];
        pair[0] = new Pair<View, String>(mImage, "logo");
        pair[1] = new Pair<View, String>(mLogin, "login_signup");
        pair[2] = new Pair<View, String>(mSignup, "signup_login");
        pair[3] = new Pair<View, String>(mAccount, "account");
        pair[4] = new Pair<View, String>(mEmail, "email");
        pair[5] = new Pair<View, String>(mPassword, "password");
        pair[6] = new Pair<View, String>(mLaunch, "login_sign_button");
        ActivityOptions options = ActivityOptions.makeSceneTransitionAnimation(LoginActivity.this, pair);
        startActivity(intent, options.toBundle());
    }

    private void setFocusEditText() {
        // Access EditText for hide the Keyboard when click any area in layout
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        mEmail.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus)
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        });
        mPassword.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus)
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        });
    }
}