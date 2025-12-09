package ru.myitschool.mte;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import ru.myitschool.mte.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private Button switchButton;
    private View red, yellow, green;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        switchButton = binding.content.btSwitch;

        red = binding.content.vRed;
        yellow = binding.content.vYellow;
        green = binding.content.vGreen;

        red.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
        yellow.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
        green.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));

        final int[] count = {1};

        switchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count[0] == 1) {
                    red.setBackgroundColor(getResources().getColor(R.color.red, getTheme()));
                    yellow.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    green.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    count[0]++;
                } else if (count[0] == 2) {
                    red.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    yellow.setBackgroundColor(getResources().getColor(R.color.yellow, getTheme()));
                    green.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    count[0]++;
                } else if (count[0] == 3 ) {
                    red.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    yellow.setBackgroundColor(getResources().getColor(R.color.grey, getTheme()));
                    green.setBackgroundColor(getResources().getColor(R.color.green, getTheme()));
                    count[0] = 1;
                }
            }
        });
    }
}