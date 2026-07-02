package com.example.stylenest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ProductDetailActivity extends AppCompatActivity {

    private Product product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        String productId = getIntent().getStringExtra("product_id");
        
        // Find product by ID
        for (Product p : StyleNestData.getSampleProducts()) {
            if (p.getId().equals(productId)) {
                product = p;
                break;
            }
        }

        if (product == null) {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvPrice = findViewById(R.id.tv_detail_price);
        TextView tvDesc = findViewById(R.id.tv_detail_description);
        ImageView ivImage = findViewById(R.id.iv_detail_image);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);

        tvName.setText(product.getName());
        tvPrice.setText(String.format(Locale.US, "Ksh.%,.0f", product.getPrice()));
        tvDesc.setText(product.getDescription());
        if (product.getImageResId() != 0) {
            ivImage.setImageResource(product.getImageResId());
        }

        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(product, "M"); // Default size M for now
            Toast.makeText(this, product.getName() + " added to cart", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }
}
