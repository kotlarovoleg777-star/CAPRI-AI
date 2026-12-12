package com.capri.ai;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.content.*;
import org.json.*;
import java.net.*;
import java.io.*;

public class MainActivity extends Activity {

    LinearLayout layout, messages;
    EditText input;

    int purple = Color.rgb(180, 80, 255);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setBackgroundColor(Color.rgb(12, 8, 20));
        layout.setPadding(20,20,20,20);

        TextView title = new TextView(this);
        title.setText("CAPRI 💜");
        title.setTextSize(28);
        title.setTextColor(purple);
        title.setGravity(17);
        layout.addView(title);

        ScrollView scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(1);
        scroll.addView(messages);
        layout.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        input = new EditText(this);
        input.setHint("Напиши Капри...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        layout.addView(input);

        Button send = new Button(this);
        send.setText("ОТПРАВИТЬ");
        send.setTextColor(purple);
        layout.addView(send);

        send.setOnClickListener(v -> {
            String text = input.getText().toString().trim();
            if(!text.isEmpty()) {
                addMessage("Ты: " + text);
                input.setText("");
                addMessage("Капри: Эй, choom! Я здесь 💜");
            }
        });

        setContentView(layout);
    }

    void addMessage(String text) {
        TextView message = new TextView(this);
        message.setText(text);
        message.setTextColor(Color.WHITE);
        message.setTextSize(16);
        message.setPadding(10,15,10,15);
        messages.addView(message);
    }
}
