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

        button.setOnClickListener(v -> {
            PilotAccessibilityService service =
                PilotAccessibilityService.getInstance();

            if (service != null) {
                int[] location = new int[2];
                scroll.getLocationOnScreen(location);

                float x = location[0] + scroll.getWidth() / 2f;
                float y = location[1];

                service.swipe(
                    x, y + scroll.getHeight() * 0.8f,
                    x, y + scroll.getHeight() * 0.2f
                );
            } else {
                Toast.makeText(this,
                    "Accessibility service is not enabled",
                    Toast.LENGTH_SHORT).show();
            }
        });

        setContentView(layout);
    }
}
