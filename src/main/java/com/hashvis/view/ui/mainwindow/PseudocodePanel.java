package com.hashvis.view.ui.mainwindow;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class PseudocodePanel extends JPanel {
  /** Labels for each pseudocode line, stored in display order. */
  private final List<JLabel> lineLabels = new ArrayList<>();
  /** Custom panel that paints the execution marker in the gutter. */
  private final JPanel linePanel;
  /** Status label below the title. */
  private final JLabel statusLabel;

  /**
   * Constructs the pseudocode view with a title, a status label, and a
   * scrollable panel for the pseudocode lines.
   */
  public PseudocodePanel() {
    super(new BorderLayout());
    setBorder(new EmptyBorder(5, 5, 5, 5));

    // --- Header: title + status ---
    JPanel titlePanel = new JPanel();
    titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

    JLabel title = new JLabel("Pseudocode");
    title.setFont(new Font("SansSerif", Font.BOLD, 14));
    titlePanel.add(title);

    statusLabel = new JLabel("Status: Waiting...");
    statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
    titlePanel.add(statusLabel);
    add(titlePanel, BorderLayout.NORTH);

    // --- Scrollable pseudocode body ---
    // LinePanel overrides paintComponent to draw the blue triangle marker
    // on the current line. Marker position is computed from the label's
    // bounds, so no re-layout is needed when the current line changes.
    linePanel = new JPanel();
    linePanel.setLayout(new BoxLayout(linePanel, BoxLayout.Y_AXIS));
    add(new JScrollPane(linePanel), BorderLayout.CENTER);
  }

  /**
   * Replaces the displayed pseudocode with the given lines and resets the
   * current line highlight.
   *
   * @param lines the list of pseudocode lines to display
   */
  public void setPseudocode(List<String> lines) {
    lineLabels.clear();
    linePanel.removeAll();
    for (String line : lines) {
      JLabel label = new JLabel(line);
      label.setFont(new Font("Monospaced", Font.PLAIN, 14));
      lineLabels.add(label);
      linePanel.add(label);
    }
    linePanel.revalidate();
    linePanel.repaint();
  }

  /**
   * Updates the status text displayed below the title.
   *
   * @param status the new status message to show
   */
  public void setStatus(String status) {
    // Wrap text
    // (https://stackoverflow.com/questions/7861724/is-there-a-word-wrap-property-for-jlabel/7861833#7861833)
    statusLabel.setText("<html>" + "Status: " + status + "</html>");
  }

  /**
   * Clears all pseudocode lines, resets the current line highlight, and
   * removes all components from the line panel.
   */
  public void clear() {
    lineLabels.clear();
    linePanel.removeAll();
    linePanel.revalidate();
    linePanel.repaint();
  }
}
