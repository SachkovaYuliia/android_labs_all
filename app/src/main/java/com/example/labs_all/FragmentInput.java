package com.example.labs_all;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.fragment.app.Fragment;
import java.io.FileOutputStream;

public class FragmentInput extends Fragment {

    private RadioGroup figureGroup;
    private CheckBox checkArea, checkPerimeter;
    private Button btnOk;

    public FragmentInput() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_input, container, false);

        figureGroup = view.findViewById(R.id.radioFigure);
        checkArea = view.findViewById(R.id.checkArea);
        checkPerimeter = view.findViewById(R.id.checkPerimeter);
        btnOk = view.findViewById(R.id.btnOk);

        btnOk.setOnClickListener(v -> handleOkClick(view));

        return view;
    }

    private void handleOkClick(View view) {
        int figureId = figureGroup.getCheckedRadioButtonId();

        if (figureId == -1) {
            Toast.makeText(getContext(), "Оберіть фігуру", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!checkArea.isChecked() && !checkPerimeter.isChecked()) {
            Toast.makeText(getContext(), "Оберіть хоча б один параметр", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton figure = view.findViewById(figureId);

        StringBuilder result = new StringBuilder();
        result.append("Фігура: ").append(figure.getText()).append("\n");

        if (checkArea.isChecked()) {
            result.append("Обчислити площу\n");
        }

        if (checkPerimeter.isChecked()) {
            result.append("Обчислити периметр\n");
        }

        // Показуємо результат у FragmentResult
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).showResult(result.toString());
            saveToFile(result.toString()); // зберігаємо у файл
        }
    }

    // Метод для збереження даних у файл
    private void saveToFile(String data) {
        try {
            if (getContext() != null) {
                String filename = "results.txt";
                FileOutputStream fos = getContext().openFileOutput(filename, Context.MODE_APPEND);
                fos.write((data + "\n").getBytes());
                fos.close();
                Toast.makeText(getContext(), "Дані збережено успішно", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "Помилка збереження даних", Toast.LENGTH_SHORT).show();
        }
    }
}