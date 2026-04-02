package com.example.labs_all;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.fragment.app.Fragment;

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

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).showResult(result.toString());
        }
    }
}