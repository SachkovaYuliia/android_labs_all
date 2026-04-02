package com.example.labs_all;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.fragment.app.Fragment;

public class FragmentResult extends Fragment {

    public FragmentResult() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_result, container, false);

        TextView resultText = view.findViewById(R.id.resultText);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        // отримуємо дані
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

        return view;
    }
}