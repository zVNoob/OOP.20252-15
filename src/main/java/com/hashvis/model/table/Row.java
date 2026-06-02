package com.hashvis.model.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Row {

  private final int index;

  public Row(int index) {
    if (index < 0)
      throw new IllegalArgumentException("Row index must be non-negative: " + index);
    this.index = index;
  }

  public int getIndex() {
    return index;
  }
}
