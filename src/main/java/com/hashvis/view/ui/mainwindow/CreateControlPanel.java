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

}
