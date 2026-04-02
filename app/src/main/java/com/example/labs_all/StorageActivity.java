package com.example.labs_all;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;

public class StorageActivity extends AppCompatActivity {

    private TextView storageText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storage);

        storageText = findViewById(R.id.storageText);

        loadFromFile();
    }

    private void loadFromFile() {
        StringBuilder data = new StringBuilder();
        try {
            FileInputStream fis = openFileInput("results.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            String line;
            while ((line = reader.readLine()) != null) {
                data.append(line).append("\n");
            }
            reader.close();
            fis.close();

            if (data.length() == 0) {
                storageText.setText("Дані відсутні");
            } else {
                storageText.setText(data.toString());
            }
        } catch (FileNotFoundException e) {
            storageText.setText("Дані відсутні");
        } catch (IOException e) {
            storageText.setText("Помилка при читанні даних");
            e.printStackTrace();
        }
    }
}