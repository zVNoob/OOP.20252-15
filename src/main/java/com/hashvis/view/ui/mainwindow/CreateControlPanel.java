package com.hashvis.view.ui.mainwindow;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

import com.hashvis.model.hashfunc.HashFunction;

import java.util.List;

/**
 * The control panel responsible for getting user input and create the hash table
 * This let user input the table size and customized hash functions for creating the table
 */
public class CreateControlPanel extends JPanel {
    private JButton createButton; //Button for creating the hash table
    private JTextField tableSizeInputPanel; //Input field for table size
    private JPanel hashFunctionInputArea; //Hash function codepane area

    /**
     * Create the create table control panel for the main window
     */
    public CreateControlPanel(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); //Set horizontal layout

        //Create and add title label
        JLabel titleLabel= new JLabel("Create Hash Table");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.GRAY);
        titleLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(titleLabel);

        //Create table size input field 
        tableSizeInputPanel= new JTextField();
        tableSizeInputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        tableSizeInputPanel.setAlignmentX(LEFT_ALIGNMENT);
    
        //Create create button
        createButton= new JButton("Create Table");
        createButton.setAlignmentX(LEFT_ALIGNMENT);
        createButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

        //Create hash function input area
        hashFunctionInputArea= new JPanel();
        hashFunctionInputArea.setLayout(new BoxLayout(hashFunctionInputArea, BoxLayout.Y_AXIS));
        add(Box.createVerticalStrut(10));

        //Add table size input field along with its title
        JLabel tableSizeLabel= new JLabel("Table Size:"); //Title
        tableSizeLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(tableSizeLabel);
        add(Box.createVerticalStrut(5));
        add(tableSizeInputPanel);
        add(Box.createVerticalStrut(10)); //Add 10px gap

        //Add hash function input area along with its label
        //It is currently empty now, and its setup will be take care by the controller class
        JLabel hashFunctionLabel= new JLabel("Hash Function:");
        hashFunctionLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(hashFunctionLabel);
        add(Box.createVerticalStrut(5));
        add(hashFunctionInputArea);
        add(Box.createVerticalStrut(10)); //Add 10px gap

        //Add create button
        add(createButton);
        add(Box.createVerticalStrut(10));
    }

    /**
     * Setup the hash function input fields for the control panel
     * It will generate valid input fields for corresponding data type and collision resolution strategy
     * @param hashFunctionFields the list of hash function  
     */
    public void setUphashFunctionFields(List<HashFunction> hashFunctionFields) {
        hashFunctionInputArea.removeAll(); //Clear the area

        //Generate the input fields corresponding to the hash functions list
        //Get the number of hash functions input field needed
        int paneNumber= hashFunctionFields.size();

        //Generate the input fields and add to the hash function area
        for(int i=1; i<=paneNumber; i++){
            JPanel hashFuncPanel= new JPanel();
            hashFuncPanel.setLayout(new BoxLayout(hashFuncPanel, BoxLayout.X_AXIS));
            hashFuncPanel.add(new JLabel("h" + i + ":  ")); //Title

            //Get the hash function codepane and add to the panel
            hashFuncPanel.add(hashFunctionFields.get(i-1).getView());
            hashFuncPanel.add(Box.createHorizontalStrut(10)); //Add 10px gap

            hashFuncPanel.setAlignmentX(LEFT_ALIGNMENT); //Left-align
            hashFunctionInputArea.add(hashFuncPanel); //Add to the input panel
        }
    }

    /**
     * Add action listener to the create button
     * @param listener the listener to be added
     */
    public void addCreateButtonListener(ActionListener listener){
        createButton.addActionListener(listener);
    }

    /**
     * Get the table size
     * @return the table size
     */
    public String getTableSize(){
        return tableSizeInputPanel.getText();
    }
    
    /**
     * Set whether this component's input field and buttons are enabled
     * @param enable 
     */
    public void setEnableInteraction(boolean enable){
        tableSizeInputPanel.setEnabled(enable);
        hashFunctionInputArea.setEnabled(enable);
        createButton.setEnabled(enable);
    }
}
