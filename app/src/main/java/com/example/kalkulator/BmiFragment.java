package com.example.kalkulator;


import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class BmiFragment extends Fragment {

    EditText editWeight, editHeight;
    Button btnCalculate;
    TextView textResult;

    public BmiFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_bmi, container, false);

        editWeight = view.findViewById(R.id.editWeight);
        editHeight = view.findViewById(R.id.editHeight);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        textResult = view.findViewById(R.id.textResult);

        btnCalculate.setOnClickListener(v -> calculateBMI());

        return view;
    }

    private void calculateBMI() {
        String weightStr = editWeight.getText().toString();
        String heightStr = editHeight.getText().toString();

        if (!weightStr.isEmpty() && !heightStr.isEmpty()) {
            double weight = Double.parseDouble(weightStr);
            double height = Double.parseDouble(heightStr) / 100.0;

            double bmi = weight / (height * height);

            textResult.setText("BMI: " + String.format("%.2f", bmi));
        }
    }
}