package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

class ShoppingCartTest {
  private ShoppingCart cart;
  private static final double EPS = 1e-9;

  @BeforeEach
  void setUp() {
    cart = new ShoppingCart();
  }

  @Test
  @DisplayName("New cart starts empty")
  void emptyCart() {
    assertAll(
        "empty",
        () -> assertEquals(0, cart.getItemCount()),
        () -> assertEquals(0.0, cart.getTotal(), EPS));
  }

  @Test
  void addOneItem() {
    cart.addItem("Pen", 100, 2);
    assertAll(
        "item",
        () -> assertEquals(2, cart.getItemCount()),
        () -> assertEquals(200.0, cart.getTotal(), EPS));
  }

  @Test
  void sameNameIncreasesQuantity() {
    cart.addItem("Pen", 100, 2);
    cart.addItem("Pen", 100, 3);
    assertAll(
        "merge",
        () -> assertEquals(5, cart.getItemCount()),
        () -> assertEquals(500.0, cart.getTotal(), EPS));
  }

  @Test
  void distinctItemsContributeToTotal() {
    cart.addItem("Pen", 100, 2);
    cart.addItem("Book", 300, 1);
    assertEquals(500.0, cart.getTotal(), EPS);
    assertEquals(3, cart.getItemCount());
  }

  @ParameterizedTest
  @ValueSource(doubles = {0, -1})
  void invalidPrice(double p) {
    assertThrows(IllegalArgumentException.class, () -> cart.addItem("Pen", p, 1));
    assertEquals(0, cart.getItemCount());
  }

  @ParameterizedTest
  @ValueSource(ints = {0, -1})
  void invalidQuantity(int q) {
    assertThrows(IllegalArgumentException.class, () -> cart.addItem("Pen", 100, q));
    assertEquals(0, cart.getItemCount());
  }

  @Test
  void emptyName() {
    assertThrows(IllegalArgumentException.class, () -> cart.addItem("", 100, 1));
    assertEquals(0, cart.getItemCount());
  }

  @ParameterizedTest(name = "Discount {0}% -> {1}")
  @CsvSource({"0,1000", "1,990", "25,750", "49,510", "50,500"})
  void validDiscount(int percent, double expected) {
    cart.addItem("Book", 1000, 1);
    cart.applyDiscount(percent);
    assertEquals(expected, cart.getTotal(), EPS);
  }

  @ParameterizedTest
  @CsvSource({"-1", "51"})
  void invalidDiscount(int percent) {
    cart.addItem("Book", 1000, 1);
    assertThrows(IllegalArgumentException.class, () -> cart.applyDiscount(percent));
    assertEquals(1000.0, cart.getTotal(), EPS);
  }

  @Test
  void discountOnMultipleItems() {
    cart.addItem("Pen", 100, 2);
    cart.addItem("Book", 300, 1);
    cart.applyDiscount(20);
    assertEquals(400.0, cart.getTotal(), EPS);
  }

  @Test
  void removeExisting() {
    cart.addItem("Pen", 100, 3);
    assertTrue(cart.removeItem("Pen"));
    assertAll(
        "removed",
        () -> assertEquals(0, cart.getItemCount()),
        () -> assertEquals(0.0, cart.getTotal(), EPS));
  }

  @Test
  void removeMissing() {
    cart.addItem("Pen", 100, 2);
    assertFalse(cart.removeItem("Book"));
    assertEquals(2, cart.getItemCount());
    assertEquals(200.0, cart.getTotal(), EPS);
  }

  @Test
  void removeTwice() {
    cart.addItem("Pen", 100, 1);
    assertTrue(cart.removeItem("Pen"));
    assertFalse(cart.removeItem("Pen"));
  }

  @Test
  void countIsQuantityNotDistinctNames() {
    cart.addItem("Pen", 100, 2);
    cart.addItem("Book", 300, 4);
    assertEquals(6, cart.getItemCount());
  }

}
