package com.re.ecommerce.dto;

import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

@Getter @Setter
public class ShoppingCart implements Serializable {

    private Map<Long, CartItem> items = new LinkedHashMap<>();

    public void addItem(CartItem item) {
        if (items.containsKey(item.getProductId())) {
            CartItem existing = items.get(item.getProductId());
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            items.put(item.getProductId(), item);
        }
    }

    public void removeItem(Long productId) {
        items.remove(productId);
    }

    public void updateQuantity(Long productId, Integer quantity) {
        if (items.containsKey(productId)) {
            if (quantity <= 0) {
                items.remove(productId);
            } else {
                items.get(productId).setQuantity(quantity);
            }
        }
    }

    public BigDecimal getTotalAmount() {
        return items.values().stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getItemCount() {
        return items.values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public void clear() {
        items.clear();
    }

    public Collection<CartItem> getCartItems() {
        return items.values();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
