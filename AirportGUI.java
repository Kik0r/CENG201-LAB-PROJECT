import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

// Simple Swing GUI to interact with PassengerList, BoardingQueue, BoardingStack, and Merge Sort.
public class AirportGUI extends JFrame {

    private AirportSystem system;
    private boolean showSorted;

    // Passenger table components
    private DefaultTableModel passengerTableModel;
    private JTable passengerTable;
    private JLabel passengerHeaderLabel;
    private JButton sortBtn;

    // Queue list components
    private DefaultListModel<String> queueListModel;
    private JLabel queueHeaderLabel;

    // Stack list components
    private DefaultListModel<String> stackListModel;
    private JLabel stackHeaderLabel;

    // Input fields for adding a new passenger
    private JTextField idField;
    private JTextField nameField;
    private JTextField flightField;
    private JComboBox<String> classBox;
    private JTextField groupField;

    // Activity log at the bottom
    private JTextArea logArea;

    public AirportGUI() {
        this.system = new AirportSystem();
        this.showSorted = false;

        setTitle("Airport Passenger & Flight Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 680);
        setMinimumSize(new Dimension(960, 580));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(244, 246, 249));

        add(createTopBar(), BorderLayout.NORTH);
        add(createCenterPanels(), BorderLayout.CENTER);
        add(createBottomArea(), BorderLayout.SOUTH);

        loadSampleData();
    }

    // Top bar with title and quick actions
    private JPanel createTopBar() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(30, 58, 95));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("Airport Passenger & Flight Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        topPanel.add(title, BorderLayout.WEST);

        JPanel rightButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightButtons.setOpaque(false);

        JButton loadDemoBtn = new JButton("Load Sample Data");
        loadDemoBtn.addActionListener(e -> loadSampleData());

        JButton clearBtn = new JButton("Clear All");
        clearBtn.addActionListener(e -> {
            system = new AirportSystem();
            showSorted = false;
            sortBtn.setText("Sort by Class");
            refreshAllViews();
            addLog("System cleared.");
        });

        rightButtons.add(loadDemoBtn);
        rightButtons.add(clearBtn);
        topPanel.add(rightButtons, BorderLayout.EAST);

        return topPanel;
    }

    // Three columns: Linked List, FIFO Queue, and LIFO Stack
    private JPanel createCenterPanels() {
        JPanel center = new JPanel(new GridLayout(1, 3, 12, 0));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        center.add(createPassengerPanel());
        center.add(createQueuePanel());
        center.add(createStackPanel());

        return center;
    }

    // Left column: PassengerList (Singly Linked List + Merge Sort)
    private JPanel createPassengerPanel() {
        JPanel panel = createCardPanel();

        passengerHeaderLabel = new JLabel("Passenger List (Linked List: 0)");
        passengerHeaderLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(passengerHeaderLabel, BorderLayout.NORTH);

        String[] columns = {"ID", "Name", "Flight", "Class", "Group"};
        passengerTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        passengerTable = new JTable(passengerTableModel);
        passengerTable.setRowHeight(24);
        passengerTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        passengerTable.getColumnModel().getColumn(1).setPreferredWidth(115);
        passengerTable.getColumnModel().getColumn(2).setPreferredWidth(65);
        passengerTable.getColumnModel().getColumn(3).setPreferredWidth(70);
        passengerTable.getColumnModel().getColumn(4).setPreferredWidth(45);

        panel.add(new JScrollPane(passengerTable), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 6, 6));
        btnPanel.setOpaque(false);

        sortBtn = new JButton("Sort by Class");
        sortBtn.addActionListener(e -> {
            showSorted = !showSorted;
            sortBtn.setText(showSorted ? "Original Order" : "Sort by Class");
            refreshPassengerTable();
            addLog(showSorted
                    ? "Sorted passengers by ticketClass using Merge Sort."
                    : "Switched passenger table back to Linked List order.");
        });

        JButton findBtn = new JButton("Find by ID");
        findBtn.addActionListener(e -> handleFindPassenger());

        JButton removeBtn = new JButton("Remove Passenger");
        removeBtn.addActionListener(e -> handleRemovePassenger());

        JButton sendToQueueBtn = new JButton("Add to Queue ->");
        sendToQueueBtn.addActionListener(e -> handleEnqueueSelected());

        btnPanel.add(sortBtn);
        btnPanel.add(findBtn);
        btnPanel.add(removeBtn);
        btnPanel.add(sendToQueueBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    // Middle column: BoardingQueue (FIFO)
    private JPanel createQueuePanel() {
        JPanel panel = createCardPanel();

        queueHeaderLabel = new JLabel("Boarding Queue (FIFO: 0)");
        queueHeaderLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(queueHeaderLabel, BorderLayout.NORTH);

        queueListModel = new DefaultListModel<>();
        JList<String> queueList = new JList<>(queueListModel);
        queueList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panel.add(new JScrollPane(queueList), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 6, 6));
        btnPanel.setOpaque(false);

        JButton enqueueBtn = new JButton("Add Request");
        enqueueBtn.addActionListener(e -> handleManualEnqueue());

        JButton processBtn = new JButton("Process Next ->");
        processBtn.addActionListener(e -> handleProcessNext());

        btnPanel.add(enqueueBtn);
        btnPanel.add(processBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    // Right column: BoardingStack (LIFO)
    private JPanel createStackPanel() {
        JPanel panel = createCardPanel();

        stackHeaderLabel = new JLabel("Boarding Stack (LIFO: 0)");
        stackHeaderLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        panel.add(stackHeaderLabel, BorderLayout.NORTH);

        stackListModel = new DefaultListModel<>();
        JList<String> stackList = new JList<>(stackListModel);
        stackList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panel.add(new JScrollPane(stackList), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 6, 6));
        btnPanel.setOpaque(false);

        JButton pushBtn = new JButton("Push Record");
        pushBtn.addActionListener(e -> handleManualPush());

        JButton peekBtn = new JButton("Peek Top");
        peekBtn.addActionListener(e -> handlePeekStack());

        JButton popBtn = new JButton("Pop Top");
        popBtn.addActionListener(e -> handlePopStack());

        btnPanel.add(pushBtn);
        btnPanel.add(peekBtn);
        btnPanel.add(popBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    // Bottom section: Add Passenger form + activity log
    private JPanel createBottomArea() {
        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));

        // Add passenger form
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 216, 224)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

        idField = new JTextField(5);
        nameField = new JTextField(12);
        flightField = new JTextField("TK1923", 7);
        classBox = new JComboBox<>(new String[]{"First", "Business", "Economy"});
        groupField = new JTextField("1", 3);

        JButton addPassengerBtn = new JButton("Add Passenger");
        addPassengerBtn.addActionListener(e -> handleAddPassenger());

        formPanel.add(new JLabel("ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Flight:"));
        formPanel.add(flightField);
        formPanel.add(new JLabel("Class:"));
        formPanel.add(classBox);
        formPanel.add(new JLabel("Group:"));
        formPanel.add(groupField);
        formPanel.add(addPassengerBtn);

        // Activity log
        logArea = new JTextArea(5, 80);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Activity Log"));

        bottom.add(formPanel, BorderLayout.NORTH);
        bottom.add(logScroll, BorderLayout.CENTER);
        return bottom;
    }

    // Helper for consistent white card styling
    private JPanel createCardPanel() {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 216, 224)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        return card;
    }

    // Loads sample data similar to Task 4 so the user can test immediately
    private void loadSampleData() {
        system = new AirportSystem();
        showSorted = false;
        if (sortBtn != null) {
            sortBtn.setText("Sort by Class");
        }

        system.addPassenger(new Passenger(201, "Kerem Aydin", "TK1923", "Economy", 4));
        system.addPassenger(new Passenger(202, "Selin Yildiz", "TK1923", "Business", 2));
        system.addPassenger(new Passenger(203, "Burak Celik", "TK2045", "First", 1));
        system.addPassenger(new Passenger(204, "Deniz Sahin", "TK1923", "Economy", 3));
        system.addPassenger(new Passenger(205, "Ece Koc", "TK2045", "First", 1));
        system.addPassenger(new Passenger(206, "Mert Aksoy", "TK3010", "Business", 2));

        system.addBoardingRequest(new BoardingRequest(201, "TK1923", System.currentTimeMillis() / 1000));
        system.addBoardingRequest(new BoardingRequest(202, "TK1923", System.currentTimeMillis() / 1000 + 10));
        system.addBoardingRequest(new BoardingRequest(203, "TK2045", System.currentTimeMillis() / 1000 + 20));

        system.addBoardingRecord(new BoardingRecord(206, "TK3010", System.currentTimeMillis() / 1000 - 30));

        refreshAllViews();
        addLog("Loaded sample airport data (6 passengers, 3 waiting requests, 1 stack record).");
    }

    // Button handlers
    private void handleAddPassenger() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String flight = flightField.getText().trim();
            String ticketClass = (String) classBox.getSelectedItem();
            int group = Integer.parseInt(groupField.getText().trim());

            if (name.isEmpty() || flight.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in name and flight number.");
                return;
            }

            if (system.findPassenger(id) != null) {
                JOptionPane.showMessageDialog(this, "A passenger with ID " + id + " already exists.");
                return;
            }

            Passenger p = new Passenger(id, name, flight, ticketClass, group);
            system.addPassenger(p);
            refreshPassengerTable();
            addLog("Added passenger: " + p);

            idField.setText("");
            nameField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID and Group must be valid integers.");
        }
    }

    private void handleFindPassenger() {
        String input = JOptionPane.showInputDialog(this, "Enter Passenger ID to search:");
        if (input == null || input.trim().isEmpty()) {
            return;
        }
        try {
            int id = Integer.parseInt(input.trim());
            Passenger found = system.findPassenger(id);
            if (found != null) {
                JOptionPane.showMessageDialog(this, "Found:\n" + found);
                addLog("Found passenger ID " + id + ": " + found.getName());
            } else {
                JOptionPane.showMessageDialog(this, "Passenger with ID " + id + " not found.");
                addLog("Search ID " + id + ": not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a numeric ID.");
        }
    }

    private void handleRemovePassenger() {
        int selectedRow = passengerTable.getSelectedRow();
        int id;

        if (selectedRow >= 0) {
            id = (int) passengerTableModel.getValueAt(selectedRow, 0);
        } else {
            String input = JOptionPane.showInputDialog(this, "Enter Passenger ID to remove:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }
            try {
                id = Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a numeric ID.");
                return;
            }
        }

        boolean removed = system.removePassenger(id);
        if (removed) {
            refreshPassengerTable();
            addLog("Removed passenger with ID " + id + " from Linked List.");
        } else {
            JOptionPane.showMessageDialog(this, "Passenger ID " + id + " not found.");
        }
    }

    private void handleEnqueueSelected() {
        int selectedRow = passengerTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Select a passenger from the table first.");
            return;
        }

        int id = (int) passengerTableModel.getValueAt(selectedRow, 0);
        String flight = (String) passengerTableModel.getValueAt(selectedRow, 2);
        long now = System.currentTimeMillis() / 1000;

        BoardingRequest req = new BoardingRequest(id, flight, now);
        system.addBoardingRequest(req);
        refreshQueueList();
        addLog("Enqueued request: " + req);
    }

    private void handleManualEnqueue() {
        String idText = JOptionPane.showInputDialog(this, "Enter Passenger ID for boarding request:");
        if (idText == null || idText.trim().isEmpty()) {
            return;
        }
        try {
            int id = Integer.parseInt(idText.trim());
            Passenger p = system.findPassenger(id);
            String flight;

            if (p != null) {
                flight = p.getFlightNumber();
            } else {
                flight = JOptionPane.showInputDialog(this, "Enter Flight Number (e.g. TK1923):");
                if (flight == null || flight.trim().isEmpty()) {
                    return;
                }
                flight = flight.trim();
            }

            BoardingRequest req = new BoardingRequest(id, flight, System.currentTimeMillis() / 1000);
            system.addBoardingRequest(req);
            refreshQueueList();
            addLog("Enqueued request: " + req);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.");
        }
    }

    private void handleProcessNext() {
        BoardingRecord record = system.processBoardingRequest();
        if (record == null) {
            JOptionPane.showMessageDialog(this, "Boarding queue is currently empty.");
            return;
        }
        refreshQueueList();
        refreshStackList();
        addLog("Processed (dequeue -> push): " + record);
    }

    private void handleManualPush() {
        String idText = JOptionPane.showInputDialog(this, "Enter Passenger ID for boarding record:");
        if (idText == null || idText.trim().isEmpty()) {
            return;
        }
        try {
            int id = Integer.parseInt(idText.trim());
            Passenger p = system.findPassenger(id);
            String flight = (p != null) ? p.getFlightNumber()
                    : JOptionPane.showInputDialog(this, "Enter Flight Number:");

            if (flight == null || flight.trim().isEmpty()) {
                return;
            }

            BoardingRecord record = new BoardingRecord(id, flight.trim(), System.currentTimeMillis() / 1000);
            system.addBoardingRecord(record);
            refreshStackList();
            addLog("Pushed record to stack: " + record);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.");
        }
    }

    private void handlePeekStack() {
        BoardingRecord top = system.getBoardingStack().peek();
        if (top == null) {
            JOptionPane.showMessageDialog(this, "Boarding stack is empty.");
        } else {
            JOptionPane.showMessageDialog(this, "Top of Stack (Most Recent):\n" + top);
            addLog("Peeked top record: " + top);
        }
    }

    private void handlePopStack() {
        BoardingRecord popped = system.getBoardingStack().pop();
        if (popped == null) {
            JOptionPane.showMessageDialog(this, "Boarding stack is empty.");
            return;
        }
        refreshStackList();
        addLog("Popped record from stack: " + popped);
    }

    // Refresh UI tables/lists from our custom data structures
    private void refreshAllViews() {
        refreshPassengerTable();
        refreshQueueList();
        refreshStackList();
    }

    private void refreshPassengerTable() {
        passengerTableModel.setRowCount(0);
        Passenger[] passengers = showSorted
                ? system.sortPassengersByTicketClass()
                : system.getPassengerList().toArray();

        for (Passenger p : passengers) {
            passengerTableModel.addRow(new Object[]{
                    p.getPassengerId(),
                    p.getName(),
                    p.getFlightNumber(),
                    p.getTicketClass(),
                    p.getBoardingGroup()
            });
        }

        String mode = showSorted ? "Sorted" : "Linked List";
        passengerHeaderLabel.setText("Passenger List (" + mode + ": " + passengers.length + ")");
    }

    private void refreshQueueList() {
        queueListModel.clear();
        BoardingRequest[] requests = system.getBoardingQueue().toArray();
        for (int i = 0; i < requests.length; i++) {
            String tag = (i == 0) ? " [FRONT]" : "";
            queueListModel.addElement((i + 1) + ". ID=" + requests[i].getPassengerId()
                    + " | " + requests[i].getFlightNumber()
                    + " | t=" + requests[i].getRequestTime() + tag);
        }
        queueHeaderLabel.setText("Boarding Queue (FIFO: " + requests.length + ")");
    }

    private void refreshStackList() {
        stackListModel.clear();
        BoardingRecord[] records = system.getBoardingStack().toArray();
        for (int i = 0; i < records.length; i++) {
            String tag = (i == 0) ? " [TOP]" : "";
            stackListModel.addElement((i + 1) + ". ID=" + records[i].getPassengerId()
                    + " | " + records[i].getFlightNumber()
                    + " | t=" + records[i].getRequestTime() + tag);
        }
        stackHeaderLabel.setText("Boarding Stack (LIFO: " + records.length + ")");
    }

    private void addLog(String message) {
        logArea.append("> " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AirportGUI gui = new AirportGUI();
            gui.setVisible(true);
        });
    }
}
