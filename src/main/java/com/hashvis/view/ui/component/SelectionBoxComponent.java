package com.hashvis.view.ui.component;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.Box;

/**
 * A UI component for displaying a selection box along with its title
 */
public class SelectionBoxComponent extends JPanel {
    private JLabel descriptionLabel; // The title of the selection box
    private JComboBox<String> selectionList; // The selection box

    /**
     * Create a new selection box component along with title
     * @param description the title
     * @param size preferred size
     */
    public SelectionBoxComponent(String description, Dimension size){
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS)); //Default horizontal layout

        //Add the title
        descriptionLabel = new JLabel(description);
        add(descriptionLabel);

        //Add the selection box
        selectionList = new JComboBox<>();
        add(selectionList);

        //Left-align the component
        add(Box.createHorizontalGlue());

        //Set the preferred size
        setPreferredSize(size);
    }

    /**
     * Create a new selection box component along with title, and predefined options
     * @param description the title
     * @param options the predefined options list
     * @param size preferred size
     */
    public SelectionBoxComponent(String description, String[] options, Dimension size){
        this(description, size);
        //Setup the selection list
        setupSelectionList(options);
    }

    /**
     * Set up the selection box component with predefined options list
     * @param options the options
     */
    public void setupSelectionList(String[] options){
        selectionList.removeAllItems(); //Clear 
        //Add the options
        for (String option : options) {
            selectionList.addItem(option);
        }
    }

    /**
     * Get the selected option of this component
     * @return the selected option 
     */
    public String getSelectedOption(){
        return (String)selectionList.getSelectedItem();
    }
    
}
