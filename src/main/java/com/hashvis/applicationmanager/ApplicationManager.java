package com.hashvis.applicationmanager;

import com.hashvis.view.ui.startwindow.StartWindow;
import com.hashvis.view.ui.mainwindow.MainWindow;
import com.hashvis.controller.MainWindowController;
import com.hashvis.controller.StartWindowController;
import com.hashvis.model.collision.CollisionResolver;
import com.hashvis.model.util.DataType;


/**
 * Top-level application controller that manages start and main windows, and routes between different views.
 * This will manipulate the lifecycle of the application, along with the controllers.
 */
public class ApplicationManager{
    private StartWindowController startCtrl; //Controller for the start window
    private MainWindowController mainCtrl; //Controller for the main window

    /**
     * Launch the application by open the start window
     */
    public void launch(){
        openStartWindow();
    }

    public void openStartWindow() {

    }

    public void openMainWindow() {

    }
    
}
