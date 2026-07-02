package com.example.stylenest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StyleNestData {
    public static List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("MEN", R.drawable.suit_1, Arrays.asList("Suits", "Shirts", "Shoes")));
        categories.add(new Category("WOMEN", R.drawable.dress_1, Arrays.asList("Dresses", "Shoes")));
        categories.add(new Category("KIDS", R.drawable.oip_16, Arrays.asList("Boys", "Girls")));
        categories.add(new Category("ACCESSORIES", R.drawable.watch_1, Arrays.asList("Watches", "Wallets", "Handbags", "Bangles")));
        return categories;
    }

    public static List<Product> getSampleProducts() {
        List<Product> products = new ArrayList<>();
        
        // MEN - Suits
        products.add(new Product("m_s1", "Executive Men's Suit", "MEN", "Suits", 19500.00, R.drawable.suit_1, "Tailored for success and comfort."));
        products.add(new Product("m_s2", "Slim Fit Navy Suit", "MEN", "Suits", 17500.00, R.drawable.suit_2, "Modern look for any formal event."));
        products.add(new Product("m_s3", "Classic Grey Suit", "MEN", "Suits", 16800.00, R.drawable.suit_3, "A timeless professional choice."));
        products.add(new Product("m_s4", "Premium Wool Suit", "MEN", "Suits", 19900.00, R.drawable.suit_4, "High-quality wool for superior feel."));
        products.add(new Product("m_s5", "Modern Fit Blazer", "MEN", "Suits", 12500.00, R.drawable.suit_5, "Versatile blazer for smart-casual wear."));
        products.add(new Product("m_s6", "Formal Black Trousers", "MEN", "Suits", 6500.00, R.drawable.suit_6, "Sharp black trousers for formal attire."));
        
        // MEN - Shirts
        products.add(new Product("m_sh1", "Cotton Formal Shirt", "MEN", "Shirts", 5500.00, R.drawable.shirt_new_1, "Classic cotton shirt for daily wear."));
        products.add(new Product("m_sh2", "Slim Fit Oxford", "MEN", "Shirts", 6200.00, R.drawable.shirt_new_2, "Refined oxford shirt for a slim look."));
        products.add(new Product("m_sh3", "Casual Denim Shirt", "MEN", "Shirts", 7500.00, R.drawable.shirt_new_3, "Stylish denim shirt for a rugged look."));
        products.add(new Product("m_sh4", "Linen Summer Shirt", "MEN", "Shirts", 5800.00, R.drawable.shirt_new_4, "Cool and breathable linen for summer."));
        products.add(new Product("m_sh5", "Checked Pattern Shirt", "MEN", "Shirts", 6400.00, R.drawable.shirt_new_5, "Trendy checked pattern for a modern feel."));
        products.add(new Product("m_sh6", "Business White Shirt", "MEN", "Shirts", 6900.00, R.drawable.shirt_new_6, "Crisp white shirt for professional use."));

        // MEN - Shoes
        products.add(new Product("m_so1", "Premium Leather Loafers", "MEN", "Shoes", 12500.00, R.drawable.oip_7, "Elegant leather loafers for formal occasions."));
        products.add(new Product("m_so2", "Classic Brown Oxfords", "MEN", "Shoes", 14500.00, R.drawable.oip_8, "Timeless brown oxfords for a sharp look."));
        products.add(new Product("m_so3", "Modern Suede Boots", "MEN", "Shoes", 16800.00, R.drawable.oip_9, "Stylish suede boots for a versatile wardrobe."));
        products.add(new Product("m_so4", "Casual Fashion Sneakers", "MEN", "Shoes", 9500.00, R.drawable.oip_10, "Comfortable sneakers for daily wear."));
        products.add(new Product("m_so5", "Italian Style Dress Shoes", "MEN", "Shoes", 18500.00, R.drawable.download_1, "Exquisite Italian style shoes for luxury."));
        products.add(new Product("m_so6", "Urban Streetwear Sneakers", "MEN", "Shoes", 8900.00, R.drawable.download_2, "Modern urban sneakers for the trendy look."));

        // WOMEN - Dresses
        products.add(new Product("w_d1", "Evening Silk Dress", "WOMEN", "Dresses", 14500.00, R.drawable.dress_2, "Beautifully crafted silk dress for special evenings."));
        products.add(new Product("w_d2", "Summer Sundress", "WOMEN", "Dresses", 6800.00, R.drawable.dress_3, "Light and airy dress for sunny days."));
        products.add(new Product("w_d3", "Floral Maxi Dress", "WOMEN", "Dresses", 12500.00, R.drawable.dress_4, "Elegant floral patterns for a feminine touch."));
        products.add(new Product("w_d4", "Cocktail Dress", "WOMEN", "Dresses", 15800.00, R.drawable.dress_5, "Stunning cocktail dress for any event."));
        products.add(new Product("w_d5", "Party Wear Dress", "WOMEN", "Dresses", 11200.00, R.drawable.dress_6, "Trendy party dress for high fashion."));
        products.add(new Product("w_d6", "Boho Mini Dress", "WOMEN", "Dresses", 8900.00, R.drawable.dress_8, "Bohemian style for a casual yet chic look."));
        products.add(new Product("w_d7", "Cotton Sundress", "WOMEN", "Dresses", 7500.00, R.drawable.dress_9, "Natural cotton for maximum comfort."));
        products.add(new Product("w_d8", "Lace Midi Dress", "WOMEN", "Dresses", 13200.00, R.drawable.dress_10, "Intricate lace details for an elegant finish."));

        // WOMEN - Shoes
        products.add(new Product("w_so1", "Elegant Heel Pump", "WOMEN", "Shoes", 7500.00, R.drawable.oip_11, "Classic heel pump with a sophisticated finish."));
        products.add(new Product("w_so2", "Designer Stiletto", "WOMEN", "Shoes", 15500.00, R.drawable.oip_12, "Luxury designer stiletto for high fashion."));
        products.add(new Product("w_so3", "Chic Block Heel", "WOMEN", "Shoes", 9800.00, R.drawable.oip_13, "Comfortable yet chic block heel for any occasion."));
        products.add(new Product("w_so4", "Pointed Toe Flat", "WOMEN", "Shoes", 6500.00, R.drawable.oip_14, "Elegant pointed toe flat for professional wear."));
        products.add(new Product("w_so5", "Strappy Evening Sandal", "WOMEN", "Shoes", 11200.00, R.drawable.oip_23, "Beautiful strappy sandal for evening events."));
        products.add(new Product("w_so6", "Slingback Kitten Heel", "WOMEN", "Shoes", 8900.00, R.drawable.oip_24, "Graceful slingback kitten heel for a vintage look."));
        products.add(new Product("w_so7", "Platform Fashion Shoe", "WOMEN", "Shoes", 13500.00, R.drawable.oip_25, "Bold platform fashion shoe to make a statement."));

        // KIDS - Girls
        products.add(new Product("k_g1", "Floral Party Dress", "KIDS", "Girls", 3500.00, R.drawable.oip_15, "Beautiful floral dress for little girls."));
        products.add(new Product("k_g2", "Pink Princess Dress", "KIDS", "Girls", 4200.00, R.drawable.oip_16, "Elegant pink dress for special occasions."));
        products.add(new Product("k_g3", "Summer Cotton Dress", "KIDS", "Girls", 2800.00, R.drawable.oip_17, "Light and comfortable cotton dress."));
        products.add(new Product("k_g4", "Polka Dot Party Dress", "KIDS", "Girls", 3800.00, R.drawable.oip_18, "Cute polka dot dress for parties."));
        products.add(new Product("k_g5", "Yellow Lace Dress", "KIDS", "Girls", 3600.00, R.drawable.oip_19, "Bright yellow dress with lace details."));
        products.add(new Product("k_g6", "Casual Striped Dress", "KIDS", "Girls", 2500.00, R.drawable.oip_20, "Everyday striped dress for girls."));
        products.add(new Product("k_g7", "Elegant White Gown", "KIDS", "Girls", 5500.00, R.drawable.oip_21, "Graceful white gown for formal events."));
        products.add(new Product("k_g8", "Festive Red Dress", "KIDS", "Girls", 4500.00, R.drawable.oip_22, "Vibrant red dress for festivities."));

        // KIDS - Boys
        products.add(new Product("k_b1", "Boy's Formal Suit", "KIDS", "Boys", 5500.00, R.drawable.oip_26, "Sharp formal suit for young gentlemen."));
        products.add(new Product("k_b2", "Cool Casual T-Shirt", "KIDS", "Boys", 1500.00, R.drawable.oip_27, "Comfortable cotton t-shirt for daily play."));
        products.add(new Product("k_b3", "Smart Casual Shirt", "KIDS", "Boys", 2200.00, R.drawable.oip_28, "Classic button-down shirt for boys."));
        products.add(new Product("k_b4", "Boy's Denim Jacket", "KIDS", "Boys", 3200.00, R.drawable.oip_29, "Trendy denim jacket for a cool look."));
        products.add(new Product("k_b5", "Stylish Boy's Hoodie", "KIDS", "Boys", 2800.00, R.drawable.oip_30, "Warm and stylish hoodie for boys."));
        products.add(new Product("k_b6", "Boy's Cotton Polo", "KIDS", "Boys", 1800.00, R.drawable.oip_31, "Classic polo shirt for boys."));
        products.add(new Product("k_b7", "Casual Boy's Shorts", "KIDS", "Boys", 1200.00, R.drawable.oip_32, "Playful shorts for daily use."));
        products.add(new Product("k_b8", "Boy's Adventure Jacket", "KIDS", "Boys", 3800.00, R.drawable.download_3, "Tough and durable jacket for any adventure."));

        // ACCESSORIES - Watches
        products.add(new Product("a_w1", "Luxury Gold Watch", "ACCESSORIES", "Watches", 19500.00, R.drawable.watch_1, "Elegant gold watch with a premium finish."));
        products.add(new Product("a_w2", "Silver Analog Watch", "ACCESSORIES", "Watches", 16800.00, R.drawable.watch_2, "Refined silver watch for any style."));
        products.add(new Product("a_w3", "Modern Smart Watch", "ACCESSORIES", "Watches", 14200.00, R.drawable.watch_3, "Next-gen features for a modern lifestyle."));
        products.add(new Product("a_w4", "Classic Leather Strap", "ACCESSORIES", "Watches", 12500.00, R.drawable.watch_4, "Time-tested leather strap design."));
        
        // ACCESSORIES - Handbags
        products.add(new Product("a_h1", "Premium Leather Handbag", "ACCESSORIES", "Handbags", 16000.00, R.drawable.handbag_1, "Crafted from fine leather for luxury."));
        products.add(new Product("a_h2", "Chic Designer Purse", "ACCESSORIES", "Handbags", 14500.00, R.drawable.handbag_2, "Elegant design for the modern woman."));
        products.add(new Product("a_h3", "Classic Evening Clutch", "ACCESSORIES", "Handbags", 9800.00, R.drawable.handbag_3, "Perfect accessory for evening events."));
        products.add(new Product("a_h4", "Versatile Tote Bag", "ACCESSORIES", "Handbags", 12500.00, R.drawable.handbag_4, "Spacious and stylish for daily use."));
        products.add(new Product("a_h5", "Sophisticated Satchel", "ACCESSORIES", "Handbags", 15800.00, R.drawable.handbag_5, "Refined style for a professional look."));

        // ACCESSORIES - Wallets
        products.add(new Product("a_wa1", "Genuine Leather Wallet", "ACCESSORIES", "Wallets", 5500.00, R.drawable.wallet_1, "Sleek and functional leather wallet."));
        products.add(new Product("a_wa2", "Slim Bi-fold Wallet", "ACCESSORIES", "Wallets", 4200.00, R.drawable.wallet_2, "Compact design for minimalists."));
        products.add(new Product("a_wa3", "Classic Tri-fold Wallet", "ACCESSORIES", "Wallets", 4800.00, R.drawable.wallet_3, "Traditional style with extra space."));
        products.add(new Product("a_wa4", "Premium Zip Wallet", "ACCESSORIES", "Wallets", 5900.00, R.drawable.wallet_4, "Secure and stylish zip-around design."));
        products.add(new Product("a_wa5", "Elegant Card Holder", "ACCESSORIES", "Wallets", 3500.00, R.drawable.wallet_5, "Slim and lightweight for essentials."));

        // ACCESSORIES - Bangles
        products.add(new Product("a_b1", "Elegant Gold Bangle", "ACCESSORIES", "Bangles", 8900.00, R.drawable.bangle_1, "Beautiful bangle for an elegant wrist."));
        products.add(new Product("a_b2", "Modern Silver Bangle", "ACCESSORIES", "Bangles", 7500.00, R.drawable.bangle_2, "Sleek and contemporary silver finish."));
        products.add(new Product("a_b3", "Traditional Kangan", "ACCESSORIES", "Bangles", 12500.00, R.drawable.bangle_3, "Exquisite traditional design for ceremonies."));

        return products;
    }
}
