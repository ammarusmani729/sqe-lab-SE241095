package com.sqelab.lab05;

import java.util.LinkedHashMap;
import java.util.Map;

// Lab 5 implementation from the six ShoppingCart requirements.
public class ShoppingCart {
  private static class Item {
    final double price;
    int quantity;

    Item(double price, int quantity) {
      this.price = price;
      this.quantity = quantity;
    }
  }

  private final Map<String, Item> items = new LinkedHashMap<>();
  private int discountPercent = 0;

  public void addItem(String name, double price, int quantity) {
    if (name == null || name.isBlank() || !Double.isFinite(price) || price <= 0 || quantity <= 0)
      throw new IllegalArgumentException("Name, price and quantity must be valid");
    Item old = items.get(name);
    if (old == null) items.put(name, new Item(price, quantity));
    else old.quantity += quantity; // assumption: retain the original unit price
  }

  public double getTotal() {
    double subtotal = 0;
    for (Item item : items.values()) subtotal += item.price * item.quantity;
    return subtotal * (1 - discountPercent / 100.0);
  }

  public void applyDiscount(int percent) {
    if (percent < 0 || percent > 50) throw new IllegalArgumentException("Discount must be 0 to 50");
    discountPercent = percent; // assumption: replaces earlier discount
  }

  public boolean removeItem(String name) {
    return items.remove(name) != null;
  }

  public int getItemCount() {
    int count = 0;
    for (Item item : items.values()) count += item.quantity;
    return count;
  }
}
