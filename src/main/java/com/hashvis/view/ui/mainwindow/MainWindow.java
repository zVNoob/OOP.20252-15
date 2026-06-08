package com.hashvis.view.ui.mainwindow;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionListener;

import com.hashvis.model.hashfunc.HashFunction;
import com.hashvis.view.table.TableView;

import java.util.List;

public class MainWindow extends JFrame {
  private final JPanel controlPanelArea;
  private final JPanel hashTableArea;
  private final JButton backButton;
  private final ActionControlPanel actionControlPanel;
  private final CreateControlPanel createControlPanel;
  private final PseudocodePanel pseudoCodeView;

  /**
   * Constructs the main window layout with a back button, a control panel area,
   * a pseudocode area, and a hash table area arranged in a Vertical split
   * pane.
   */
  public MainWindow() {
    setTitle("Hash Table Visualizer");
    setSize(1300, 650);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // --- Back button (top of the left column) ---
    // The back button returns the user to the type/resolver selection menu.
    // Its width is stretchable (MAX_VALUE) but its height is fixed at 25px
    // so that it occupies minimal Vertical space.
    backButton = new JButton("<- Back");
    backButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
    backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

    controlPanelArea = new JPanel(new BorderLayout(10, 10));
    controlPanelArea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

    JPanel leftPanel = new JPanel();
    leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
    leftPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
    leftPanel.add(backButton);
    leftPanel.add(Box.createVerticalStrut(10));

    createControlPanel = new CreateControlPanel();
    createControlPanel.setAlignmentX(CENTER_ALIGNMENT);
    leftPanel.add(createControlPanel);
    leftPanel.add(Box.createVerticalStrut(20));

    actionControlPanel = new ActionControlPanel();
    actionControlPanel.setAlignmentX(CENTER_ALIGNMENT);
    leftPanel.add(actionControlPanel);

    JPanel managePanel = new JPanel(new BorderLayout());
    managePanel.add(leftPanel, BorderLayout.NORTH);

    hashTableArea = new JPanel(new BorderLayout());
    hashTableArea.setBorder(new EmptyBorder(10, 10, 10, 10));

    JPanel pseudoCodeArea = new JPanel(new BorderLayout());
    pseudoCodeView = new PseudocodePanel();
    pseudoCodeArea.add(pseudoCodeView, BorderLayout.CENTER);

    // --- Vertical split pane ---
    JSplitPane splitPane1 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, managePanel, hashTableArea);
    JSplitPane splitPane2 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, splitPane1, pseudoCodeArea);
    splitPane1.setDividerLocation(300);
    splitPane2.setDividerLocation(750);
    add(splitPane2, BorderLayout.CENTER);

  }

  /**
   * Sets the component displayed in the hash table view area.
   *
   * @param view the component to show in the hash table area
   */
  public void setHashTableView(TableView view) {
    hashTableArea.removeAll();
    hashTableArea.add(view, BorderLayout.CENTER);
    hashTableArea.revalidate();
    hashTableArea.repaint();
  }

  public void addBackButtonListener(ActionListener listener) {
    backButton.addActionListener(listener);
  }

  public void addRunButtonListener(ActionListener listener) {
    actionControlPanel.addRunButtonListener(listener);
  }

  public void addCreateButtonListener(ActionListener listener) {
    createControlPanel.addCreateButtonListener(listener);
  }

  public String getTableSize() {
    return createControlPanel.getTableSize();
  }

  public void setUphashFunctionFields(List<HashFunction> hashFunctions) {
    createControlPanel.setUphashFunctionFields(hashFunctions);
  }

  public String getInputKey() {
    return actionControlPanel.getInputKey();
  }

  public String getTableAction() {
    return actionControlPanel.getTableAction();
  }

  public void resetHashTable() {
    hashTableArea.removeAll();
    hashTableArea.revalidate();
    hashTableArea.repaint();
  }

  public void setRunStatus(String status) {
    pseudoCodeView.setStatus(status);
  }

  public void setPseudoCode(List<String> lines) {
    pseudoCodeView.setPseudocode(lines);
  }

  public void resetPseudoCode() {
    pseudoCodeView.clear();
  }

  public void alertError(String message) {
    JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
  }

  public void setEnableInteraction(boolean enable) {
    actionControlPanel.setEnableInteraction(enable);
    createControlPanel.setEnableInteraction(enable);
  }

}
