package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText inputFirstNumber;
    EditText inputSecondNumber;
    Button buttonPlus;
    Button buttonMinus;
    Button buttonMultiply;
    Button buttonDivide;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        buttonPlus = findViewById(R.id.buttonPlus);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);
        textResult = findViewById(R.id.textResult);

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int first = Integer.parseInt(inputFirstNumber.getText().toString());
                int second = Integer.parseInt(inputSecondNumber.getText().toString());
                int result = first + second;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int first = Integer.parseInt(inputFirstNumber.getText().toString());
                int second = Integer.parseInt(inputSecondNumber.getText().toString());
                int result = first - second;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int first = Integer.parseInt(inputFirstNumber.getText().toString());
                int second = Integer.parseInt(inputSecondNumber.getText().toString());
                int result = first * second;
                textResult.setText(String.valueOf(result));
            }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int first = Integer.parseInt(inputFirstNumber.getText().toString());
                int second = Integer.parseInt(inputSecondNumber.getText().toString());
                if (second == 0) {
                    textResult.setText("Can't divide by zero");
                } else {
                    int result = first / second;
                    textResult.setText(String.valueOf(result));
                }
            }
        });
    }
}