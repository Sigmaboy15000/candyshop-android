package com.example.candyshop.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import androidx.recyclerview.widget.RecyclerView;

import com.example.candyshop.R;
import com.example.candyshop.models.CartItem;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder>{

    List<CartItem> items;
    Runnable updateTotal;
    public CartAdapter(List<CartItem> items, Runnable updateTotal) {
        this.items = items;
        this.updateTotal = updateTotal;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        CartItem item = items.get(position);

        holder.name.setText(item.name);
        holder.price.setText("Цена: " + (item.price * item.quantity) + " ₽");
        holder.quantity.setText(String.valueOf(item.quantity));

        Glide.with(holder.itemView.getContext())
                .load(item.image_url)
                .into(holder.cartImage);

        holder.btnPlus.setOnClickListener(v -> {
            item.quantity++;
            notifyItemChanged(position);
            updateTotal.run();
        });

        holder.btnMinus.setOnClickListener(v -> {
            if(item.quantity > 1){
                item.quantity--;
                notifyItemChanged(position);
                updateTotal.run();
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            items.remove(position);
            notifyItemRemoved(position);
            updateTotal.run();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder{

        TextView name;
        TextView price;
        TextView quantity;
        ImageView cartImage;

        Button btnPlus;
        Button btnMinus;
        Button btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.cartProductName);
            price = itemView.findViewById(R.id.cartProductPrice);
            quantity = itemView.findViewById(R.id.cartProductQuantity);
            cartImage = itemView.findViewById(R.id.cartImage);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}