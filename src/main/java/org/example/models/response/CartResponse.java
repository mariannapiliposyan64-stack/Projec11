package org.example.models.response;

import java.util.List;

public class CartResponse {
    private String id;
    private List<CartItemResponse> cartItems; // JSON: cart_items

    public CartResponse() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<CartItemResponse> getCartItems() { return cartItems; }
    public void setCartItems(List<CartItemResponse> cartItems) { this.cartItems = cartItems; }
}
