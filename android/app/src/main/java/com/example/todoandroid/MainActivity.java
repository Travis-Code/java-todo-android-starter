package com.example.todoandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputTask;
    private TextView tasksView;
    private final StringBuilder taskLines = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTask = findViewById(R.id.inputTask);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        tasksView = findViewById(R.id.tasksView);

        buttonAdd.setOnClickListener(view -> addTask());
    }

    private void addTask() {
        String task = inputTask.getText().toString().trim();
        if (task.isEmpty()) {
            return;
        }

        if (taskLines.length() > 0) {
            taskLines.append("\n");
        }
        taskLines.append("• ").append(task);

        tasksView.setText(taskLines.toString());
        inputTask.setText("");
    }
}
