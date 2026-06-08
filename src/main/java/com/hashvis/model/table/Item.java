package com.hashvis.model.table;

import java.util.Objects;

/**
 * A named slot (cell) in a hash-table visualization row.
 *
 * An {@code Item} is a simple state machine whose visual state is one of
 * {@link ItemState#NORMAL}, {@link ItemState#SELECTED},
 * {@link ItemState#POSTSELECTED}, or {@link ItemState#GHOSTED}.
 * Every transition fires {@link ItemListener#stateChanged} so the view layer
 * can react immediately.
 *
 * Allowed transitions:
 *   NORMAL -> SELECTED -> POSTSELECTED -> NORMAL
 *   Any non-GHOSTED state -> GHOSTED (permanent, no further transitions)
 */
public class Item {

  /**
   * Visual states an {@link Item} can occupy during algorithm playback.
   *
   * NORMAL       - the default idle state.
   * SELECTED     - the item is currently being examined by the algorithm.
   * POSTSELECTED - the item was examined in a prior step and is still highlighted.
   * GHOSTED      - the item has been logically deleted; this state is permanent.
   */
  public enum ItemState {
    /** Default state. Can transition to SELECTED, POSTSELECTED, or GHOSTED. */
    NORMAL,
    /** Transient active state. Can transition to POSTSELECTED or GHOSTED. */
    SELECTED,
    /** Transient trailing state. Can transition to SELECTED or GHOSTED. */
    POSTSELECTED,
    /** Permanent deleted state. Cannot transition to any other state. */
    GHOSTED
  }

  /**
   * Callback interface notified whenever an {@link Item}'s state changes.
   */
  public interface ItemListener {
    /**
     * Called after the item transitions to a new state.
     *
     * @param state the new state of the item
     */
    void stateChanged(ItemState state);
  }

  private final String name;
  private ItemState state = ItemState.NORMAL;
  private ItemListener listener;

  /**
   * Creates a new {@code Item} with the given display name.
   *
   * @param name the non-null, non-empty name of this item
   * @throws NullPointerException     if {@code name} is {@code null}
   * @throws IllegalArgumentException if {@code name} is empty
   */
  public Item(String name) {
    Objects.requireNonNull(name, "Item name must not be null");
    if (name.isEmpty())
      throw new IllegalArgumentException("Item name must not be empty");
    this.name = name;
  }

  /**
   * Registers a listener that will be notified on every state change.
   * Passing {@code null} removes the current listener.
   *
   * @param listener the listener to register, or {@code null} to unregister
   */
  public void setListener(ItemListener listener) {
    this.listener = listener;
  }

  private void notifyListener() {
    if (listener != null)
      listener.stateChanged(state);
  }

  /**
   * Permanently marks this item as {@link ItemState#GHOSTED} (logically deleted).
   * Once ghosted, no further state transitions are possible.
   */
  public void ghost() {
    state = ItemState.GHOSTED;
    notifyListener();
  }

  /**
   * Transitions this item to {@link ItemState#SELECTED}, indicating the
   * algorithm is currently examining it.
   * Has no effect if the item is already {@link ItemState#GHOSTED}.
   */
  public void choose() {
    if (state == ItemState.GHOSTED)
      return;
    state = ItemState.SELECTED;
    notifyListener();
  }

  /**
   * Transitions this item to {@link ItemState#POSTSELECTED}, indicating the
   * algorithm has moved past it but still wants it highlighted.
   * Has no effect if the item is {@link ItemState#GHOSTED} or {@link ItemState#NORMAL}.
   */
  public void unchoose() {
    if (state == ItemState.GHOSTED || state == ItemState.NORMAL)
      return;
    state = ItemState.POSTSELECTED;
    notifyListener();
  }

  /**
   * Resets this item to {@link ItemState#NORMAL}.
   * Has no effect if the item is {@link ItemState#GHOSTED}.
   */
  public void reset() {
    if (state == ItemState.GHOSTED)
      return;
    state = ItemState.NORMAL;
    notifyListener();
  }

  /**
   * Returns {@code true} if this item is in the {@link ItemState#GHOSTED} state.
   *
   * @return {@code true} when ghosted, {@code false} otherwise
   */
  public boolean isGhosted() {
    return state == ItemState.GHOSTED;
  }

  /**
   * Returns the display name of this item.
   *
   * @return the item's name; never {@code null} or empty
   */
  public String getName() {
    return name;
  }
}
