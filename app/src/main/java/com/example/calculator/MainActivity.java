package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements to variables
        inputFirstNumber  = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult        = findViewById(R.id.textResult);

        Button buttonPlus     = findViewById(R.id.buttonPlus);
        Button buttonMinus    = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide   = findViewById(R.id.buttonDivide);

        // Set click listeners for each button
        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('+');
            }
        });

        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('-');
            }
        });

        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('*');
            }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate('/');
            }
        });
    }

    /**
     * Reads the two input fields, performs the given operation,
     * and displays the result (or an error message) in textResult.
     *
     * @param operation One of '+', '-', '*', '/'
     */
    private void calculate(char operation) {
        String firstText  = inputFirstNumber.getText().toString().trim();
        String secondText = inputSecondNumber.getText().toString().trim();

        // Validate that both fields are filled in
        if (firstText.isEmpty() || secondText.isEmpty()) {
            textResult.setText("Please enter both numbers");
            return;
        }

        double first;
        double second;

        // Try to parse the inputs as floating-point numbers
        try {
            first  = Double.parseDouble(firstText);
            second = Double.parseDouble(secondText);
        } catch (NumberFormatException e) {
            textResult.setText("Invalid number format");
            return;
        }

        double result;

        switch (operation) {
            case '+':
                result = first + second;
                break;
            case '-':
                result = first - second;
                break;
            case '*':
                result = first * second;
                break;
            case '/':
                // Guard against division by zero
                if (second == 0) {
                    textResult.setText("Error: Division by zero");
                    return;
                }
                result = first / second;
                break;
            default:
                textResult.setText("Unknown operation");
                return;
        }

        // If the result is a whole number, show it without decimals
        if (result == Math.floor(result) && !Double.isInfinite(result)) {
            textResult.setText(String.valueOf((long) result));
        } else {
            textResult.setText(String.valueOf(result));
        }
    }
}