package com.example.myrecycleview_a193543.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myrecycleview_a193543.CakeDetailActivity;
import com.example.myrecycleview_a193543.Item;
import com.example.myrecycleview_a193543.ItemDetailActivity;
import com.example.myrecycleview_a193543.PastaDetailActivity;
import com.example.myrecycleview_a193543.R;

public class ItemRecyclerViewAdapter extends RecyclerView.Adapter<ItemRecyclerViewAdapter.ItemViewHolder>{

    public List <Item> itemList;
    private Context context;
    boolean same=true;

    public ItemRecyclerViewAdapter(Context context, List<Item>itemList){
        this.context=context;
        this.itemList=itemList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item_row = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_row,null);
        ItemViewHolder itemVH = new ItemViewHolder(item_row);
        return itemVH;
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        holder.tvItemName.setText(itemList.get(position).getName());
        holder.imgViewItemImage.setImageResource(itemList.get(position).getImage());

    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
        public TextView tvItemName;
        public ImageView imgViewItemImage;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            imgViewItemImage = itemView.findViewById(R.id.img_item);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            Toast.makeText(v.getContext(), "Item Name: " + itemList.get(getAdapterPosition()).getName(), Toast.LENGTH_SHORT).show();
            if (itemList.get(getAdapterPosition()).getName().equals("Chocolate Mousse Cake")||itemList.get(getAdapterPosition()).getName().equals("Matcha Redbean Mousse Cake")||itemList.get(getAdapterPosition()).getName().equals("Lychee Rose Mille Crepe Cake")||itemList.get(getAdapterPosition()).getName().equals("Blueberry Cheesecake")||itemList.get(getAdapterPosition()).getName().equals("Pistachio Basque Cheesecake")||itemList.get(getAdapterPosition()).getName().equals("Salted Caramel Mousse Cake")) {
                Intent intent = new Intent(v.getContext(), CakeDetailActivity.class);
                intent.putExtra("itemName", itemList.get(getAdapterPosition()).getName());
                v.getContext().startActivity(intent);
            }
            else if(itemList.get(getAdapterPosition()).getName().equals("Cheesy Shrimp Alfredo Pasta")||itemList.get(getAdapterPosition()).getName().equals("Black Pepper Chicken Pasta")||itemList.get(getAdapterPosition()).getName().equals("Spicy Creamy Shrimp Pasta")||itemList.get(getAdapterPosition()).getName().equals("Cheesy Bacon Mushroom Pasta")){
                Intent intent3 = new Intent(v.getContext(), PastaDetailActivity.class);
                intent3.putExtra("itemName", itemList.get(getAdapterPosition()).getName());
                v.getContext().startActivity(intent3);
            }
            else {
                Intent intent2 = new Intent(v.getContext(), ItemDetailActivity.class);
                intent2.putExtra("itemName", itemList.get(getAdapterPosition()).getName());
                v.getContext().startActivity(intent2);
            }
        }
    }
}
