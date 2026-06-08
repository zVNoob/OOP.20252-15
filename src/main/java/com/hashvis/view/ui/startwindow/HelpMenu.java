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
    projectPurposeScrollPane = createContentPanel("The purpose of this project is to develop an interactive Hash Table Visualizer that helps users understand workings of hash table data structures through graphical representations and real-time animations. The application demonstrates fundamental operations such as insertion, searching, deletion, and collision resolution, allowing users to observe how data is stored and retrieved efficiently.\r\n" + //
            "\r\n" + //
            "By visualizing techniques such as linear probing, quadratic probing, double hashing, and separate chaining, the project bridges the gap between theoretical concepts and practical implementation. Users can see each operation, view probe sequences or chain traversals, and analyze the total traversal of each hashing strategy. \r\n" + //
            "\r\n" + //
            "Ultimately, the project aims to serve as an educational tool for students, educators, and programmers by making complex data structure concepts more intuitive, interactive, and easier to learn, while also providing a platform for comparing the efficiency and behavior of various hashing strategies.");
    hashTableScrollPane = createContentPanel("What is a Hash Table?\r\n" + //
            "\r\n" + //
            "A Hash Table is a data structure designed for efficient storage and retrieval of information. It uses a hash function to transform a key into an array index, allowing data to be accessed quickly without searching every element.\r\n" + //
            "\r\n" + //
            "Basic Process\r\n" + //
            "\r\n" + //
            "A key is provided by the user.\r\n" + //
            "The hash function computes an index.\r\n" + //
            "The key is stored at the calculated position.\r\n" + //
            "Future searches use the same hash function to locate the key.\r\n" + //
            "\r\n" + //
            "Benefits\r\n" + //
            "\r\n" + //
            "Fast insertion operations.\r\n" + //
            "Fast search operations.\r\n" + //
            "Fast deletion operations.\r\n" + //
            "Suitable for large datasets.\r\n" + //
            "\r\n" + //
            "Hash Tables are commonly used in databases, caches, dictionaries, symbol tables, and many software systems that require quick access to information. Their efficiency makes them one of the most widely used data structures in computer science.");
    collisionResolutionScrollPane = createContentPanel("Understanding Collisions\r\n" + //
            "\r\n" + //
            "A collision occurs when two or more keys produce the same index after being processed by a hash function. Since multiple keys cannot occupy the same position directly, additional techniques are required to handle collisions.\r\n" + //
            "\r\n" + //
            "Methods Supported by This Application\r\n" + //
            "\r\n" + //
            "Separate Chaining\r\n" + //
            "\r\n" + //
            "Stores colliding elements in linked lists.\r\n" + //
            "Flexible and easy to understand.\r\n" + //
            "\r\n" + //
            "Linear Probing\r\n" + //
            "\r\n" + //
            "Searches sequentially for the next available slot.\r\n" + //
            "Simple but may cause clustering.\r\n" + //
            "\r\n" + //
            "Quadratic Probing\r\n" + //
            "\r\n" + //
            "Uses increasing quadratic offsets.\r\n" + //
            "Reduces clustering compared to linear probing.\r\n" + //
            "\r\n" + //
            "Double Hashing\r\n" + //
            "\r\n" + //
            "Uses a second hash function for probing.\r\n" + //
            "Often provides better distribution and performance.\r\n" + //
            "\r\n" + //
            "Users can experiment with these methods and compare how they behave under different table sizes, input patterns, and load factors. This helps illustrate the strengths and limitations of each approach.");
    userInstructionsScrollPane = createContentPanel("How to Use the Program\r\n" + //
            "\r\n" + //
            "Select a hash function from the available options.\r\n" + //
            "Choose a collision resolution method.\r\n" + //
            "Create a hash table by specifying its size.\r\n" + //
            "Enter keys and perform operations using the provided controls.\r\n" + //
            "\r\n" + //
            "Available Operations\r\n" + //
            "\r\n" + //
            "Insert a key into the table.\r\n" + //
            "Search for an existing key.\r\n" + //
            "Delete a key from the table.\r\n" + //
            "View the current table contents.\r\n" + //
            "Clear or reset the table.\r\n" + //
            "\r\n" + //
            "Tips for Learning\r\n" + //
            "\r\n" + //
            "Use smaller table sizes to generate collisions more frequently.\r\n" + //
            "Compare different collision resolution techniques.\r\n" + //
            "Try various key values to observe distribution patterns.\r\n" + //
            "Monitor how performance changes as the table becomes full.\r\n" + //
            "\r\n" + //
            "The visualization provided by the application updates after each operation, making it easier to understand how hashing and collision handling work internally.");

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
