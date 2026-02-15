package com.ninjajumperadventures.maakdevp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextLastServiceKM, editTextCurrentKM;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textServiceDueKMResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLastServiceKM = findViewById(R.id.editTextLastServiceKM);
        editTextCurrentKM = findViewById(R.id.editTextCurrentKM);
        btnCalculate = findViewById(R.id.btnCalculateServiceDueKM);
        btnCopy = findViewById(R.id.btnCopyServiceDueKM);
        btnShare = findViewById(R.id.btnShareServiceDueKM);
        btnReset = findViewById(R.id.btnResetServiceDueKM);
        resultCard = findViewById(R.id.resultCardServiceDueKM);
        textServiceDueKMResult = findViewById(R.id.textServiceDueKMResult);

        resultCard.setVisibility(View.VISIBLE);
        textServiceDueKMResult.setText("KM since service will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateServiceDueKM();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateServiceDueKM() {
        String lastStr = editTextLastServiceKM.getText().toString().trim();
        String currStr = editTextCurrentKM.getText().toString().trim();

        if (lastStr.isEmpty() || currStr.isEmpty()) {
            Toast.makeText(this, "Enter last service KM and current KM.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int last = Integer.parseInt(lastStr);
            int curr = Integer.parseInt(currStr);

            if (last < 0 || curr < 0) {
                resultText = "KM values must be ≥ 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                int sinceService = curr - last;
                if (sinceService < 0) sinceService = 0;
                resultText = "KM Since Service: " + sinceService;
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textServiceDueKMResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textServiceDueKMResult.setText("KM since service will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ServiceDueKM Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextLastServiceKM.setText("");
        editTextCurrentKM.setText("");
        resultText = "";
        textServiceDueKMResult.setText("KM since service will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}