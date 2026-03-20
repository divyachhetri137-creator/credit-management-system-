package project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CreditLedgerPanel extends JFrame {

    private JPanel contentPane;
    private JPanel mainPanel; // Dashboard ko center part handle garna

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
            	CreditLedgerPanel frame = new CreditLedgerPanel();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CreditLedgerPanel() {
        // Window Title change gareko
        setTitle("Credit Management System - Merchant Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1150, 750);
        
        Color sidebarColor = new Color(248, 249, 250);
        Color primaryBlue = new Color(0, 71, 171);
        Color bgWhite = Color.WHITE;

        contentPane = new JPanel();
        contentPane.setBackground(bgWhite);
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        // --- 1. SIDEBAR NAVIGATION ---
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 700));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.LIGHT_GRAY));

        // Branding Section: Logo + English Title
        JPanel logoContainer = new JPanel();
        logoContainer.setLayout(new BoxLayout(logoContainer, BoxLayout.Y_AXIS));
        logoContainer.setBackground(sidebarColor);
        logoContainer.setBorder(new EmptyBorder(30, 20, 30, 10));

        JLabel lblLogo = new JLabel("CMS Admin"); // Credit Management System ko short form
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblLogo.setForeground(primaryBlue);

        JLabel lblSystemName = new JLabel("Credit Management System");
        lblSystemName.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSystemName.setForeground(Color.GRAY);

        logoContainer.add(lblLogo);
        logoContainer.add(Box.createVerticalStrut(5));
        logoContainer.add(lblSystemName);
        sidebar.add(logoContainer);

        // Sidebar Menu Buttons
        String[] menuItems = {"Dashboard", "Staff Management", "Credit Ledger", "Reports", "Settings"};
        for (String item : menuItems) {
            JButton btn = new JButton(item);
            btn.setMaximumSize(new Dimension(240, 45));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorder(new EmptyBorder(0, 20, 0, 0));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            
            // Action logic: Jaba "Credit Ledger" thichinchha, naya panel load hunchha
            btn.addActionListener(e -> {
                if (item.equals("Credit Ledger")) {
                    switchToCreditLedger();
                } else if (item.equals("Dashboard")) {
                    switchToDefaultHome();
                }
            });
            
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(10));
        }
        contentPane.add(sidebar, BorderLayout.WEST);

        // --- 2. MAIN CONTENT AREA ---
        mainPanel = new JPanel();
        mainPanel.setBackground(bgWhite);
        mainPanel.setLayout(new BorderLayout());
        contentPane.add(mainPanel, BorderLayout.CENTER);

        // Suruma default view dekhaune
        switchToDefaultHome();
    }

    // Home view method
    private void switchToDefaultHome() {
        mainPanel.removeAll();
        JPanel home = new JPanel(new GridBagLayout());
        home.setBackground(Color.WHITE);
        JLabel lbl = new JLabel("Welcome to Credit Management System");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        home.add(lbl);
        mainPanel.add(home, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // Credit Ledger view method
    private void switchToCreditLedger() {
        mainPanel.removeAll();
        // Naya banayeko CreditLedgerPanel yaha add hunchha
        mainPanel.add(new CreditLedgerPanel(), BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}