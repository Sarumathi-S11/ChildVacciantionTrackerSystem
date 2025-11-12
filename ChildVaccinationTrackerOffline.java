import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

class Child {
    int id;
    String name;
    int age;
    String vaccine;
    String date;
    String status;

    public Child(int id, String name, int age, String vaccine, String date, String status) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.vaccine = vaccine;
        this.date = date;
        this.status = status;
    }
}

public class ChildVaccinationTrackerOffline extends JFrame {
    private JTextField txtId, txtName, txtAge, txtVaccine, txtDate, txtStatus;
    private JTable table;
    private DefaultTableModel model;
    private java.util.List<Child> records = new ArrayList<>();
    private int nextId = 1;

    public ChildVaccinationTrackerOffline() {
        setTitle("💉 Child Vaccination Tracker System (Offline)");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 255));

        // Title Label
        JLabel lblTitle = new JLabel("CHILD VACCINATION TRACKER SYSTEM", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        lblTitle.setForeground(new Color(25, 25, 112));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBackground(new Color(230, 248, 255));
        formPanel.setBorder(BorderFactory.createTitledBorder("🧒 Child Information"));

        formPanel.add(new JLabel("Child ID:"));
        txtId = new JTextField("Auto Generated");
        txtId.setEditable(false);
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Vaccine Name:"));
        txtVaccine = new JTextField();
        formPanel.add(txtVaccine);

        formPanel.add(new JLabel("Vaccination Date (YYYY-MM-DD):"));
        txtDate = new JTextField();
        formPanel.add(txtDate);

        formPanel.add(new JLabel("Status (Pending/Completed):"));
        txtStatus = new JTextField();
        formPanel.add(txtStatus);

        add(formPanel, BorderLayout.WEST);

        // Table Panel
        String[] columns = {"ID", "Name", "Age", "Vaccine", "Date", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setBackground(new Color(255, 250, 250));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 15, 15));
        buttonPanel.setBackground(new Color(230, 230, 250));

        JButton btnAdd = new JButton("➕ Add");
        JButton btnUpdate = new JButton("🔄 Update");
        JButton btnDelete = new JButton("🗑 Delete");
        JButton btnView = new JButton("👁 View All");
        JButton btnSave = new JButton("💾 Save to File");

        JButton[] buttons = {btnAdd, btnUpdate, btnDelete, btnView, btnSave};
        for (JButton b : buttons) {
            b.setFont(new Font("Segoe UI", Font.BOLD, 14));
            b.setBackground(new Color(70, 130, 180));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createEtchedBorder());
            buttonPanel.add(b);
        }

        add(buttonPanel, BorderLayout.SOUTH);

        // Event Listeners
        btnAdd.addActionListener(e -> addRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnView.addActionListener(e -> refreshTable());
        btnSave.addActionListener(e -> saveToFile());
    }

    // Add Record
    private void addRecord() {
        try {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String vaccine = txtVaccine.getText();
            String date = txtDate.getText();
            String status = txtStatus.getText();

            Child c = new Child(nextId++, name, age, vaccine, date, status);
            records.add(c);
            JOptionPane.showMessageDialog(this, "✅ Record Added Successfully!");
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter valid details!");
        }
    }

    // Update Record
    private void updateRecord() {
        try {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "⚠️ Please select a record to update!");
                return;
            }
            Child c = records.get(row);
            c.name = txtName.getText();
            c.age = Integer.parseInt(txtAge.getText());
            c.vaccine = txtVaccine.getText();
            c.date = txtDate.getText();
            c.status = txtStatus.getText();

            JOptionPane.showMessageDialog(this, "✅ Record Updated!");
            refreshTable();
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "⚠️ Error updating record!");
        }
    }

    // Delete Record
    private void deleteRecord() {
        int row = table.getSelectedRow();
        if (row != -1) {
            records.remove(row);
            JOptionPane.showMessageDialog(this, "🗑 Record Deleted!");
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ Please select a record to delete!");
        }
    }

    // Refresh Table
    private void refreshTable() {
        model.setRowCount(0);
        for (Child c : records) {
            model.addRow(new Object[]{c.id, c.name, c.age, c.vaccine, c.date, c.status});
        }
    }

    // Clear Fields
    private void clearFields() {
        txtName.setText("");
        txtAge.setText("");
        txtVaccine.setText("");
        txtDate.setText("");
        txtStatus.setText("");
    }

    // Save to File
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("child_vaccination_data.txt"))) {
            for (Child c : records) {
                pw.println(c.id + "," + c.name + "," + c.age + "," + c.vaccine + "," + c.date + "," + c.status);
            }
            JOptionPane.showMessageDialog(this, "💾 Data Saved to File: child_vaccination_data.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Error saving file!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChildVaccinationTrackerOffline().setVisible(true));
    }
}
