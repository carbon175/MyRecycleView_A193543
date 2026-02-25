package com.example.myrecycleview_a193543;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ItemDetailActivity extends AppCompatActivity {
    Button btnMinus,btnAdd,btnMinus2,btnAdd2,btnMinus3,btnAdd3,btnClear;
    TextView tvPercent,tvPercent2,tvPercent3;
    int percent,percent2,percent3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);
        btnMinus = findViewById(R.id.btn_minus);
        btnMinus2 = findViewById(R.id.btn_minus2);
        btnMinus3 = findViewById(R.id.btn_minus3);
        btnClear=findViewById(R.id.btn_clear);
        btnAdd = findViewById(R.id.btn_add);
        btnAdd2 = findViewById(R.id.btn_add2);
        btnAdd3 = findViewById(R.id.btn_add3);
        tvPercent=findViewById(R.id.tv_percent);
        tvPercent2=findViewById(R.id.tv_percent2);
        tvPercent3=findViewById(R.id.tv_percent3);

        Intent intent2 = getIntent();
        TextView tvName = findViewById(R.id.tv_item_name_detail);
        tvName.setText(intent2.getStringExtra("itemName"));

        percent = 0;
        percent2 = 0;
        percent3=0;

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent += 25;
                if (percent > 100)
                    percent = 100;
                tvPercent.setText(percent + "%");
            }
        });
        btnAdd2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent2 += 25;
                if (percent2 > 100)
                    percent2 = 100;
                tvPercent2.setText(percent2 + "%");
            }
        });
        btnAdd3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent3 += 1;
                tvPercent3.setText(percent3 + "");
            }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent -= 25;
                if (percent < 0)
                    percent = 0;
                tvPercent.setText(percent + "%");
            }
        });
        btnMinus2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent2 -= 25;
                if (percent2 < 0)
                    percent2 = 0;
                tvPercent2.setText(percent2 + "%");
            }
        });
        btnMinus3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent3 -= 1;
                if (percent3 < 0)
                    percent3 = 0;
                tvPercent3.setText(percent3 + "");
            }
        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                percent=percent2=percent3=0;
                tvPercent.setText(percent + "%");
                tvPercent2.setText(percent2 + "%");
                tvPercent3.setText(percent3 + "");
            }
        });
    }

}
