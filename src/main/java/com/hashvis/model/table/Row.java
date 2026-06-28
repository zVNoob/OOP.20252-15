package com.hashvis.model.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A single row (bucket / chain slot) in a hash-table visualization.
 *
 * A {@code Row} owns an ordered list of {@link Item}s and maintains a cursor
 * that the algorithm advances via {@link #nextItem()} to show which item is
 * currently being examined. The row also carries its own {@link RowState} so
 * the view can highlight the whole row independently of its individual items.
 *
 * All structural changes ({@link #addItem} / {@link #removeItem}) and state
 * transitions fire the appropriate {@link RowListener} callbacks so the view
 * layer stays in sync without polling.
 */
public class Row {

  /**
   * Visual states a {@link Row} can occupy during algorithm playback.
   *
   * NORMAL       - the default idle state.
   * SELECTED     - the row is actively being traversed by the algorithm.
   * POSTSELECTED - the row was visited in a prior step and remains highlighted.
   */
  public enum RowState {
    /** Default idle state. */
    NORMAL,
    /** Row is currently being examined by the algorithm. */
    SELECTED,
    /** Row was examined in a previous step and is still highlighted. */
    POSTSELECTED,
  }

  /**
   * Callback interface notified when a {@link Row}'s state or item list changes.
   */
  public interface RowListener {
    /**
     * Called after the row transitions to a new {@link RowState}.
     *
     * @param state the new state of the row
     */
    void stateChanged(RowState state);

    /**
     * Called after {@code item} has been added to the row.
     *
     * @param item the newly added item
     */
    void itemAdded(Item item);

    /**
     * Called after {@code item} has been removed from the row.
     *
     * @param item the removed item
     */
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

  /**
   * Creates a new, empty {@code Row} at the given table index.
   *
   * @param index the zero-based position of this row in the parent {@link Table}
   * @throws IllegalArgumentException if {@code index} is negative
   */
  public Row(int index) {
    if (index < 0)
      throw new IllegalArgumentException("Row index must be non-negative: " + index);
    this.index = index;
  }

  public boolean isEmpty(){
    for(Item items : items){
      if(!items.isGhosted())
        return false;
    }
    return true;
  }

  /**
   * Registers a listener for state and structural change callbacks.
   * Passing {@code null} removes the current listener.
   *
   * @param listener the listener to register, or {@code null} to unregister
   */
  public void setListener(RowListener listener) {
    this.listener = listener;
  }

  /**
   * Advances the cursor to the next item in the row and returns it.
   *
   * The previously current item (if any) is {@link Item#unchoose() unchoosen},
   * and the newly current item is {@link Item#choose() chosen}. Returns
   * {@code null} if the row is empty or the cursor has already walked past the
   * last item.
   *
   * @return the next {@link Item}, or {@code null} if there are no more items
   */
  public Item getItem(int target) {
    if (items.isEmpty())
      return null;
    if (currentItem >= items.size())
      return null;
    if (currentItem != -1)
      items.get(currentItem).unchoose();
    currentItem = target;
    if (currentItem >= items.size())
      return null;
    Item item = items.get(target);
    item.choose();
    return item;
  }

  /**
   * Creates a new {@link Item} with the given name, appends it to this row,
   * and immediately selects it as the current item.
   *
   * If another item was current before the call, it is
   * {@link Item#unchoose() unchoosen} first.
   *
   * @param name the non-null, non-empty name for the new item
   */
  public void addItem(String name) {
    Item item = new Item(name);
    items.add(item);
    if (listener != null)
      listener.itemAdded(item);
    if (currentItem != -1 && currentItem < items.size() - 1)
      items.get(currentItem).unchoose();
    currentItem = items.size() - 1;
    item.choose();
  }

  /**
   * Removes {@code item} from this row and adjusts the cursor so it continues
   * to point at the same logical position in the shorter list.
   * Does nothing if {@code item} is not present in the row.
   *
   * @param item the item to remove
   */
  public void removeItem(Item item) {
    int removedAt = items.indexOf(item);
    if (removedAt < 0)
      return;
    items.remove(removedAt);
    if (listener != null)
      listener.itemRemoved(item);

    // Keep the cursor pointing at the same logical position after removal.
    if (currentItem > removedAt) {
      currentItem--;
    } else if (currentItem == removedAt && currentItem >= items.size()) {
      currentItem = items.size();
    }
  }

  /**
   * Returns an unmodifiable view of the items in this row, in insertion order.
   *
   * @return an unmodifiable {@link List} of {@link Item}s
   */
  public List<Item> getItems() {
    return Collections.unmodifiableList(items);
  }

  /**
   * Transitions this row to {@link RowState#SELECTED} and
   * {@link Item#choose() chooses} the current item, if any.
   */
  public void choose() {
    state = RowState.SELECTED;
    if (currentItem != -1 && currentItem < items.size())
      items.get(currentItem).choose();
    if (listener != null)
      listener.stateChanged(state);
  }

  /**
   * Transitions this row to {@link RowState#POSTSELECTED} and
   * {@link Item#unchoose() unchooses} the current item, if any.
   */
  public void unchoose() {
    state = RowState.POSTSELECTED;
    if (currentItem != -1 && currentItem < items.size())
      items.get(currentItem).unchoose();
    if (listener != null)
      listener.stateChanged(state);
  }

  /**
   * Resets this row to {@link RowState#NORMAL}, clears the cursor, and
   * {@link Item#reset() resets} every item in the row.
   */
  public void reset() {
    state = RowState.NORMAL;
    currentItem = -1;
    for (Item item : items)
      item.reset();
    if (listener != null)
      listener.stateChanged(state);
  }

  /**
   * Returns the zero-based index of this row in its parent {@link Table}.
   *
   * @return the row index; always {@code >= 0}
   */
  public int getIndex() {
    return index;
  }
}
