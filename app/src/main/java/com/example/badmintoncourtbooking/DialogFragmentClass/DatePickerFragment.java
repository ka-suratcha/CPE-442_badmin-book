package com.example.badmintoncourtbooking.DialogFragmentClass;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.example.badmintoncourtbooking.ActivityClass.ConfirmActivity;

import java.util.Calendar;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DatePickerFragment} factory method to
 * create an instance of this fragment.
 */
public class DatePickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        // Use the current date as the default date in the picker.
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);
        // Create a new instance of DatePickerDialog and disable past date.
        DatePickerDialog dPicker = new DatePickerDialog(getActivity(), this, year, month, day);
        dPicker.getDatePicker().setMinDate(System.currentTimeMillis());
        return dPicker;
    }

    @Override
    public void onDateSet(DatePicker datePicker, int year, int month, int dayOfMonth) {
        ConfirmActivity activity = (ConfirmActivity) getActivity();
        activity.processDatePickerResult(year, month, dayOfMonth);
    }
}