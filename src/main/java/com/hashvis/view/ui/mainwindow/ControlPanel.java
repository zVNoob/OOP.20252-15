package com.hashvis.view.ui.mainwindow;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionListener;

/**
 * The control panel for the main window
 * User can choose table operation, input key, and run the visualization here
 */
public class ControlPanel extends JPanel {
    private String[] tableActions = {"Insert", "Search", "Delete"}; //Table action
    private JTextField inputKeyField; //Input key field
    private JComboBox<String> tableActionSelectBox; //Table action select box
    private JButton runButton; //Run button

    /**
     * Create the control panel for the main window
     */
    public ControlPanel(){
        //Default horizontal layout
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        //Create title label and add to the panel
        JLabel titleLabel= new JLabel("Table Operation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.GRAY);
        titleLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(titleLabel);
        add(Box.createVerticalStrut(10)); //Add 10px gap

        //Create input key field
        inputKeyField = new JTextField();
        inputKeyField.setPreferredSize(new Dimension(Integer.MAX_VALUE, 25));
        inputKeyField.setAlignmentX(LEFT_ALIGNMENT);

        //Create table action select box
        tableActionSelectBox = new JComboBox<String>(tableActions);
        tableActionSelectBox.setPreferredSize(new Dimension(150, 25));
        tableActionSelectBox.setAlignmentX(LEFT_ALIGNMENT);

        //Create run button
        runButton = new JButton("Run");
        runButton.setAlignmentX(LEFT_ALIGNMENT);
        runButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

        //Add key input field along with its title
        JLabel inputKeyLabel = new JLabel("Input Key:");
        inputKeyLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(inputKeyLabel);
        add(Box.createVerticalStrut(5)); //Add 5px gap
        add(inputKeyField);
        add(Box.createVerticalStrut(10)); //Add 10px gap
        
        //Add table action selection box along with its title
        JLabel actionLabel = new JLabel("Select Action:");
        actionLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(actionLabel);
        add(Box.createVerticalStrut(5));
        add(tableActionSelectBox);
        add(Box.createVerticalStrut(10));
        
        //Add run button
        add(runButton);
        add(Box.createVerticalStrut(10)); //Add 10px gap
    }

    /**
     * Get the selected table action
     * @return the selected table action
     */
    public String getTableAction(){
        return tableActionSelectBox.getSelectedItem().toString();
    }

    /**
     * Get the input key
     * @return the input key
     */
    public String getInputKey(){
        return inputKeyField.getText();
    }

    /**
     * Add action listener to the run button
     * @param listener the listener to be added
     */
    public void addRunButtonListener(ActionListener listener){
        runButton.addActionListener(listener);
    }

    /**
     * Set whether this component's input field and buttons are enabled
     * @param enable 
     */
    public void setEnableInteraction(boolean enable){
        inputKeyField.setEnabled(enable); //Set the input key field
        tableActionSelectBox.setEnabled(enable); //Set the table action select box
        runButton.setEnabled(enable); //Set the run button
    }

}