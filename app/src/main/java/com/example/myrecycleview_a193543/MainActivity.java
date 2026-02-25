package com.example.myrecycleview_a193543;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.myrecycleview_a193543.adapter.ItemRecyclerViewAdapter;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    LinearLayoutManager linearLayoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        linearLayoutManager = new LinearLayoutManager(MainActivity.this);
        recyclerView.setLayoutManager((linearLayoutManager));

        Toolbar toolbar = findViewById(R.id.toolbar_main);
        setSupportActionBar(toolbar);


        List<Item> allItemInfo = getAllItemInfo();
        ItemRecyclerViewAdapter itemRecyclerViewAdapter = new ItemRecyclerViewAdapter(MainActivity.this, allItemInfo);
        recyclerView.setAdapter(itemRecyclerViewAdapter);
    }
    private List<Item> getAllItemInfo() {
        List<Item> allItem = new ArrayList<Item>();
        allItem.add(new Item("Chocolate Mousse Cake",R.drawable.chocolate));
        allItem.add(new Item("Matcha Redbean Mousse Cake",R.drawable.matcha));
        allItem.add(new Item("Lychee Rose Mille Crepe Cake",R.drawable.lychee));
        allItem.add(new Item("Blueberry Cheesecake",R.drawable.blueberry));
        allItem.add(new Item("Pistachio Basque Cheesecake",R.drawable.pistachio));
        allItem.add(new Item("Salted Caramel Mousse Cake",R.drawable.salted));
        allItem.add(new Item("Avocado Latte",R.drawable.avocado));
        allItem.add(new Item("Cheese Latte",R.drawable.cheese));
        allItem.add(new Item("Coconut Latte",R.drawable.coconut));
        allItem.add(new Item("Rose Latte",R.drawable.rose));
        allItem.add(new Item("Vanilla Latte",R.drawable.vanilla));
        allItem.add(new Item("Mint Latte",R.drawable.mint));
        allItem.add(new Item("Cheesy Shrimp Alfredo Pasta",R.drawable.pasta1));
        allItem.add(new Item("Black Pepper Chicken Pasta",R.drawable.pasta2));
        allItem.add(new Item("Spicy Creamy Shrimp Pasta",R.drawable.pasta3));
        allItem.add(new Item("Cheesy Bacon Mushroom Pasta",R.drawable.pasta4));

        return allItem;
    }
}