package com.example.myrecycleview_a193543;

import androidx.appcompat.app.AppCompatActivity;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class CakeDetailActivity extends AppCompatActivity {
    Button btnMinus1,btnAdd1,btnMinus2,btnAdd2,btnClearCake;
    TextView tvQuantityCake,tvQuantityCandle;
    int quantityCake,quantityCandle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cake_detail);
        btnMinus1 = findViewById(R.id.btn_minus_cake);
        btnAdd1 = findViewById(R.id.btn_add_cake);
        btnMinus2=findViewById(R.id.btn_minus_candle);
        btnAdd2=findViewById(R.id.btn_add_candle);
        btnClearCake=findViewById(R.id.btn_clear_cake);
        tvQuantityCake=findViewById(R.id.tv_cake_quantity);
        tvQuantityCandle=findViewById(R.id.tv_candle_quantity);

        Intent intent = getIntent();
        TextView tvName = findViewById(R.id.tv_cake_name_detail);
        tvName.setText(intent.getStringExtra("itemName"));
        quantityCake=0;
        quantityCandle=0;

        btnMinus1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityCake -= 1;
                if (quantityCake < 0)
                    quantityCake = 0;
                tvQuantityCake.setText(""+quantityCake);
            }
        });
        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityCake += 1;
                if(quantityCake>10)
                    quantityCake = 10;
                tvQuantityCake.setText(""+quantityCake);
            }
        });
        btnMinus2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityCandle -= 1;
                if (quantityCandle < 0)
                    quantityCandle = 0;
                tvQuantityCandle.setText(""+quantityCandle);
            }
        });
        btnAdd2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityCandle += 1;
                if(quantityCandle>10)
                    quantityCandle=10;
                tvQuantityCandle.setText(""+quantityCandle);
            }
        });
        btnClearCake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityCandle=0;
                quantityCake=0;
                tvQuantityCandle.setText(""+quantityCandle);
                tvQuantityCake.setText(""+quantityCake);
            }
        });
    }
}