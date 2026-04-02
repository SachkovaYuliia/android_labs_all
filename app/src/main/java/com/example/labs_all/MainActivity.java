package com.example.labs_all;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    FragmentInput fragmentInput = new FragmentInput();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragmentInput)
                .commit();
    }

    public void showResult(String data) {
        FragmentResult fragmentResult = new FragmentResult();

        Bundle bundle = new Bundle();
        bundle.putString("data", data);
        fragmentResult.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragmentResult)
                .addToBackStack(null)
                .commit();
    }

    public void showInput() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragmentInput)
                .commit();
    }
}