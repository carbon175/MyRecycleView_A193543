package com.example.myrecycleview_a193543;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class PastaDetailActivity extends AppCompatActivity {

    Button btnMinus1,btnAdd1,btnClearPasta;
    TextView tvQuantityPasta;
    int quantityPasta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pasta_detail);
        btnMinus1 = findViewById(R.id.btn_minus_pasta);
        btnAdd1 = findViewById(R.id.btn_add_pasta);
        btnClearPasta=findViewById(R.id.btn_clear_pasta);
        tvQuantityPasta=findViewById(R.id.tv_pasta_quantity);

        Intent intent3 = getIntent();
        TextView tvName = findViewById(R.id.tv_pasta_name_detail);
        tvName.setText(intent3.getStringExtra("itemName"));
        quantityPasta=0;

        btnMinus1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityPasta -= 1;
                if (quantityPasta < 0)
                    quantityPasta = 0;
                tvQuantityPasta.setText(""+quantityPasta);
            }
        });
        btnAdd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityPasta += 1;
                if(quantityPasta>10)
                    quantityPasta = 10;
                tvQuantityPasta.setText(""+quantityPasta);
            }
        });

        btnClearPasta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantityPasta=0;
                tvQuantityPasta.setText(""+quantityPasta);
            }
        });
    }
}