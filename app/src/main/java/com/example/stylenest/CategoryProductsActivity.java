package com.example.stylenest;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CategoryProductsActivity extends AppCompatActivity {

    private RecyclerView rvProducts, rvHighlights;
    private TextView tvHighlightTitle;
    private String currentCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_products);

        currentCategory = getIntent().getStringExtra("category_name");
        
        TextView tvTitle = findViewById(R.id.tv_category_title);
        tvTitle.setText(currentCategory);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        rvProducts = findViewById(R.id.rv_category_products);
        rvHighlights = findViewById(R.id.rv_highlights);
        tvHighlightTitle = findViewById(R.id.tv_highlights_title);

        rvProducts.setLayoutManager(new GridLayoutManager(this, 2));

        setupHighlights();
        showProducts(currentCategory, null);
    }

    private void setupHighlights() {
        Category category = null;
        for (Category c : StyleNestData.getCategories()) {
            if (c.getName().equalsIgnoreCase(currentCategory)) {
                category = c;
                break;
            }
        }

        if (category != null && category.getHighlights() != null && !category.getHighlights().isEmpty()) {
            tvHighlightTitle.setVisibility(View.VISIBLE);
            rvHighlights.setVisibility(View.VISIBLE);
            
            List<Category> highlightCategories = new ArrayList<>();
            highlightCategories.add(new Category("All", 0, null)); // Placeholder icon
            for (String h : category.getHighlights()) {
                highlightCategories.add(new Category(h, 0, null));
            }

            CategoryAdapter highlightAdapter = new CategoryAdapter(highlightCategories, false, h -> {
                if ("All".equals(h.getName())) {
                    showProducts(currentCategory, null);
                } else {
                    showProducts(currentCategory, h.getName());
                }
            });

            rvHighlights.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            rvHighlights.setAdapter(highlightAdapter);
        } else {
            tvHighlightTitle.setVisibility(View.GONE);
            rvHighlights.setVisibility(View.GONE);
        }
    }

    private void showProducts(String category, String subCategory) {
        List<Product> filteredProducts = new ArrayList<>();
        for (Product p : StyleNestData.getSampleProducts()) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                if (subCategory == null || p.getSubCategory().equalsIgnoreCase(subCategory)) {
                    filteredProducts.add(p);
                }
            }
        }
        ProductAdapter adapter = new ProductAdapter(filteredProducts);
        rvProducts.setAdapter(adapter);
    }
}
