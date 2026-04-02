package com.example.labs_all;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup figureGroup;
    private CheckBox checkArea, checkPerimeter;
    private Button btnOk;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ініціалізація елементів
        figureGroup = findViewById(R.id.radioFigure);
        checkArea = findViewById(R.id.checkArea);
        checkPerimeter = findViewById(R.id.checkPerimeter);
        btnOk = findViewById(R.id.btnOk);
        resultText = findViewById(R.id.resultText);

        // Обробка кнопки OK
        btnOk.setOnClickListener(v -> handleOkClick());
    }

    private void handleOkClick() {
        int figureId = figureGroup.getCheckedRadioButtonId();

        // Перевірка чи вибрані всі дані
        if (figureId == -1) {
            showToast("Оберіть фігуру");
            return;
        }

        if (!checkArea.isChecked() && !checkPerimeter.isChecked()) {
            showToast("Оберіть хоча б один параметр");
            return;
        }

        // Отримуємо вибрану фігуру
        RadioButton figure = findViewById(figureId);

        StringBuilder result = new StringBuilder();
        result.append("Фігура: ").append(figure.getText()).append("\n");

        if (checkArea.isChecked()) {
            result.append("Обчислити площу\n");
        }

        if (checkPerimeter.isChecked()) {
            result.append("Обчислити периметр\n");
        }

        // Вивід результату
        resultText.setText(result.toString());
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}