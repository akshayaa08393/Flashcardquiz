package com.example.flashcardquizapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView questionText, answerText;
    Button btnShowAnswer, btnNext, btnReset;

    String[] questions = {
            "What is the capital of France?",
            "What is 2 + 2?",
            "Which planet is known as the Red Planet?",
            "Who developed Java?"
    };

    String[] answers = {
            "Paris",
            "4",
            "Mars",
            "James Gosling"
    };

    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        answerText = findViewById(R.id.answerText);

        btnShowAnswer = findViewById(R.id.btnShowAnswer);
        btnNext = findViewById(R.id.btnNext);
        btnReset = findViewById(R.id.btnReset);

        showQuestion();

        btnShowAnswer.setOnClickListener(v ->
                answerText.setText(answers[currentIndex])
        );

        btnNext.setOnClickListener(v -> {
            currentIndex++;
            if (currentIndex >= questions.length) {
                currentIndex = 0;
            }
            showQuestion();
        });

        btnReset.setOnClickListener(v -> {
            currentIndex = 0;
            showQuestion();
        });
    }

    private void showQuestion() {
        questionText.setText(questions[currentIndex]);
        answerText.setText("");
    }
}