package com.hashvis.model.table;

import java.util.Objects;

public class Item {

  private final String name;

  public Item(String name) {
    Objects.requireNonNull(name, "Item name must not be null");
    if (name.isEmpty())
      throw new IllegalArgumentException("Item name must not be empty");
    this.name = name;
  }

  public String getName() {
    return name;
  }
}
