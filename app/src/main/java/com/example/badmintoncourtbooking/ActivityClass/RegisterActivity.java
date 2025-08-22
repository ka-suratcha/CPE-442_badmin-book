package com.example.badmintoncourtbooking.ActivityClass;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.badmintoncourtbooking.EncapsulationClass.UserRegister;
import com.example.badmintoncourtbooking.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class RegisterActivity extends AppCompatActivity {

    private static final String LOG_TAG = RegisterActivity.class.getSimpleName();
    private EditText mEmail, mUsername, mPassword, mConfirmPass, mPhone;
    private ProgressBar mProgressBar;
    private FirebaseFirestore mFireStore;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        // Hide both the navigation bar and the status bar.
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN);

        // Initialize Firebase Firestore and Firebase Auth
        mFireStore = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // Initialize Views
        mEmail = findViewById(R.id.inputEmail);
        mUsername = findViewById(R.id.inputUsername);
        mPassword = findViewById(R.id.inputPassword);
        mConfirmPass = findViewById(R.id.inputConfirmPassword);
        mPhone = findViewById(R.id.inputPhone);
        mProgressBar = findViewById(R.id.progressBar);

        setFocusEditText();
    }

    private void displayToast(String message) {
        Toast.makeText(this, message + "", Toast.LENGTH_SHORT).show();
    }

    private void displayLog(String message) {
        Log.d(LOG_TAG, message + "");
    }

    public void launchMain(View view) {
        String mGetEmail = mEmail.getText().toString().trim();
        String mGetUsername = mUsername.getText().toString().trim();
        String mGetPassword = mPassword.getText().toString().trim();
        String mGetConfirmPass = mConfirmPass.getText().toString().trim();
        String mGetPhone = mPhone.getText().toString().trim();
        String mEmailPattern = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";

        if (mGetEmail.isEmpty() || mGetUsername.isEmpty() || mGetPassword.isEmpty() || mGetConfirmPass.isEmpty() || mGetPhone.isEmpty())
            displayToast("Can't empty!");
        else if (!mGetEmail.matches(mEmailPattern))
            displayToast("Invalid email address!");
        else if (mGetPassword.length() < 6)
            displayToast("Password to short!");
        else if (!mGetPassword.equals(mGetConfirmPass))
            displayToast("Passwords aren't the same!");
        else if (mGetPhone.length() > 10)
            displayToast("Maximum of phone number is ten!");
        else {
            registerUser(mGetEmail, mGetUsername, mGetPassword, mGetPhone);
            mProgressBar.setVisibility(View.VISIBLE);
        }
    }

    private void registerUser(String email, String username, String password, String phone) {
        UserRegister user = new UserRegister(email, username, password, phone);
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        mProgressBar.setVisibility(View.INVISIBLE);
                        if (task.isSuccessful()) {
                            // Sign in success, add data into Firestore and display a message
                            FirebaseUser mCurrentUser = mAuth.getCurrentUser();
                            mFireStore.collection("users").document(mCurrentUser.getUid()).set(user);
                            displayToast("Successful Registration!");
                            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                            finish();
                        }
                         else {
                            // If sign in fails, display a message.
                            displayToast("Email is already exist.");
                            displayLog(String.valueOf(task.getException()));
                        }
                    }
                });
    }

    public void launchLogin(View view) {
        onBackPressed();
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
        mUsername.setOnFocusChangeListener(new View.OnFocusChangeListener() {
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
        mConfirmPass.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus)
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        });
        mPhone.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus)
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
            }
        });
    }
}