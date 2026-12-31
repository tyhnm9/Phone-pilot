package com.phonepilot.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("Phone Pilot");
        title.setTextSize(26);
        layout.addView(title);

        Button button = new Button(this);
        button.setText("Test Swipe");
        layout.addView(button);

        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);

        for (int i = 1; i <= 50; i++) {
            TextView row = new TextView(this);
            row.setText("Test row " + i);
            row.setTextSize(22);
            row.setPadding(10, 20, 10, 20);
            content.addView(row);
        }

        scroll.addView(content);
        layout.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1));

        ActionController controller = new ActionController();

        button.setOnClickListener(v -> {
            if (!controller.scrollUp(scroll)) {
                Toast.makeText(this,
                    "Action unavailable",
                    Toast.LENGTH_SHORT).show();
            }
        });
        Button target = new Button(this);
        target.setText("Tap count: 0");

        final int[] tapCount = {0};

        target.setOnClickListener(v -> {
            tapCount[0]++;
            target.setText("Tap count: " + tapCount[0]);
        });

        Button testTap = new Button(this);
        testTap.setText("Test Tap");

        testTap.setOnClickListener(v -> {
            if (!controller.tap(target)) {
                Toast.makeText(this,
                    "Tap unavailable",
                    Toast.LENGTH_SHORT).show();
            }
        });

        layout.addView(testTap, 2);
        layout.addView(target, 3);
        setContentView(layout);
    }
}
