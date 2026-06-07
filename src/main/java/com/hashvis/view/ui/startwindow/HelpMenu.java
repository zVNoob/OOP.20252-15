package com.hashvis.view.ui.startwindow;

import java.awt.BorderLayout;
import javax.swing.*;

/**
 * The help menu panel for the start window
 * It display the project purpose, hash table, collision resolution, and user instructions
 */
public class HelpMenu extends JDialog {
    private JScrollPane projectPurposeScrollPane; //Project purpose
    private JScrollPane hashTableScrollPane; //Hash table
    private JScrollPane collisionResolutionScrollPane; //Collision resolution
    private JScrollPane userInstructionsScrollPane; //User instructions
    private JButton closeButton; //Close button

   /**
    * Create the helpmenu panel for the start window
    * @param parentFrame the parent frame
    */
   public HelpMenu(JFrame parentFrame){
    //Create the help menu in the parent frame
    super(parentFrame, "Help Menu", true);
    //Set size and layout
    setSize(500, 300);
    setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

    //Create the tabbed pane, which will divide the content in several tabs
    JTabbedPane tabbedPane = new JTabbedPane();

    //Create the scroll pane for holding content of each section
    projectPurposeScrollPane = createContentPanel("");
    hashTableScrollPane = createContentPanel("");
    collisionResolutionScrollPane = createContentPanel("");
    userInstructionsScrollPane = createContentPanel("");

    //Create and add the close button
    closeButton = new JButton("Close");
    closeButton.setAlignmentX(CENTER_ALIGNMENT);
    closeButton.addActionListener(e -> closeOperation());

    ///Add the content to the tabbed pane
    tabbedPane.addTab("Project Purpose", projectPurposeScrollPane);
    tabbedPane.addTab("Hash Table", hashTableScrollPane);
    tabbedPane.addTab("Collision Resolution", collisionResolutionScrollPane);
    tabbedPane.addTab("User Instructions", userInstructionsScrollPane);

    //Add the tabbed pane to the content pane
    add(tabbedPane, BorderLayout.CENTER);

    //Add the close button to the bottom
    add(closeButton, BorderLayout.SOUTH);

    //Center the help menu
    setLocationRelativeTo(parentFrame);
   }

   /**
    * Create the scroll pane for holding content of each section
    * @param content the content in form of text
    * @return the scroll pane
    */
   private JScrollPane createContentPanel(String content){
      JTextArea textArea= new JTextArea(content);
      textArea.setEditable(false); //Disable editing
      textArea.setLineWrap(true); //Enable line wrapping
      textArea.setWrapStyleWord(true);
      
      return new JScrollPane(textArea);
   }

   /**
    * Close the help menu
    */
    private void closeOperation(){
      this.dispose();
    }
    
}
