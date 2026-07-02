package com.example.stylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CategoriesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categories, container, false);

        RecyclerView rvAllCategories = view.findViewById(R.id.rv_all_categories);
        
        List<Category> categories = StyleNestData.getCategories();

        CategoryAdapter adapter = new CategoryAdapter(categories, true, category -> {
            Intent intent = new Intent(getContext(), CategoryProductsActivity.class);
            intent.putExtra("category_name", category.getName());
            startActivity(intent);
        });

        rvAllCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAllCategories.setAdapter(adapter);

        return view;
    }
}
