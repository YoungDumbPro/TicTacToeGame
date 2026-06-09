package com.example.tictactoebyNisc;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    // 0 - O
    // 1 - X

    int activePlayer = 0;
    boolean gameActive = true;
    int[] gameState = {2, 2, 2, 2, 2, 2, 2, 2, 2};
    //state meaning
    // 0 - O
    // 1 - X
    // 2 - Null

    // Winning states
    int [][] winsPositions = {{0,1,2}, {3,4,5}, {6,7,8}, {0,3,6}, {1,4,7}, {2,5,8}, {0,4,8}, {2,4,6} };

    public void tapped(View view){
        ImageView img = (ImageView) view;
        int tappedImage = Integer.parseInt(img.getTag().toString()) - 1; // Convert 1-9 tags to 0-8 indices
        
        if(gameState[tappedImage] == 2 && gameActive){
            gameState[tappedImage] = activePlayer;
            
            img.setTranslationY(-1000f);
            if(activePlayer == 0){
                img.setImageResource(R.drawable.o);
                activePlayer = 1;
                TextView status = findViewById(R.id.start);
                status.setText(R.string.status_x_turn);
            } else {
                img.setImageResource(R.drawable.x);
                activePlayer = 0;
                TextView status = findViewById(R.id.start);
                status.setText(R.string.status_o_turn);
            }
            img.animate().translationYBy(1000f).setDuration(300);
            
            checkForWin();
        }
    }

    private void checkForWin() {
        for(int[] winsPosition : winsPositions){
            if(gameState[winsPosition[0]] == gameState[winsPosition[1]] && 
               gameState[winsPosition[1]] == gameState[winsPosition[2]] &&
               gameState[winsPosition[0]] != 2){
                
                gameActive = false;
                String winnerStr;
                if(gameState[winsPosition[0]] == 0){
                    winnerStr = getString(R.string.status_o_win);
                } else {
                    winnerStr = getString(R.string.status_x_win);
                }
                TextView status = findViewById(R.id.start);
                status.setText(winnerStr);
                return;
            }
        }
        
        // Check for draw
        boolean emptySquare = false;
        for (int squareState : gameState) {
            if (squareState == 2) {
                emptySquare = true;
                break;
            }
        }
        
        if (!emptySquare && gameActive) {
            gameActive = false;
            TextView status = findViewById(R.id.start);
            status.setText(R.string.status_draw);
        }
    }

    public void gameReset(View view) {
        gameActive = true;
        activePlayer = 0;
        Arrays.fill(gameState, 2);

        // Reset all image views
        int[] ids = {R.id.imageView1, R.id.imageView2, R.id.imageView3, 
                     R.id.imageView4, R.id.imageView5, R.id.imageView6, 
                     R.id.imageView7, R.id.imageView8, R.id.imageView9};
        
        for (int id : ids) {
            ((ImageView) findViewById(id)).setImageResource(0);
        }

        TextView status = findViewById(R.id.start);
        status.setText(R.string.status_o_turn);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}