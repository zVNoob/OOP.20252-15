package com.hashvis.model.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The top-level model for a hash-table visualization.
 *
 * A {@code Table} is a fixed-size, zero-indexed array of {@link Row}s.
 * It tracks which row is currently highlighted and provides {@link #getRow(int)}
 * as the primary access point for the algorithm layer — automatically
 * de-highlighting the previous row whenever a new one is selected.
 *
 * Example usage:
 *   Table table = new Table(16);        // 16-bucket hash table
 *   Row   row   = table.getRow(hash);   // highlight bucket, returns it
 *   row.nextItem();                     // advance cursor inside the bucket
 *   table.reset();                      // clear all highlights
 */
public class Table {
  private final List<Row> rows = new ArrayList<>();

  // Index of the currently selected row, or -1 if none.
  private int currentRow = -1;

  /**
   * Creates a {@code Table} containing {@code size} empty {@link Row}s,
   * indexed from {@code 0} to {@code size - 1}.
   *
   * @param size the number of rows (buckets); must be positive
   * @throws IllegalArgumentException if {@code size} is not positive
   */
  public Table(int size) {
    if (size <= 0)
      throw new IllegalArgumentException("Table size must be positive: " + size);
    for (int i = 0; i < size; i++)
      rows.add(new Row(i));
  }

  /**
   * Selects and returns the row at the given index for visualization.
   *
   * If a different row was previously selected it is
   * {@link Row#unchoose() unchoosen} before the new one is
   * {@link Row#choose() chosen}. The index is reduced modulo the table size,
   * so any non-negative integer is a valid argument.
   *
   * @param index the logical row index; wrapped modulo {@link #size()} before use
   * @return the {@link Row} at the computed index, now in the SELECTED state
   */
  public Row getRow(int index) {
    int target = (index % size() + size()) % size();
    if (currentRow != -1 && currentRow != target)
      rows.get(currentRow).unchoose();
    currentRow = target;
    Row row = rows.get(target);
    row.choose();
    return row;
  }

  /**
   * Returns the number of rows in this table.
   *
   * @return the table size; always {@code > 0}
   */
  public int size() {
    return rows.size();
  }

  /**
   * Resets all rows to their default {@link Row.RowState#NORMAL} state and
   * clears the currently selected row, as if no algorithm step has been executed.
   */
  public void reset() {
    currentRow = -1;
    for (Row row : rows)
      row.reset();
  }

  /**
   * Returns an unmodifiable view of all rows in this table, in index order.
   *
   * @return an unmodifiable {@link List} of {@link Row}s
   */
  public List<Row> getRows() {
    return Collections.unmodifiableList(rows);
  }

  public boolean isFull(){
    for(Row row : rows){
      if(row.isEmpty())
        return false;
    }
  return true;
  }
}
