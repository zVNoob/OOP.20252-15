package com.hashvis.model.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Row {

  public enum RowState {
    NORMAL,
    SELECTED,
    POSTSELECTED,
  }

  public interface RowListener {
    void stateChanged(RowState state);

    void itemAdded(Item item);

    void itemRemoved(Item item);
  }

  private final int index;
  private final List<Item> items = new ArrayList<>();

  // Highlight state for the visualizer.
  private RowState state = RowState.NORMAL;

  // Cursor: index of the item currently being inspected by the algorithm.
  // -1 means "no item selected yet"; items.size() means "walked off the end".
  private int currentItem = -1;

  private RowListener listener;

  public Row(int index) {
    if (index < 0)
      throw new IllegalArgumentException("Row index must be non-negative: " + index);
    this.index = index;
  }

  public void setListener(RowListener listener) {
    this.listener = listener;
  }

  
  public List<Item> getItems() {
    return Collections.unmodifiableList(items);
  }
  public int getIndex() {
    return index;
  }
}
