package net.kdt.pojavlaunch.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import net.kdt.pojavlaunch.R;

public class NoirModAIFragment extends Fragment {

    public static final String TAG = "NoirModAIFragment";

    public NoirModAIFragment() {
        super(R.layout.fragment_noir_mod_ai);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        EditText input = view.findViewById(R.id.noir_ai_input);
        ImageButton send = view.findViewById(R.id.noir_ai_send);
        LinearLayout messages = view.findViewById(R.id.noir_ai_messages);
        ScrollView scroll = view.findViewById(R.id.noir_ai_messages_scroll);

        send.setOnClickListener(v -> {
            String message = input.getText().toString().trim();
            if (message.isEmpty()) return;

            TextView userMessage = new TextView(requireContext());
            userMessage.setText(message);
            userMessage.setTextColor(0xFFFFFFFF);
            userMessage.setTextSize(14);
            userMessage.setPadding(14, 12, 14, 12);
            userMessage.setBackgroundColor(0xFF382052);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);
            params.gravity = android.view.Gravity.END;
            params.topMargin = 12;

            messages.addView(userMessage, params);
            input.setText("");

            scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
        });
    }
}
