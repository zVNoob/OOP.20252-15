package com.hashvis.view.ui.component;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.Dimension;
import java.awt.FlowLayout;

/**
 * A UI component for displaying a text input field along with its title
 */
public class TextInputComponent extends JPanel {
    private JTextField inputField; // The text input field

    /**
     * Create a text input field along with its title
     * @param description title
     * @param size preferred size
     */
    public TextInputComponent(String description, Dimension size) {
        super(new FlowLayout(FlowLayout.LEFT));//Default vertical layout, left-aligned

        //Add the title
        JLabel inputLabel = new JLabel(description);
        add(inputLabel);
        //Add the text input field
        inputField = new JTextField();
        inputField.setPreferredSize(new Dimension(150, 25));
        add(inputField);
        //Set the preferred size
        setPreferredSize(size);
    }

    /**
     * Get the text input
     * @return the input text
     */
    public String getInput() {
        return inputField.getText();
    }
}
