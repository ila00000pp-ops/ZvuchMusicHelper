package com.zvuch.helper;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    EditText artist, track;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(0xFFF4F4F4);

        TextView title = new TextView(this);
        title.setText("Zvuch Music Helper");
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(0xFF202020);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Поиск музыки на DriveMusic
Скопировать запрос и открыть DriveMusic
https://ru.drivemusic.me/);
        subtitle.setTextSize(16);
        subtitle.setTextColor(0xFF555555);
        subtitle.setPadding(0, 8, 0, 32);
        layout.addView(subtitle);

        artist = new EditText(this);
        artist.setSingleLine(true);
        artist.setHint("Исполнитель");
        layout.addView(artist);

        track = new EditText(this);
        track.setSingleLine(true);
        track.setHint("Название трека");
        layout.addView(track);

        Button search = new Button(this);
        search.setText("Скопировать запрос и открыть ZVUCH");
        layout.addView(search);

        TextView info = new TextView(this);
        info.setText("Запрос будет скопирован. На сайте вставь его в поиск.");
        info.setTextSize(14);
        info.setPadding(0, 20, 0, 0);
        layout.addView(info);

        search.setOnClickListener(v -> {
            String query = (artist.getText().toString() + " " +
                    track.getText().toString()).trim();

            if (query.isEmpty()) {
                Toast.makeText(this, "Введи исполнителя или трек",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            ClipboardManager clipboard =
                    (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("Поиск ZVUCH", query));

            Toast.makeText(this, "Запрос скопирован", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://zvuch.re/"));
            startActivity(intent);
        });

        setContentView(layout);
    }
}
