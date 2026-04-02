package com.example.labs_all;

import android.content.Intent;       // <-- доданий імпорт для Intent
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class FragmentResult extends Fragment {

    public FragmentResult() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_result, container, false);

        TextView resultText = view.findViewById(R.id.resultText);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        // отримуємо дані з аргументів
        if (getArguments() != null) {
            String data = getArguments().getString("data");
            resultText.setText(data);
        }

        // кнопка Cancel
        btnCancel.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showInput();
            }
        });

        // кнопка Відкрити StorageActivity
        Button btnOpen = view.findViewById(R.id.btnOpen);
        btnOpen.setOnClickListener(v -> {
            if (getActivity() != null) {
                Intent intent = new Intent(getActivity(), StorageActivity.class);
                getActivity().startActivity(intent);
            }
        });

        return view;
    }
}