
package com.capri.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONObject;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {

    private static final String CHAT_URL =
        "https://capri-ai-server.kotlarovoleg777.workers.dev/";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private LinearLayout messages;
    private EditText input;
    private Button send;
    private ScrollView scroll;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(20, 20, 20, 20);
        root.setBackgroundColor(Color.rgb(12, 8, 20));

        TextView title = new TextView(this);
        title.setText("CAPRI 💜");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(180, 80, 255));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(1);
        scroll.addView(messages);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        input = new EditText(this);
        input.setHint("Напиши Капри...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        root.addView(input);

        send = new Button(this);
        send.setText("ОТПРАВИТЬ");
        root.addView(send);

        send.setOnClickListener(v -> sendMessage());

        setContentView(root);
        addMessage("Капри: Эй, choom! Я здесь 💜");
    }

    private void sendMessage() {
        String text = input.getText().toString().trim();
        if (text.isEmpty()) return;

        addMessage("Ты: " + text);
        input.setText("");
        send.setEnabled(false);

        executor.execute(() -> {
            String reply;
            try {
                reply = askCapri(text);
            } catch (Exception e) {
                reply = "Не удалось связаться с сервером. Проверь настройки API. 💜";
            }

            final String result = reply;
            runOnUiThread(() -> {
                addMessage("Капри: " + result);
                send.setEnabled(true);
            });
        });
    }

    private String askCapri(String message) throws Exception {
        HttpURLConnection c = null;

        try {
            URL url = new URL(CHAT_URL);
            c = (HttpURLConnection) url.openConnection();
            c.setRequestMethod("POST");
            c.setConnectTimeout(20000);
            c.setReadTimeout(60000);
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json");

            JSONObject body = new JSONObject();
            body.put("message", message);

            try (OutputStream out = c.getOutputStream()) {
                out.write(body.toString().getBytes(StandardCharsets.UTF_8));
            }

            int status = c.getResponseCode();
            InputStream stream = status >= 200 && status < 300
                ? c.getInputStream() : c.getErrorStream();

            if (stream == null) throw new Exception("Нет ответа сервера");

            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] data = new byte[4096];
            int n;

            while ((n = stream.read(data)) != -1) {
                buffer.write(data, 0, n);
            }
            stream.close();

            JSONObject response = new JSONObject(
                buffer.toString("UTF-8")
            );

            if (status < 200 || status >= 300) {
                throw new Exception(response.optString("error", "API error"));
            }

            return response.getString("reply");

        } finally {
            if (c != null) c.disconnect();
        }
    }

    private void addMessage(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextColor(Color.WHITE);
        view.setTextSize(16);
        view.setPadding(10, 15, 10, 15);
        messages.addView(view);
        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
