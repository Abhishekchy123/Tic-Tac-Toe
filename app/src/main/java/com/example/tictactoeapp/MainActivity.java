package com.example.tictactoeapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // UI references
    private TextView textViewStatus;
    private Button[] buttons = new Button[9];
    private Button buttonReset;

    // Game state
    private String currentPlayer = "X";
    private String[] board = new String[9];
    private boolean gameActive = true;

    // Winning combinations
    private final int[][] winConditions = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find views
        textViewStatus = findViewById(R.id.textViewStatus);
        buttonReset   = findViewById(R.id.buttonReset);

        // Initialize grid buttons
        for (int i = 0; i < 9; i++) {
            int id = getResources().getIdentifier("button" + i, "id", getPackageName());
            buttons[i] = findViewById(id);
            final int idx = i;
            buttons[i].setOnClickListener(v -> handleMove(idx));
        }

        // Reset action
        buttonReset.setOnClickListener(v -> resetGame());

        // Start fresh
        resetGame();
    }

    // Handle a board tap
    private void handleMove(int index) {
        if (!gameActive || board[index] != null) return;

        board[index] = currentPlayer;
        buttons[index].setText(currentPlayer);

        if (checkWinner()) {
            textViewStatus.setText("Player " + currentPlayer + " Wins!");
            gameActive = false;
        } else if (isDraw()) {
            textViewStatus.setText("It's a Draw!");
            gameActive = false;
        } else {
            switchPlayer();
            textViewStatus.setText("Player " + currentPlayer + "'s Turn");
        }
    }

    // Check all win conditions
    private boolean checkWinner() {
        for (int[] combo : winConditions) {
            String a = board[combo[0]];
            String b = board[combo[1]];
            String c = board[combo[2]];
            if (a != null && a.equals(b) && b.equals(c)) {
                return true;
            }
        }
        return false;
    }

    // Check if all cells are filled
    private boolean isDraw() {
        for (String cell : board) {
            if (cell == null) return false;
        }
        return true;
    }

    // Toggle between X and O
    private void switchPlayer() {
        currentPlayer = currentPlayer.equals("X") ? "O" : "X";
    }

    // Reset board and UI
    private void resetGame() {
        currentPlayer = "X";
        gameActive = true;
        textViewStatus.setText("Player X's Turn");

        for (int i = 0; i < 9; i++) {
            board[i] = null;
            buttons[i].setText("");
        }
    }
}