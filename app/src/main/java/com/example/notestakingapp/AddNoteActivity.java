package com.example.notestakingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {
    EditText titleInput, descriptionInput;
    Button saveNoteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_note);

        titleInput = findViewById(R.id.titleInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        saveNoteBtn = findViewById(R.id.saveNoteBtn);

        saveNoteBtn.setOnClickListener(v -> {
            String title = titleInput.getText().toString();
            String description = descriptionInput.getText().toString();

            Intent result = new Intent();
            result.putExtra("title", title);
            result.putExtra("description", description);
            setResult(RESULT_OK, result);
            finish();
        });
    }
}
