
package com.playandearn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);
        layout.setBackgroundColor(Color.rgb(245, 250, 245));

        TextView title = new TextView(this);
        title.setText("PLAY & EARN");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(20, 140, 70));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView welcome = new TextView(this);
        welcome.setText("Welcome! Start earning rewards.");
        welcome.setTextSize(18);
        welcome.setGravity(Gravity.CENTER);
        layout.addView(welcome);

        TextView wallet = new TextView(this);
        wallet.setText("MY REWARDS\n0 Points");
        wallet.setTextSize(25);
        wallet.setGravity(Gravity.CENTER);
        wallet.setPadding(20, 50, 20, 50);
        layout.addView(wallet);

        String[] buttons = {
            "Play Games",
            "Daily Tasks",
            "Invite Friends",
            "My Wallet",
            "Withdraw"
        };

        for (String name : buttons) {
            Button button = new Button(this);
            button.setText(name);
            layout.addView(button);
        }

        setContentView(layout);
    }
  }
          
