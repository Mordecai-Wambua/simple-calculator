package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView displayTextView;
    private TextView historyTextView;
    private double firstNumber = 0.0;
    private String currentOperator = "";
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        displayTextView = findViewById(R.id.displayTextView);
        historyTextView = findViewById(R.id.historyTextView);

        setupNumberButtons();
        setupActionButtons();
        setupOperatorButtons();
    }

    private void setupNumberButtons() {
        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);
        Button btnDot = findViewById(R.id.btnDot);

        android.view.View.OnClickListener numberClickListener = v -> {
            Button button = (Button) v;
            String buttonText = button.getText().toString();
            String currentDisplay = displayTextView.getText().toString();

            if (isNewOperation) {
                if (buttonText.equals(".")) {
                    displayTextView.setText("0.");
                } else {
                    displayTextView.setText(buttonText);
                }
                isNewOperation = false;
            } else {
                if (buttonText.equals(".") && currentDisplay.contains(".")) {
                    return;
                }
                if (currentDisplay.equals("0") && !buttonText.equals(".")) {
                    displayTextView.setText(buttonText);
                } else {
                    displayTextView.setText(currentDisplay + buttonText);
                }
            }
        };

        btn0.setOnClickListener(numberClickListener);
        btn1.setOnClickListener(numberClickListener);
        btn2.setOnClickListener(numberClickListener);
        btn3.setOnClickListener(numberClickListener);
        btn4.setOnClickListener(numberClickListener);
        btn5.setOnClickListener(numberClickListener);
        btn6.setOnClickListener(numberClickListener);
        btn7.setOnClickListener(numberClickListener);
        btn8.setOnClickListener(numberClickListener);
        btn9.setOnClickListener(numberClickListener);
        btnDot.setOnClickListener(numberClickListener);
    }

    private void setupOperatorButtons() {
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSubtract = findViewById(R.id.btnSubtract);
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDivide = findViewById(R.id.btnDivide);
        Button btnEquals = findViewById(R.id.btnEquals);

        android.view.View.OnClickListener operatorClickListener = v -> {
            Button button = (Button) v;

            firstNumber = Double.parseDouble(displayTextView.getText().toString());
            currentOperator = button.getText().toString();
            isNewOperation = true;

            // Update History Strip
            String historyText = "";
            if (firstNumber % 1 == 0) {
                historyText = (int) firstNumber + " " + currentOperator;
            } else {
                historyText = firstNumber + " " + currentOperator;
            }
            historyTextView.setText(historyText);
        };

        btnAdd.setOnClickListener(operatorClickListener);
        btnSubtract.setOnClickListener(operatorClickListener);
        btnMultiply.setOnClickListener(operatorClickListener);
        btnDivide.setOnClickListener(operatorClickListener);

        btnEquals.setOnClickListener(v -> {
            if (currentOperator.isEmpty()) return;

            double secondNumber = Double.parseDouble(displayTextView.getText().toString());
            double result = 0.0;

            switch (currentOperator) {
                case "+": result = firstNumber + secondNumber; break;
                case "−": result = firstNumber - secondNumber; break;
                case "×": result = firstNumber * secondNumber; break;
                case "÷":
                    if (secondNumber == 0) {
                        displayTextView.setText("Error");
                        isNewOperation = true;
                        historyTextView.setText("");
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
            }

            if (result % 1 == 0) {
                displayTextView.setText(String.valueOf((int) result));
            } else {
                displayTextView.setText(String.valueOf(result));
            }

            firstNumber = result;
            currentOperator = "";
            isNewOperation = true;
            historyTextView.setText(""); // Clear history after calculation
        });
    }

    private void setupActionButtons() {
        Button btnClear = findViewById(R.id.btnClear);
        Button btnBackspace = findViewById(R.id.btnBackspace);
        Button btnPlusMinus = findViewById(R.id.btnPlusMinus);
        Button btnPercent = findViewById(R.id.btnPercent);

        btnClear.setOnClickListener(v -> {
            displayTextView.setText("0");
            firstNumber = 0.0;
            currentOperator = "";
            isNewOperation = true;
            historyTextView.setText(""); // Clear history
        });

        btnBackspace.setOnClickListener(v -> {
            String currentDisplay = displayTextView.getText().toString();
            if (currentDisplay.length() > 1 && !currentDisplay.equals("Error")) {
                currentDisplay = currentDisplay.substring(0, currentDisplay.length() - 1);
                displayTextView.setText(currentDisplay);
            } else {
                displayTextView.setText("0");
                isNewOperation = true;
            }
        });

        btnPlusMinus.setOnClickListener(v -> {
            double currentValue = Double.parseDouble(displayTextView.getText().toString());
            currentValue = currentValue * -1;

            if (currentValue % 1 == 0) {
                displayTextView.setText(String.valueOf((int) currentValue));
            } else {
                displayTextView.setText(String.valueOf(currentValue));
            }
        });

        btnPercent.setOnClickListener(v -> {
            double currentValue = Double.parseDouble(displayTextView.getText().toString());
            currentValue = currentValue / 100;
            displayTextView.setText(String.valueOf(currentValue));
            isNewOperation = true;
        });
    }
}