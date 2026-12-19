package com.sajjad.omnipilot;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/**
 * OmniPilot AI content workspace.
 * Local Bengali comedy drafting tools only; no ChatGPT or Facebook automation is claimed.
 */
public class MainActivity extends Activity {
    private static final String PREFS = "omnipilot_drafts";
    private static final String KEY_DRAFT = "latest_draft";
    private final int bg = Color.rgb(8, 15, 29);
    private final int panel = Color.rgb(20, 31, 49);
    private final int accent = Color.rgb(45, 212, 191);
    private final int muted = Color.rgb(176, 190, 208);
    private EditText topicInput, peopleInput, placeInput;
    private TextView output, savedPreview, status;
    private String latestDraft = "";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        buildScreen();
        loadSavedDraft();
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        root.setBackgroundColor(bg);
        scroll.addView(root);

        TextView logo = text("✦  OMNIPILOT", 13, accent, true);
        logo.setLetterSpacing(0.12f);
        root.addView(logo);

        TextView title = text("হাসির দুনিয়া", 30, Color.WHITE, true);
        LinearLayout.LayoutParams titleLp = params();
        titleLp.topMargin = dp(10);
        root.addView(title, titleLp);
        TextView intro = text("বাংলা গ্রাম্য কমেডি কনটেন্ট স্টুডিও", 14, muted, false);
        root.addView(intro);

        status = text("LOCAL DRAFT STUDIO • ইন্টারনেট/API ছাড়াই চলে", 11, accent, true);
        status.setPadding(0, dp(16), 0, dp(18));
        root.addView(status);

        section(root, "১. ভিডিওর ধারণা");
        topicInput = field("যেমন: গ্রামের চায়ের দোকানে স্মার্টফোন নিয়ে ভুল বোঝাবুঝি");
        root.addView(topicInput);

        section(root, "২. চরিত্র");
        peopleInput = field("যেমন: রহিম চাচা, করিম, দোকানদার");
        peopleInput.setText("রহিম চাচা, করিম, দোকানদার");
        root.addView(peopleInput);

        section(root, "৩. লোকেশন");
        placeInput = field("যেমন: গ্রামের চায়ের দোকান");
        placeInput.setText("গ্রামের চায়ের দোকান");
        root.addView(placeInput);

        Button generate = button("✦  কমেডি স্ক্রিপ্ট তৈরি করো");
        LinearLayout.LayoutParams genLp = params();
        genLp.topMargin = dp(18);
        genLp.bottomMargin = dp(18);
        root.addView(generate, genLp);
        generate.setOnClickListener(v -> generateDraft());

        section(root, "তোমার তৈরি কনটেন্ট");
        output = text("এখানে স্ক্রিপ্ট, ক্যাপশন ও শটলিস্ট দেখা যাবে।", 14, Color.WHITE, false);
        output.setTextIsSelectable(true);
        output.setPadding(dp(15), dp(15), dp(15), dp(15));
        output.setBackground(panelDrawable());
        root.addView(output);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.CENTER);
        actions.setPadding(0, dp(12), 0, dp(8));
        Button copy = smallButton("কপি");
        Button share = smallButton("শেয়ার");
        Button save = smallButton("ড্রাফট সেভ");
        actions.addView(copy, weighted());
        actions.addView(share, weighted());
        actions.addView(save, weighted());
        root.addView(actions);
        copy.setOnClickListener(v -> copyDraft());
        share.setOnClickListener(v -> shareDraft());
        save.setOnClickListener(v -> saveDraft());

        section(root, "সর্বশেষ সেভ করা ড্রাফট");
        savedPreview = text("এখনো কোনো ড্রাফট সেভ করা হয়নি।", 13, muted, false);
        savedPreview.setPadding(dp(14), dp(14), dp(14), dp(14));
        savedPreview.setBackground(panelDrawable());
        root.addView(savedPreview);

        section(root, "অফিশিয়াল প্ল্যাটফর্ম");
        addLink(root, "ChatGPT খুলুন", "https://chatgpt.com/");
        addLink(root, "Facebook খুলুন", "https://www.facebook.com/");
        addLink(root, "Meta Business Suite খুলুন", "https://business.facebook.com/");

        TextView disclaimer = text("স্বচ্ছতা: এই সংস্করণে স্ক্রিপ্ট স্থানীয় টেমপ্লেট দিয়ে তৈরি হয়—এটি ChatGPT নয়। কোনো Facebook পাসওয়ার্ড/OTP সংগ্রহ করা হয় না এবং পোস্ট স্বয়ংক্রিয়ভাবে প্রকাশ করা হয় না। প্রকাশের আগে নিজে যাচাই করুন।", 11, muted, false);
        disclaimer.setPadding(0, dp(22), 0, 0);
        root.addView(disclaimer);

        setContentView(scroll);
    }

    private void generateDraft() {
        String topic = value(topicInput, "চায়ের দোকানে মজার ভুল বোঝাবুঝি");
        String people = value(peopleInput, "রহিম চাচা, করিম, দোকানদার");
        String place = value(placeInput, "গ্রামের চায়ের দোকান");
        String[] cast = people.split("[,،]");
        String hero = cast.length > 0 && !cast[0].trim().isEmpty() ? cast[0].trim() : "রহিম চাচা";
        String friend = cast.length > 1 && !cast[1].trim().isEmpty() ? cast[1].trim() : "করিম";
        String helper = cast.length > 2 && !cast[2].trim().isEmpty() ? cast[2].trim() : "দোকানদার";
        Random random = new Random();
        String[] hooks = {
            "আজ থেকে " + topic + " নিয়ে আমার নতুন পরিকল্পনা—দেখো কী হয়!",
            "শুনেছি " + topic + " করলে নাকি রাতারাতি নাম হয়ে যায়!",
            "আমি " + topic + " নিয়ে এমন বুদ্ধি করেছি, সবাই অবাক হয়ে যাবে!"
        };
        String[] mixups = {
            friend + " কথাটা ভুল বুঝে এমন কাজ করে বসে যে সবাই থমকে যায়।",
            friend + " খুব সিরিয়াস হয়ে ভুল সমাধান দেয়, আর তাতেই হাসির পরিস্থিতি তৈরি হয়।",
            helper + " সাহায্য করতে এসে বিষয়টাকে আরও গুলিয়ে ফেলে।"
        };
        String[] endings = {
            hero + " গম্ভীর মুখে বলে: “আগে বুঝে নে—তারপর জ্ঞান দে!”",
            friend + " বলে: “সমস্যা ছোট ছিল, তোমাদের বুদ্ধিতে এখন মিটিং লাগবে!”",
            helper + " বিল ধরিয়ে বলে: “হাসাহাসি শেষ? এবার পাওনাটা দিয়ে যান!”"
        };

        StringBuilder s = new StringBuilder();
        s.append("🎬 শিরোনাম: ").append(topic).append("\\n");
        s.append("📍 লোকেশন: ").append(place).append("\\n");
        s.append("👥 চরিত্র: ").append(people).append("\\n");
        s.append("⏱️ দৈর্ঘ্য: ৪৫–৬০ সেকেন্ড\\n\\n");
        s.append("🎭 দৃশ্য ১ — হুক (০–৫ সেকেন্ড)\\n");
        s.append("ক্যামেরা: ").append(place).append("। পরিবেশের স্বাভাবিক শব্দ থাকবে।\\n");
        s.append(hero).append(": “").append(hooks[random.nextInt(hooks.length)]).append("”\\n");
        s.append(friend).append(": “আগে নিজের কাজটা ঠিকমতো করো, তারপর গ্রামের উন্নতি কোরো!”\\n\\n");
        s.append("😂 দৃশ্য ২ — ভুল বোঝাবুঝি (৫–২৫ সেকেন্ড)\\n");
        s.append("বিষয়: ").append(topic).append("।\\n");
        s.append("• ").append(hero).append(" বিষয়টি নিয়ে অতিরিক্ত আত্মবিশ্বাস দেখায়।\\n");
        s.append("• ").append(mixups[random.nextInt(mixups.length)]).append("\\n");
        s.append(hero).append(": “আমি যা বলেছি, সেটাই ঠিক—আমার কথার আবার ব্যাখ্যা কী?”\\n");
        s.append(friend).append(": “ব্যাখ্যা না থাকলে আপনার কথাই তো বিপদ!”\\n\\n");
        s.append("🤣 দৃশ্য ৩ — কমেডির মোড় (২৫–৪৫ সেকেন্ড)\\n");
        s.append(helper).append(": “আপনাদের আলোচনা শুনে মনে হচ্ছে চা ঠান্ডা, কিন্তু মাথা গরম!”\\n");
        s.append("ক্যামেরা: অন্য চরিত্রদের মুখের reaction দ্রুত কাটে।\\n\\n");
        s.append("💥 শেষ পাঞ্চলাইন (৪৫–৬০ সেকেন্ড)\\n");
        s.append(endings[random.nextInt(endings.length)]).append("\\n\\n");
        s.append("🎥 শটলিস্ট\\n");
        s.append("১) লোকেশনের ২ সেকেন্ডের establishing shot।\\n");
        s.append("২) সংলাপের সময় medium shot; punchline-এ reaction close-up।\\n");
        s.append("৩) শেষ লাইনের পর ১ সেকেন্ড নীরব reaction ও কাট।\\n");
        s.append("৪) পরিষ্কার বাংলা সাবটাইটেল; ব্যাকগ্রাউন্ড মিউজিক সংলাপের চেয়ে কম।\\n\\n");
        s.append("📝 ফেসবুক ক্যাপশন\\n");
        s.append(topic).append(" নিয়ে গ্রামের আড্ডায় আজ যা হলো, হাসি থামানো মুশকিল! 😂\\n");
        s.append("তোমাদের এলাকায় এমন কে আছে? কমেন্টে জানাও!\\n\\n");
        s.append("#হাসিরদুনিয়া #গ্রামবাংলারকমেডি #বাংলাকমেডি #FunnyReels #VillageComedy\\n\\n");
        s.append("📌 পোস্ট করার আগে: সংলাপ নিজের মতো করে বলো, কাউকে অপমান কোরো না, ব্যবহৃত গান/ক্লিপের অধিকার নিশ্চিত করো।");

        latestDraft = s.toString();
        output.setText(latestDraft);
        status.setText("ড্রাফট তৈরি হয়েছে • স্থানীয় টেমপ্লেট • এখন সম্পাদনা/কপি করতে পারো");
        Toast.makeText(this, "ড্রাফট তৈরি হয়েছে", Toast.LENGTH_SHORT).show();
    }

    private void copyDraft() {
        if (latestDraft.isEmpty()) { toast("আগে স্ক্রিপ্ট তৈরি করো"); return; }
        ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("OmniPilot draft", latestDraft));
        toast("কপি হয়েছে");
    }

    private void shareDraft() {
        if (latestDraft.isEmpty()) { toast("আগে স্ক্রিপ্ট তৈরি করো"); return; }
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, latestDraft);
        startActivity(Intent.createChooser(send, "ড্রাফট শেয়ার করো"));
    }

    private void saveDraft() {
        if (latestDraft.isEmpty()) { toast("আগে স্ক্রিপ্ট তৈরি করো"); return; }
        String stamp = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
                .putString(KEY_DRAFT, stamp + "\n\n" + latestDraft).apply();
        savedPreview.setText("সেভ হয়েছে: " + stamp + "\n\n" + latestDraft);
        toast("ড্রাফট ফোনে সেভ হয়েছে");
    }

    private void loadSavedDraft() {
        String saved = getSharedPreferences(PREFS, MODE_PRIVATE).getString(KEY_DRAFT, null);
        if (saved != null) savedPreview.setText(saved);
    }

    private void addLink(LinearLayout root, String label, String url) {
        Button b = smallButton(label + "  ↗");
        LinearLayout.LayoutParams lp = params();
        lp.bottomMargin = dp(8);
        root.addView(b, lp);
        b.setOnClickListener(v -> {
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
            catch (Exception e) { toast("ব্রাউজার খুঁজে পাওয়া যায়নি"); }
        });
    }

    private void section(LinearLayout root, String label) {
        TextView t = text(label, 15, Color.WHITE, true);
        LinearLayout.LayoutParams lp = params();
        lp.topMargin = dp(16);
        lp.bottomMargin = dp(8);
        root.addView(t, lp);
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setSingleLine(false);
        e.setTextSize(14);
        e.setTextColor(Color.WHITE);
        e.setHintTextColor(muted);
        e.setHint(hint);
        e.setPadding(dp(13), dp(10), dp(13), dp(10));
        e.setBackground(panelDrawable());
        return e;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(bg);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setTypeface(null, Typeface.BOLD);
        b.setBackground(round(accent, 14));
        return b;
    }

    private Button smallButton(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(11);
        b.setAllCaps(false);
        b.setBackground(round(Color.rgb(42, 57, 77), 12));
        return b;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    private GradientDrawable panelDrawable() { return round(panel, 14); }
    private GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }
    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(-1, -2);
    }
    private LinearLayout.LayoutParams weighted() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(48), 1);
        p.setMargins(dp(3), 0, dp(3), 0);
        return p;
    }
    private int dp(int n) { return Math.round(n * getResources().getDisplayMetrics().density); }
    private String value(EditText e, String fallback) {
        String v = e.getText().toString().trim();
        return v.isEmpty() ? fallback : v;
    }
    private void toast(String msg) { Toast.makeText(this, msg, Toast.LENGTH_SHORT).show(); }
}
