package com.ultrapromini.fuelcompare;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMileageA, editTextMileageB;
    private AppCompatButton btnCompare, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFuelCompareResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMileageA = findViewById(R.id.editTextMileageA);
        editTextMileageB = findViewById(R.id.editTextMileageB);
        btnCompare = findViewById(R.id.btnCompareFuel);
        btnCopy = findViewById(R.id.btnCopyFuelCompare);
        btnShare = findViewById(R.id.btnShareFuelCompare);
        btnReset = findViewById(R.id.btnResetFuelCompare);
        resultCard = findViewById(R.id.resultCardFuelCompare);
        textFuelCompareResult = findViewById(R.id.textFuelCompareResult);

        resultCard.setVisibility(View.VISIBLE);
        textFuelCompareResult.setText("Better mileage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCompare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareMileage();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void compareMileage() {
        String mileageAStr = editTextMileageA.getText().toString().trim();
        String mileageBStr = editTextMileageB.getText().toString().trim();

        if (mileageAStr.isEmpty() || mileageBStr.isEmpty()) {
            Toast.makeText(this, "Enter both mileage values.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double mileageA = Double.parseDouble(mileageAStr);
            double mileageB = Double.parseDouble(mileageBStr);

            if (mileageA < 0 || mileageB < 0) {
                resultText = "Mileage must be non-negative.";
            } else if (mileageA > mileageB) {
                resultText = "Better mileage: A (" + String.format("%.2f", mileageA) + " > " + String.format("%.2f", mileageB) + ")";
            } else if (mileageB > mileageA) {
                resultText = "Better mileage: B (" + String.format("%.2f", mileageB) + " > " + String.format("%.2f", mileageA) + ")";
            } else {
                resultText = "Both mileages are equal: " + String.format("%.2f", mileageA);
            }
            textFuelCompareResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FuelCompare Result", resultText);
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
        editTextMileageA.setText("");
        editTextMileageB.setText("");
        resultText = "";
        textFuelCompareResult.setText("Better mileage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}