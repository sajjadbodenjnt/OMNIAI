package com.sajjad.omnipilot;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * OmniPilot starter shell.
 * This version opens official services; it does NOT yet automate ChatGPT or Facebook.
 */
public class MainActivity extends Activity {
    private final int ink = Color.rgb(15, 23, 42);
    private final int teal = Color.rgb(13, 148, 136);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(ink);
        getWindow().setNavigationBarColor(ink);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(36), dp(24), dp(24));
        root.setBackgroundColor(Color.rgb(8, 15, 29));

        TextView mark = new TextView(this);
        mark.setText("✦");
        mark.setTextColor(teal);
        mark.setTextSize(42);
        mark.setGravity(Gravity.CENTER);
        root.addView(mark, new LinearLayout.LayoutParams(-1, dp(64)));

        TextView title = new TextView(this);
        title.setText("OmniPilot AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your AI-assisted page workspace");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sub = new LinearLayout.LayoutParams(-1, -2);
        sub.bottomMargin = dp(28);
        root.addView(subtitle, sub);

        addAction(root, "Open ChatGPT", "Continue with the official ChatGPT website",
                "https://chatgpt.com/");
        addAction(root, "Open Facebook", "Sign in through Facebook's official website",
                "https://www.facebook.com/");
        addAction(root, "Open Meta Business Suite", "Manage your Page using Meta's tools",
                "https://business.facebook.com/");

        TextView note = new TextView(this);
        note.setText("Starter build • No API key stored • No passwords collected\n\nAutomatic posting and browser actions are not enabled in this starter. They require supported integrations and explicit permissions.");
        note.setTextColor(Color.rgb(180, 190, 205));
        note.setTextSize(12);
        note.setPadding(0, dp(24), 0, 0);
        root.addView(note);

        setContentView(root);
    }

    private void addAction(LinearLayout root, String label, String hint, String url) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        card.setBackgroundColor(Color.rgb(24, 35, 53));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(12);
        root.addView(card, lp);

        TextView heading = new TextView(this);
        heading.setText(label);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(17);
        heading.setTypeface(null, 1);
        card.addView(heading);

        TextView detail = new TextView(this);
        detail.setText(hint);
        detail.setTextColor(Color.LTGRAY);
        detail.setTextSize(12);
        LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = this.dp(4);
        card.addView(detail, dp);

        card.setOnClickListener(v -> {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } catch (Exception e) {
                Toast.makeText(this, "No browser app found.", Toast.LENGTH_SHORT).show();
            }
        });
        card.setFocusable(true);
        card.setClickable(true);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
