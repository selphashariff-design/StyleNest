package com.example.stylenest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvAllProducts;
    private ProductAdapter productAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvAllProducts = view.findViewById(R.id.rv_featured);

        setupAllProducts();

        return view;
    }

    private void setupAllProducts() {
        List<Product> allProducts = StyleNestData.getSampleProducts();

        productAdapter = new ProductAdapter(allProducts);
        // Using GridLayout to show items in a professional grid
        rvAllProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rvAllProducts.setAdapter(productAdapter);
    }
}
