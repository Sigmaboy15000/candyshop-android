package com.example.candyshop.adapters;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.candyshop.R;
import com.example.candyshop.models.CartManager;
import com.example.candyshop.models.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    List<Product> products;

    public ProductAdapter(List<Product> products) {
        this.products = products;
    }

    public void setProducts(List<Product> products){
        this.products = products;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Product product = products.get(position);

        holder.name.setText(product.getName());
        holder.description.setText(product.Description_product);
        holder.price.setText(product.getPrice() + " ₽");
        Glide.with(holder.itemView.getContext())
                .load(product.image_url)
                .into(holder.productImage);
        holder.addToCartButton.setOnClickListener(v -> {

            CartManager.addToCart(product);

            Toast.makeText(v.getContext(),
                    "Добавлено в корзину",
                    Toast.LENGTH_SHORT).show();

        });

    }

    @Override
    public int getItemCount() {

        if(products == null) return 0;
        return products.size();

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name;
        TextView description;
        TextView price;
        Button addToCartButton;
        ImageView productImage;
        public ViewHolder(View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.productName);
            description = itemView.findViewById(R.id.productDescription);
            price = itemView.findViewById(R.id.productPrice);
            addToCartButton = itemView.findViewById(R.id.addToCartButton);
            productImage = itemView.findViewById(R.id.productImage);
        }
    }
}