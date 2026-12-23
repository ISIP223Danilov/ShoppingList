package com.example.pr_Danilov;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    public static final String EXTRA_PRODUCT = "extra_product";
    public static final String EXTRA_COST = "extra_cost";
    public static final String EXTRA_ANSWER = "extra_answer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvProduct = findViewById(R.id.tvProduct);
        TextView tvCost = findViewById(R.id.tvCost);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnBack = findViewById(R.id.btnBack);

        String product = getIntent().getStringExtra(EXTRA_PRODUCT);
        double cost = getIntent().getDoubleExtra(EXTRA_COST, 0.0);

        tvProduct.setText(getString(R.string.second_product_format,
                product != null ? product : ""));
        tvCost.setText(getString(R.string.second_cost_format, cost));

        btnConfirm.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra(EXTRA_ANSWER, getString(R.string.second_confirmed));
            setResult(RESULT_OK, data);
            finish();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}