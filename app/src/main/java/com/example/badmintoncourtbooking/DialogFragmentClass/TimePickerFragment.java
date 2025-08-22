package com.example.badmintoncourtbooking.DialogFragmentClass;

import android.app.Dialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.TimePicker;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.example.badmintoncourtbooking.ActivityClass.ConfirmActivity;

import java.util.Calendar;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TimePickerFragment} factory method to
 * create an instance of this fragment.
 */
public class TimePickerFragment extends DialogFragment implements TimePickerDialog.OnTimeSetListener {

    private static final String LOG_TAG = ConfirmActivity.class.getSimpleName();
    private final Calendar mCalendar = Calendar.getInstance();

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        // Use the current time as the default time in the picker.
        int hour = mCalendar.get(Calendar.HOUR);
        int minute = mCalendar.get(Calendar.MINUTE);
        // Create a new instance of DatePickerDialog and disable past time.
        return new TimePickerDialog(getActivity(), TimePickerDialog.THEME_HOLO_LIGHT, this, hour, minute, false);
    }

    @Override
    public void onTimeSet(TimePicker timePicker, int hourOfDay, int minute) {
        displayLog("Before: " + hourOfDay);
        String am_pm = "AM";
        if (hourOfDay >= 12) {
            am_pm = "PM";
            if (hourOfDay >= 13 && hourOfDay < 24)
                hourOfDay -= 12;
        } else if (hourOfDay == 0)
            hourOfDay = 12;
        displayLog("After: " + hourOfDay);
        ConfirmActivity activity = (ConfirmActivity) getActivity();
        activity.processTimePickerResult(hourOfDay, minute, am_pm);
    }

    private void displayLog(String message) {
        Log.d(LOG_TAG, message + "");
    }

}