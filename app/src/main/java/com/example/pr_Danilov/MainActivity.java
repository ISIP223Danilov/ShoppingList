package com.example.pr_Danilov;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private EditText etProduct;
    private EditText etQuantity;
    private EditText etPrice;
    private TextView tvResult;

    // Launcher для получения результата со второго экрана (поле класса!)
    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            String answer = result.getData()
                                    .getStringExtra(SecondActivity.EXTRA_ANSWER);
                            if (answer != null) {
                                tvResult.setText(answer);
                            }
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etProduct = findViewById(R.id.etProduct);
        etQuantity = findViewById(R.id.etQuantity);
        etPrice = findViewById(R.id.etPrice);
        tvResult = findViewById(R.id.tvResult);
        ImageView ivIllustration = findViewById(R.id.ivIllustration);

        // Дополнительное событие: клик по иллюстрации
        ivIllustration.setOnClickListener(v ->
                Snackbar.make(findViewById(R.id.mainRoot),
                        R.string.hint_image_click,
                        Snackbar.LENGTH_LONG).show()
        );
    }

    // Один расчёт — одна функция (без дублирования)
    private double calculateCost(int quantity, double price) {
        return quantity * price;
    }

    // Общая проверка ввода: возвращает массив {количество, цена}
    // или null, если есть ошибка (тогда уже показан Snackbar)
    private double[] validateInputs(String product) {
        if (product.isEmpty()) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_empty_product, Snackbar.LENGTH_SHORT).show();
            return null;
        }

        String quantityStr = etQuantity.getText().toString().trim();
        if (quantityStr.isEmpty()) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_empty_quantity, Snackbar.LENGTH_SHORT).show();
            return null;
        }
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_quantity_invalid, Snackbar.LENGTH_SHORT).show();
            return null;
        }
        if (quantity < 1) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_quantity_invalid, Snackbar.LENGTH_SHORT).show();
            return null;
        }

        String priceStr = etPrice.getText().toString().trim();
        if (priceStr.isEmpty()) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_empty_price, Snackbar.LENGTH_SHORT).show();
            return null;
        }
        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_price_invalid, Snackbar.LENGTH_SHORT).show();
            return null;
        }
        if (price <= 0) {
            Snackbar.make(findViewById(R.id.mainRoot),
                    R.string.error_price_invalid, Snackbar.LENGTH_SHORT).show();
            return null;
        }

        return new double[]{quantity, price};
    }

    // Обработчик кнопки "Рассчитать" (android:onClick)
    public void onCalculateClick(View view) {
        String product = etProduct.getText().toString().trim();

        double[] values = validateInputs(product);
        if (values == null) {
            return;
        }

        int quantity = (int) values[0];
        double price = values[1];
        double cost = calculateCost(quantity, price);

        tvResult.setText(getString(R.string.result_format, cost));

        Snackbar.make(findViewById(R.id.mainRoot),
                R.string.snackbar_result, Snackbar.LENGTH_SHORT).show();
    }

    // Обработчик кнопки "Далее" (android:onClick)
    public void onNextClick(View view) {
        String product = etProduct.getText().toString().trim();

        double[] values = validateInputs(product);
        if (values == null) {
            return;
        }

        int quantity = (int) values[0];
        double price = values[1];
        double cost = calculateCost(quantity, price);

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(SecondActivity.EXTRA_PRODUCT, product);
        intent.putExtra(SecondActivity.EXTRA_COST, cost);

        launcher.launch(intent);
    }
}