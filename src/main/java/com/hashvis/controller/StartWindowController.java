package com.hashvis.controller;

import java.util.Map;

import com.hashvis.applicationmanager.ApplicationManager;
import com.hashvis.model.collision.CollisionResolver;
import com.hashvis.model.collision.DoubleHashing;
import com.hashvis.model.collision.LinearProbing;
import com.hashvis.model.collision.QuadraticProbing;
import com.hashvis.model.collision.SeparateChaining;
import com.hashvis.model.util.DataType;
import com.hashvis.view.ui.startwindow.StartWindow;

/**
 * The controller for the start window
 * Manage collision resolution and data type selection
 */
public class StartWindowController {
  private StartWindow view; // The start window

  public StartWindowController(StartWindow view, ApplicationManager manager) {
    this.view = view; // Inject view

    // Setup the action listener for create table button
    view.addCreateTableButtonListener(e -> manager.openMainWindow());
  }

  // Collision resolvers table
  private final Map<String, CollisionResolver> collisionResolvers = Map.of(
      "Separate Chaining", new SeparateChaining(),
      "Linear Probing", new LinearProbing(),
      "Quadratic Probing", new QuadraticProbing(),
      "Double Hashing", new DoubleHashing());

  // Data types table
  private final Map<String, DataType> dataTypes = Map.of(
      "Integer", DataType.INTEGER,
      "String", DataType.STRING);

  /**
   * Get the selected collision resolver by getting and parsing it from the view
   * 
   * @return the selected collision resolver
   */
  public CollisionResolver getCollisionResolver() {
    return collisionResolvers.get(view.getCollisionResolver());
  }

  /**
   * Get the selected data type by getting and parsing it from the view
   * 
   * @return the selected data type
   */
  public DataType getDataType() {
    return dataTypes.get(view.getDataType());
  }

  /**
   * Set the visibility of the start window
   * 
   * @param visible whether the start window is visible
   */
  public void setViewVisible(boolean visible) {
    view.setVisible(visible);
  }

}
