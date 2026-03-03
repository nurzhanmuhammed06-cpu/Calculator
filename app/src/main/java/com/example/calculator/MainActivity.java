package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText input;
    TextView result;
    double current = 0; // текущий результат

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input = findViewById(R.id.input);
        result = findViewById(R.id.result);

        Button add = findViewById(R.id.btn_add);
        Button sub = findViewById(R.id.btn_sub);
        Button mul = findViewById(R.id.btn_mul);
        Button div = findViewById(R.id.btn_div);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // проверяем пустой ввод
                if(input.getText().toString().isEmpty())
                    return;

                double value = Double.parseDouble(input.getText().toString());

                // if-else вместо switch-case
                if(v.getId() == R.id.btn_add) {
                    current += value;
                } else if(v.getId() == R.id.btn_sub) {
                    current -= value;
                } else if(v.getId() == R.id.btn_mul) {
                    current *= value;
                } else if(v.getId() == R.id.btn_div) {
                    if(value != 0)
                        current /= value;
                }

                result.setText("Результат: " + current);
                input.setText(""); // очищаем поле ввода после операции
            }
        };

        // назначаем обработчик на все кнопки
        add.setOnClickListener(listener);
        sub.setOnClickListener(listener);
        mul.setOnClickListener(listener);
        div.setOnClickListener(listener);
    }
}