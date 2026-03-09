
 package com.example.mycalculator;

import android.os.Bundle;

import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber, inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link Java variables to the IDs from your layout
        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        // Setting up listeners for each button
        findViewById(R.id.buttonPlus).setOnClickListener(v -> calculate('+'));
        findViewById(R.id.buttonMinus).setOnClickListener(v -> calculate('-'));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> calculate('*'));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> calculate('/'));
    }

    private void calculate(char operator) {
        String s1 = inputFirstNumber.getText().toString();
        String s2 = inputSecondNumber.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            textResult.setText(R.string.enter_numbers);
            return;

        }



        double n1 = Double.parseDouble(s1);
        double n2 = Double.parseDouble(s2);
        double res = 0;

        switch (operator) {
            case '+': res = n1 + n2; break;
            case '-': res = n1 - n2; break;
            case '*': res = n1 * n2; break;
            case '/':
                if (n2 != 0) res = n1 / n2;
                else {
                    textResult.setText(R.string.div_zero);
                    return;
                }
                break;
        }
        textResult.setText(String.valueOf(res));
    }
}