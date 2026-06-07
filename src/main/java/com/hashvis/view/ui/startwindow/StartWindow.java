package com.hashvis.view.ui.startwindow;

import javax.swing.*;

import com.hashvis.view.ui.component.SelectionBoxComponent;

import java.awt.*;
import java.awt.event.ActionListener;

/**
 * The start window for the hash table visualizer application
 * User can choose data type, collision resolution, and create a hash table
 * Also contains a help and quit button
 */
public class StartWindow extends JFrame{
    private String[] dataTypes = {"Integer", "String"}; //data type options
    private String[] collisionResolvers = {"Linear Probing", "Quadratic Probing", "Double Hashing", "Separate Chaining"};
    private SelectionBoxComponent dataTypeSelectionPanel; //data type selection panel
    private SelectionBoxComponent collisionResolverSelectionPanel; //collision resolver selection panel
    private JButton createTableButton; //create table button
    private JButton helpButton; //help button
    private JButton quitButton; //quit button

    /**
     * Create the start window
    */    
    public StartWindow() {
        //Set title, size, centering position and close operation
        setTitle("Hash Table Visualizer Application");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //Create the main panel with default horizontal layout, 40px padding
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        //Create and add title to main panel
        JLabel title = new JLabel("Hash Table Visualizer");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createHorizontalStrut(20)); //Add 20px gap

        //Create the visual image and add to main panel
        JLabel visualImage = createVisualImage();
        mainPanel.add(visualImage);
        mainPanel.add(Box.createHorizontalStrut(20)); //Add 20px gap

        //Create and add the data type and collision resolver selection panels
        dataTypeSelectionPanel = new SelectionBoxComponent("Data Type: ", dataTypes, new Dimension(200, 10));
        mainPanel.add(dataTypeSelectionPanel);
        mainPanel.add(Box.createHorizontalStrut(20)); //Add 20px gap
        collisionResolverSelectionPanel = new SelectionBoxComponent("Collision Resolver Algorithm: ", collisionResolvers, new Dimension(200, 10));
        mainPanel.add(collisionResolverSelectionPanel);
        mainPanel.add(Box.createHorizontalStrut(20)); //Add 20px gap

        //Create and add the create table button
        createTableButton = new JButton("Create Table");
        createTableButton.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(createTableButton);

        //Add line separator 
        mainPanel.add(Box.createHorizontalStrut(30));
        mainPanel.add(new JSeparator());
        mainPanel.add(Box.createHorizontalStrut(20));

        //Create and add the help button
        helpButton = new JButton("Help");
        helpButton.setAlignmentX(CENTER_ALIGNMENT);
        helpButton.addActionListener(e -> menuButtonAction());
        mainPanel.add(helpButton);
        mainPanel.add(Box.createHorizontalStrut(20));

        //Create and add the quit button
        quitButton = new JButton("Quit");
        quitButton.setAlignmentX(CENTER_ALIGNMENT);
        quitButton.addActionListener(e -> confirmQuitButtonAction());
        mainPanel.add(quitButton);

        //Add the main panel to the frame to display
        add(mainPanel);
    }

    /**
     * Create the visual image
     * @return the visual image wrapped in a JLabel
     */
    public JLabel createVisualImage(){
        //Extract the image from the resource path
        ImageIcon imageIcon = new ImageIcon("./resource/hash_table_vis.png");
        JLabel img= new JLabel(imageIcon); //Wrap in JLabel
        img.setAlignmentX(CENTER_ALIGNMENT); //Center it
        return img;
    }

    /**
     * Action listener for the quit button
     */
    private void confirmQuitButtonAction(){
        int result = JOptionPane.showConfirmDialog(this, "Want to quit?", "Confirm Quit", JOptionPane.YES_NO_OPTION);
            if(result == JOptionPane.YES_OPTION){
                System.exit(0);
            }
    }

    /**
     * Action listener for the help button, this will open the help menu
     */
    private void menuButtonAction(){
        HelpMenu helpMenu = new HelpMenu(this);
        helpMenu.setVisible(true);
    }
    
    /**
     * Add action listener to the create table button, this should be called in the controller
     * @param listener the action listener
     */
    public void addCreateTableButtonListener(ActionListener listener) {
        createTableButton.addActionListener(listener);
    }
    
    /**
     * Get the selected data type
     * @return the selected data type in form of string
     */
    public String getDataType(){
        return dataTypeSelectionPanel.getSelectedOption();
    }

    /**
     * Get the selected collision resolver
     * @return the selected collision resolver in form of string
     */
    public String getCollisionResolver(){
        return collisionResolverSelectionPanel.getSelectedOption();
    }

}
