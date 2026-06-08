package com.hashvis.controller;

import java.util.Map;

import com.hashvis.model.collision.CollisionResolver;
import com.hashvis.model.collision.CollisionResolver.DataType;
import com.hashvis.model.collision.DoubleHashing;
import com.hashvis.model.collision.LinearProbing;
import com.hashvis.model.collision.QuadraticProbing;
import com.hashvis.model.collision.SeparateChaining;
import com.hashvis.view.ui.startwindow.StartWindow;

/**
 * The controller for the start window
 * Manage collision resolution and data type selection
 */
public class StartWindowController {
    private StartWindow view; //The start window

    public StartWindowController(StartWindow view){
        this.view= view; //Inject view

        //Setup the action listener for create table button
        view.addCreateTableButtonListener(e -> onCreateTableEvent());
    }

    /**
     * Specify the event for the create table button
     */
    public void onCreateTableEvent(){
        //Open the main window and pass the hash table parameters
  
    }

 

}
