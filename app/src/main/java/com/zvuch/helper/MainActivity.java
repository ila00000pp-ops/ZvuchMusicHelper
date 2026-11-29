
package com.zvuch.helper;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    EditText artist, track;

    // Цвета интерфейса
    final int BACKGROUND = Color.rgb(31, 32, 35);
    final int CARD = Color.rgb(43, 44, 48);
    final int FIELD = Color.rgb(54, 55, 60);
    final int SAND = Color.rgb(211, 183, 143);
    final int TEXT = Color.rgb(244, 240, 233);
    final int MUTED = Color.rgb(174, 169, 160);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);

        // Основная прокручиваемая область
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(24), dp(36), dp(24), dp(32));

        scroll.addView(layout);

        // Название приложения
        TextView title = new TextView(this);
        title.setText("VOICE");
        title.setTextSize(32);
        title.setLetterSpacing(0.12f);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(TEXT);
        layout.addView(title);

        // Слоган
        TextView slogan = new TextView(this);
        slogan.setText("Ваш личный дворецкий\nв мире музыки");
        slogan.setTextSize(16);
        slogan.setTextColor(MUTED);
        slogan.setPadding(0, dp(8), 0, dp(32));
        layout.addView(slogan);

        // Карточка поиска
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(20), dp(22), dp(20), dp(22));
        card.setBackground(rounded(CARD, 24));

        layout.addView(card);

        TextView section = new TextView(this);
        section.setText("ПОИСК МУЗЫКИ");
        section.setTextSize(12);
        section.setLetterSpacing(0.12f);
        section.setTypeface(null, Typeface.BOLD);
        section.setTextColor(SAND);
        card.addView(section);

        TextView heading = new TextView(this);
        heading.setText("Что будем слушать?");
        heading.setTextSize(22);
        heading.setTypeface(null, Typeface.BOLD);
        heading.setTextColor(TEXT);
        heading.setPadding(0, dp(12), 0, dp(20));
        card.addView(heading);

        // Поле исполнителя
        artist = new EditText(this);
        artist.setSingleLine(true);
        artist.setTextSize(16);
        artist.setTextColor(TEXT);
        artist.setHintTextColor(MUTED);
        artist.setHint("Исполнитель");
        artist.setPadding(dp(16), dp(14), dp(16), dp(14));
        artist.setBackground(rounded(FIELD, 14));
        card.addView(artist);

        // Поле названия трека
        track = new EditText(this);
        track.setSingleLine(true);
        track.setTextSize(16);
        track.setTextColor(TEXT);
        track.setHintTextColor(MUTED);
        track.setHint("Название трека");
        track.setPadding(dp(16), dp(14), dp(16), dp(14));
        track.setBackground(rounded(FIELD, 14));

        LinearLayout.LayoutParams trackParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
        trackParams.topMargin = dp(12);
        card.addView(track, trackParams);

        // Кнопка поиска
        Button search = new Button(this);
        search.setText("Найти музыку");
        search.setTextSize(16);
        search.setTypeface(null, Typeface.BOLD);
        search.setTextColor(BACKGROUND);
        search.setAllCaps(false);
        search.setPadding(dp(12), dp(12), dp(12), dp(12));
        search.setBackground(rounded(SAND, 16));

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
        buttonParams.topMargin = dp(20);
        card.addView(search, buttonParams);

        // Подсказка
        TextView info = new TextView(this);
        info.setText("Сейчас поиск работает через DriveMusic. " +
                "Другие источники добавим на следующих этапах.");
        info.setTextSize(13);
        info.setTextColor(MUTED);
        info.setPadding(0, dp(18), 0, 0);
        card.addView(info);

        // Информация внизу экрана
        TextView footer = new TextView(this);
        footer.setText("VOICE  •  ВАША МУЗЫКАЛЬНАЯ БИБЛИОТЕКА");
        footer.setTextSize(10);
        footer.setLetterSpacing(0.06f);
        footer.setTextColor(MUTED);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(28), 0, 0);
        layout.addView(footer);

        // Существующая логика поиска
        search.setOnClickListener(v -> {
            String query = (artist.getText().toString() + " " +
                    track.getText().toString()).trim();

            if (query.isEmpty()) {
                Toast.makeText(this, "Введи исполнителя или трек",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            ClipboardManager clipboard =
                    (ClipboardManager) getSystemService(
                            Context.CLIPBOARD_SERVICE);

            clipboard.setPrimaryClip(
                    ClipData.newPlainText("Поиск DriveMusic", query));

            Toast.makeText(this, "Запрос скопирован",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://ru.drivemusic.me/"));

            startActivity(intent);
        });

        setContentView(scroll);
    }

    // Перевод размеров из dp в пиксели
    private int dp(int value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density);
    }

    // Создание скруглённого фона
    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(radius));
        return shape;
    }
}
