package project;
import javax.swing.*;

import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StaffManagement extends JPanel {
	private JTable staffTable;
    private DefaultTableModel staffModel;

    public StaffManagement() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(30, 30, 30, 30));

        // 1. Header Section
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Staff Management");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.add(lblTitle, BorderLayout.WEST);

        JButton btnAddStaff = new JButton("+ Add New Staff");
        btnAddStaff.setBackground(new Color(0, 71, 171)); // Primary Blue
        btnAddStaff.setForeground(Color.WHITE);
        btnAddStaff.setFocusPainted(false);
        btnAddStaff.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.add(btnAddStaff, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // 2. Center Section: Table
        String[] columns = {"Staff ID", "Full Name", "Role", "Phone", "Email", "Status"};
        staffModel = new DefaultTableModel(columns, 0);
        
        // Dummy Data for Preview
        staffModel.addRow(new Object[]{"S001", "Niraj Gupta", "Manager", "9841000000", "niraj@example.com", "Active"});
        staffModel.addRow(new Object[]{"S002", "Sita Rana", "Cashier", "9800000000", "sita@example.com", "Active"});
        staffModel.addRow(new Object[]{"S003", "Kiran KC", "Accountant", "9811111111", "kiran@example.com", "On Leave"});

        staffTable = new JTable(staffModel);
        staffTable.setRowHeight(40);
        staffTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        staffTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        staffTable.getTableHeader().setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(staffTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        add(scrollPane, BorderLayout.CENTER);
    }
}


