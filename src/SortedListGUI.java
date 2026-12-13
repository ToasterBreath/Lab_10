import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class SortedListGUI extends JFrame {

    private final SortedList sortedList;
    private final List<String> operationLogs;

    private JTextField addInputField;
    private JTextField searchInputField;
    private JTextArea displayTextArea;
    private JLabel statusLabel;

    public SortedListGUI() {
        this.sortedList = new SortedList();
        this.operationLogs = new ArrayList<>();

        initUI();
        updateDisplay();
    }

    private void initUI() {
        setTitle("SortedList - Lexicographical Binary Search GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setMinimumSize(new Dimension(550, 450));
        setLocationRelativeTo(null);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Top Controls Panel
        JPanel controlsPanel = createControlsPanel();
        mainPanel.add(controlsPanel, BorderLayout.NORTH);

        // Center Display Panel
        JPanel displayPanel = createDisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.CENTER);

        // Bottom Status Bar
        JPanel statusPanel = createStatusPanel();
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createControlsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder("List Operations"),
                new EmptyBorder(8, 8, 8, 8)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Add String
        JLabel addLabel = new JLabel("Enter String to Add:");
        addLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        panel.add(addLabel, gbc);

        addInputField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        panel.add(addInputField, gbc);

        JButton addButton = new JButton("Add to List");
        addButton.setBackground(new Color(220, 240, 255));
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        panel.add(addButton, gbc);

        // Row 1: Search String
        JLabel searchLabel = new JLabel("Enter String to Search:");
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        panel.add(searchLabel, gbc);

        searchInputField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        panel.add(searchInputField, gbc);

        JButton searchButton = new JButton("Binary Search");
        searchButton.setBackground(new Color(220, 255, 230));
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        panel.add(searchButton, gbc);

        // Row 2: Action Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton clearButton = new JButton("Clear List");
        JButton sampleDataButton = new JButton("Load Sample Data");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(sampleDataButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panel.add(buttonPanel, gbc);

        // Event Listeners
        ActionListener addAction = e -> handleAddString();
        addButton.addActionListener(addAction);
        addInputField.addActionListener(addAction);

        ActionListener searchAction = e -> handleSearchString();
        searchButton.addActionListener(searchAction);
        searchInputField.addActionListener(searchAction);

        clearButton.addActionListener(e -> handleClearList());
        sampleDataButton.addActionListener(e -> handleLoadSampleData());
        exitButton.addActionListener(e -> System.exit(0));

        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new TitledBorder("Sorted List Content & Operations Log"));

        displayTextArea = new JTextArea();
        displayTextArea.setEditable(false);
        displayTextArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayTextArea.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(displayTextArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                new EmptyBorder(4, 6, 4, 6)
        ));

        statusLabel = new JLabel("Ready. Enter strings to add or search.");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(statusLabel, BorderLayout.WEST);

        return panel;
    }

    private void handleAddString() {
        String input = addInputField.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a non-empty string to add.", "Empty Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String textToAdd = input.trim();
        int insertedIndex = sortedList.insert(textToAdd);
        String logEntry = String.format("[ADD] Inserted \"%s\" at index %d (Total elements: %d)",
                textToAdd, insertedIndex, sortedList.size());
        operationLogs.add(logEntry);

        statusLabel.setText(String.format("Added \"%s\" at index %d.", textToAdd, insertedIndex));
        addInputField.setText("");
        addInputField.requestFocusInWindow();

        updateDisplay();
    }

    private void handleSearchString() {
        String input = searchInputField.getText();
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term.", "Empty Search", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String target = input.trim();
        SortedList.SearchResult result = sortedList.search(target);

        String logEntry;
        if (result.isFound()) {
            logEntry = String.format("[SEARCH] Element \"%s\" FOUND at index %d.", result.getTarget(), result.getIndex());
            statusLabel.setText(String.format("Search: Found \"%s\" at index %d.", result.getTarget(), result.getIndex()));
        } else {
            logEntry = String.format("[SEARCH] Element \"%s\" NOT FOUND. Location where it would be: index %d.",
                    result.getTarget(), result.getIndex());
            statusLabel.setText(String.format("Search: \"%s\" not found. It would be at index %d.", result.getTarget(), result.getIndex()));
        }

        operationLogs.add(logEntry);
        searchInputField.selectAll();
        searchInputField.requestFocusInWindow();

        updateDisplay();
    }

    private void handleClearList() {
        if (sortedList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "The list is already empty.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear the list?", "Confirm Clear",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            sortedList.clear();
            operationLogs.add("[CLEAR] List cleared of all elements.");
            statusLabel.setText("List cleared.");
            updateDisplay();
        }
    }

    private void handleLoadSampleData() {
        String[] samples = {"Mango", "Apple", "Banana", "Orange", "Cherry", "Grapes", "Pineapple"};
        for (String sample : samples) {
            int idx = sortedList.insert(sample);
            operationLogs.add(String.format("[ADD (Sample)] Inserted \"%s\" at index %d", sample, idx));
        }
        statusLabel.setText("Loaded " + samples.length + " sample strings.");
        updateDisplay();
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();

        sb.append("======================================================================\n");
        sb.append("                     CURRENT SORTED LIST (Size: ").append(sortedList.size()).append(")\n");
        sb.append("======================================================================\n");

        if (sortedList.isEmpty()) {
            sb.append(" [List is currently empty]\n");
        } else {
            for (int i = 0; i < sortedList.size(); i++) {
                sb.append(String.format(" [%2d] : %s\n", i, sortedList.get(i)));
            }
        }

        sb.append("\n======================================================================\n");
        sb.append("                         OPERATIONS LOG\n");
        sb.append("======================================================================\n");

        if (operationLogs.isEmpty()) {
            sb.append(" [No operations performed yet]\n");
        } else {
            for (int i = 0; i < operationLogs.size(); i++) {
                sb.append(String.format(" (%d) %s\n", i + 1, operationLogs.get(i)));
            }
        }

        displayTextArea.setText(sb.toString());
        displayTextArea.setCaretPosition(displayTextArea.getDocument().getLength());
    }
}
