package com.example.mad_17;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvDisplay;
    String input = "";
    int firstNumber = 0;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] ids = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6,
                R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnAdd, R.id.btnSub,
                R.id.btnEqual, R.id.btnClear
        };

        for (int id : ids) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {

        String text = ((Button) v).getText().toString();

        if (text.matches("[0-9]")) {
            input += text;
            tvDisplay.setText(input);

        } else if (text.equals("+") || text.equals("-")) {
            firstNumber = Integer.parseInt(input);
            operator = text;
            input = "";

        } else if (text.equals("=")) {
            int secondNumber = Integer.parseInt(input);
            int result = 0;

            if (operator.equals("+")) {
                result = firstNumber + secondNumber;
            } else if (operator.equals("-")) {
                result = firstNumber - secondNumber;
            }

            tvDisplay.setText(String.valueOf(result));
            input = String.valueOf(result);

        } else if (text.equals("C")) {
            input = "";
            operator = "";
            firstNumber = 0;
            tvDisplay.setText("0");
        }
    }
}