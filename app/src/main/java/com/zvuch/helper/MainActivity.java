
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
import android.view.View;
import android.widget.*;
import android.widget.FrameLayout;

public class MainActivity extends Activity {

    EditText artist, track;

    final int BACKGROUND = Color.rgb(31, 32, 35);
    final int CARD = Color.rgb(43, 44, 48);
    final int FIELD = Color.rgb(54, 55, 60);
    final int SAND = Color.rgb(211, 183, 143);
    final int TEXT = Color.rgb(244, 240, 233);
    final int MUTED = Color.rgb(174, 169, 160);

    FrameLayout contentArea;
    TextView searchTab, libraryTab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);

        // Главный контейнер приложения
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BACKGROUND);

        // Область экранов
        contentArea = new FrameLayout(this);

        LinearLayout.LayoutParams contentParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0, 1);

        root.addView(contentArea, contentParams);

        // Создаём оба экрана
        contentArea.addView(createSearchScreen());
        contentArea.addView(createLibraryScreen());

        contentArea.getChildAt(1).setVisibility(View.GONE);

        // Нижняя панель навигации
        LinearLayout navigation = new LinearLayout(this);
        navigation.setOrientation(LinearLayout.HORIZONTAL);
        navigation.setPadding(dp(12), dp(10), dp(12), dp(10));
        navigation.setBackgroundColor(CARD);

        searchTab = createTab("Поиск");
        libraryTab = createTab("Библиотека");

        navigation.addView(searchTab,
                new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1));

        navigation.addView(libraryTab,
                new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1));

        root.addView(navigation);

        searchTab.setOnClickListener(v -> showScreen(0));
        libraryTab.setOnClickListener(v -> showScreen(1));

        showScreen(0);

        setContentView(root);
    }

    // Экран поиска
    private ScrollView createSearchScreen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(dp(24), dp(36), dp(24), dp(32));

        scroll.addView(layout);

        TextView title = new TextView(this);
        title.setText("VOICE");
        title.setTextSize(32);
        title.setLetterSpacing(0.12f);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(TEXT);
        layout.addView(title);

        TextView slogan = new TextView(this);
        slogan.setText("Ваш личный дворецкий\nв мире музыки");
        slogan.setTextSize(16);
        slogan.setTextColor(MUTED);
        slogan.setPadding(0, dp(8), 0, dp(32));
        layout.addView(slogan);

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

        artist = new EditText(this);
        artist.setSingleLine(true);
        artist.setTextSize(16);
        artist.setTextColor(TEXT);
        artist.setHintTextColor(MUTED);
        artist.setHint("Исполнитель");
        artist.setPadding(dp(16), dp(14), dp(16), dp(14));
        artist.setBackground(rounded(FIELD, 14));
        card.addView(artist);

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

        TextView info = new TextView(this);
        info.setText("Сейчас поиск работает через DriveMusic. " +
                "Другие источники добавим на следующих этапах.");
        info.setTextSize(13);
        info.setTextColor(MUTED);
        info.setPadding(0, dp(18), 0, 0);
        card.addView(info);

        TextView footer = new TextView(this);
        footer.setText("VOICE  •  ВАША МУЗЫКАЛЬНАЯ БИБЛИОТЕКА");
        footer.setTextSize(10);
        footer.setLetterSpacing(0.06f);
        footer.setTextColor(MUTED);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(28), 0, 0);
        layout.addView(footer);

        // Логика поиска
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

        return scroll;
    }

    // Экран библиотеки
    private LinearLayout createLibraryScreen() {

        LinearLayout library = new LinearLayout(this);
        library.setOrientation(LinearLayout.VERTICAL);
        library.setGravity(Gravity.CENTER);
        library.setPadding(dp(28), dp(24), dp(28), dp(24));
        library.setBackgroundColor(BACKGROUND);

        TextView section = new TextView(this);
        section.setText("ТВОЯ КОЛЛЕКЦИЯ");
        section.setTextSize(12);
        section.setLetterSpacing(0.14f);
        section.setTypeface(null, Typeface.BOLD);
        section.setTextColor(SAND);
        section.setGravity(Gravity.CENTER);
        library.addView(section);

        TextView title = new TextView(this);
        title.setText("Библиотека");
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(TEXT);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(14), 0, dp(12));
        library.addView(title);

        TextView message = new TextView(this);
        message.setText("Здесь будет твоя музыка.\n\n" +
                "Сохраняй любимые композиции,\n" +
                "чтобы они всегда были под рукой.");
        message.setTextSize(15);
        message.setTextColor(MUTED);
        message.setGravity(Gravity.CENTER);
        library.addView(message);

        TextView status = new TextView(this);
        status.setText("БИБЛИОТЕКА ПОКА ПУСТА");
        status.setTextSize(11);
        status.setTextColor(SAND);
        status.setGravity(Gravity.CENTER);
        status.setPadding(dp(18), dp(12), dp(18), dp(12));
        status.setBackground(rounded(CARD, 14));

        LinearLayout.LayoutParams statusParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        statusParams.topMargin = dp(28);
        library.addView(status, statusParams);

        return library;
    }

    // Создание вкладки
    private TextView createTab(String name) {

        TextView tab = new TextView(this);
        tab.setText(name);
        tab.setTextSize(14);
        tab.setTypeface(null, Typeface.BOLD);
        tab.setGravity(Gravity.CENTER);
        tab.setPadding(dp(12), dp(14), dp(12), dp(14));

        return tab;
    }

    // Переключение экранов
    private void showScreen(int screen) {

        contentArea.getChildAt(0).setVisibility(
                screen == 0 ? View.VISIBLE : View.GONE);

        contentArea.getChildAt(1).setVisibility(
                screen == 1 ? View.VISIBLE : View.GONE);

        searchTab.setTextColor(screen == 0 ? SAND : MUTED);
        libraryTab.setTextColor(screen == 1 ? SAND : MUTED);

        searchTab.setBackground(
                rounded(screen == 0 ? FIELD : CARD, 14));

        libraryTab.setBackground(
                rounded(screen == 1 ? FIELD : CARD, 14));
    }

    // Размеры в dp
    private int dp(int value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density);
    }

    // Скруглённые фоны
    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(radius));
        return shape;
    }
}
