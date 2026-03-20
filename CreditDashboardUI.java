package project;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class CreditDashboardUI extends JFrame {
	private JPanel contentPane;
    private JTable table;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CreditDashboardUI frame = new CreditDashboardUI();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CreditDashboardUI() {
        setTitle("Credit Management System - Merchant Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1100, 700);
        
        // Define Theme Colors (Matching your design language)
        Color sidebarColor = new Color(248, 249, 250);
        Color primaryBlue = new Color(0, 71, 171);
        Color bgWhite = Color.WHITE;

        contentPane = new JPanel();
        contentPane.setBackground(bgWhite);
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

     // --- 1. SIDEBAR NAVIGATION ---
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 700));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.LIGHT_GRAY));

        // System Title Section (Logo + Credit Management System)
        JPanel logoContainer = new JPanel();
        logoContainer.setLayout(new BoxLayout(logoContainer, BoxLayout.Y_AXIS));
        logoContainer.setBackground(sidebarColor);
        logoContainer.setBorder(new EmptyBorder(30, 20, 20, 10));

        JLabel lblLogo = new JLabel("Credit Management System");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblLogo.setForeground(primaryBlue);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSystemName = new JLabel("Credit Management System");
        lblSystemName.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSystemName.setForeground(Color.GRAY);
        lblSystemName.setAlignmentX(Component.LEFT_ALIGNMENT);

        logoContainer.add(lblLogo);
        logoContainer.add(Box.createVerticalStrut(5)); 
        logoContainer.add(lblSystemName);
        sidebar.add(logoContainer);
        sidebar.add(Box.createVerticalStrut(10));

        // Sidebar Menu Items
        String[] menuItems = {"Dashboard", "Staff Management", "Credit Ledger", "Reports", "Settings"};
        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(230, 45));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorder(new EmptyBorder(0, 20, 0, 0));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(10));
        }
        contentPane.add(sidebar, BorderLayout.WEST);

     // --- 2. MAIN CONTENT AREA ---
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgWhite);
        mainPanel.setLayout(new BorderLayout(0, 0));
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        contentPane.add(mainPanel, BorderLayout.CENTER);

        // Modified Header Section with App Name
        JPanel header = new JPanel();
        header.setLayout(new BorderLayout());
        header.setBackground(bgWhite);

        // Left Side: Welcome Message
        JPanel welcomePanel = new JPanel(new GridLayout(2, 1));
        welcomePanel.setBackground(bgWhite);

        JLabel lblAppName = new JLabel("CREDIT MANAGEMENT SYSTEM"); // Project Title
        lblAppName.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblAppName.setForeground(primaryBlue);

        JLabel lblWelcome = new JLabel("Welcome back, Merchant!"); // Welcome Message
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 26));

        welcomePanel.add(lblAppName);
        welcomePanel.add(lblWelcome);

        header.add(welcomePanel, BorderLayout.WEST);
        mainPanel.add(header, BorderLayout.NORTH);

        // --- 3. STATS CARDS SECTION ---
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(bgWhite);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsPanel.setBackground(bgWhite);
        cardsPanel.setMaximumSize(new Dimension(1000, 120));
        
        cardsPanel.add(createStatCard("Total Outstandings", "Rs. 55,000", new Color(255, 87, 34))); // Orange
        cardsPanel.add(createStatCard("Daily Collections", "Rs. 12,500", new Color(76, 175, 80))); // Green
        cardsPanel.add(createStatCard("Active Customers", "48", primaryBlue));
        
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(cardsPanel);
        centerPanel.add(Box.createVerticalStrut(30));

        // --- 4. RECENT TRANSACTIONS TABLE ---
        JLabel lblTable = new JLabel("Staff Management & Recent Activity");
        lblTable.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTable.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(lblTable);
        centerPanel.add(Box.createVerticalStrut(15));

        String[] columns = {"Staff Member", "Contact", "Role", "Status", "Join Date"};
        Object[][] data = {
            {"Ramesh Sharma", "ramesh@khata.com", "Manager", "Active", "2024-01-15"},
            {"Sita Gurung", "sita@khata.com", "Accountant", "Active", "2024-02-20"},
            {"Krishna Thapa", "krishna@khata.com", "Sales", "Active", "2024-03-10"},
            {"Maya Rai", "maya@khata.com", "Support", "Inactive", "2023-12-05"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns);
        table = new JTable(model);
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        centerPanel.add(scrollPane);
    }

    // Helper method to create stats cards like in Image 10/11
    private JPanel createStatCard(String title, String value, Color accent) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblTitle.setForeground(Color.GRAY);
        
        JLabel lblVal = new JLabel(value);
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblVal.setForeground(accent);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblVal, BorderLayout.CENTER);
        
        return card;
    }
}


