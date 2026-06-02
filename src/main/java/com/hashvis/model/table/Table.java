package com.hashvis.model.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Table {
  private final List<Row> rows = new ArrayList<>();

  public Table(int size) {
    if (size <= 0)
      throw new IllegalArgumentException("Table size must be positive: " + size);
    for (int i = 0; i < size; i++)
      rows.add(new Row(i));
  }

  public int size() {
    return rows.size();
  }

  public List<Row> getRows() {
    return Collections.unmodifiableList(rows);
  }
}
