package com.example.stylenest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView tvName = view.findViewById(R.id.tv_profile_name);
        TextView tvEmail = view.findViewById(R.id.tv_profile_email);

        tvName.setText("StyleNest plaza");
        tvEmail.setText("selphashariff@gmail.com");

        view.findViewById(R.id.ll_orders).setOnClickListener(v -> 
            showInfoDialog("My Orders", "You have no active orders at the moment."));
            
        view.findViewById(R.id.ll_addresses).setOnClickListener(v -> 
            showInfoDialog("Shipping Info", "Your primary shipping code: SN-KEN-254\nDefault Address: StyleNest Plaza, Nairobi."));
            
        view.findViewById(R.id.ll_payment).setOnClickListener(v -> showPaymentDetails());
        
        view.findViewById(R.id.ll_wishlist).setOnClickListener(v -> 
            showInfoDialog("Wishlist", "Your wishlist is currently empty. Start exploring to add items!"));
            
        view.findViewById(R.id.ll_settings).setOnClickListener(v -> 
            showInfoDialog("Settings", "Account Settings:\n- Notifications: ON\n- Dark Mode: OFF\n- Language: English"));
            
        view.findViewById(R.id.tv_logout).setOnClickListener(v -> logout());

        return view;
    }

    private void showPaymentDetails() {
        String details = "M-PESA PAYMENT DETAILS:\n\n" +
                        "Send Money: 0794646339\n\n" +
                        "Pochi La Biashara: 0794646339\n\n" +
                        "Share confirmation message through SMS on 0794646339 or via WhatsApp on 0794646339";
        
        showInfoDialog("Payment Methods", details);
    }

    private void showInfoDialog(String title, String message) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void logout() {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    // Clear the cart session
                    CartManager.getInstance().clearCart();
                    
                    Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
                    
                    // Close the app/activity
                    if (getActivity() != null) {
                        getActivity().finishAffinity(); // Closes all activities and exits the app
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void showToast(String message) {
        if (getContext() != null) {
            Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
        }
    }
}
