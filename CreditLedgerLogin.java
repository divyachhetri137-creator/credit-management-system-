package project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CreditLedgerLogin extends JFrame {
	public CreditLedgerLogin() {
        super("Credit Ledger - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 580);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel with padding
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        mainPanel.setBackground(new Color(245, 247, 250));

        // Center content panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(245, 247, 250));
        centerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Logo / App Icon area
        JLabel logo = new JLabel("📒 e", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 72));
        logo.setForeground(new Color(33, 150, 243));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Welcome Back", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(30, 30, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to manage your credit ledger", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(new Color(100, 100, 120));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Spacing
        centerPanel.add(Box.createVerticalStrut(40));
        centerPanel.add(logo);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(title);
        centerPanel.add(Box.createVerticalStrut(8));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createVerticalStrut(50));

        // ── Form Fields ───────────────────────────────────────────────
        JLabel lblPhone = new JLabel("Phone Number");
        lblPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPhone.setForeground(new Color(60, 60, 80));

        JTextField txtPhone = new JTextField("+977 98XXXXXXXX");
        txtPhone.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPhone.setPreferredSize(new Dimension(300, 50));
        txtPhone.setMaximumSize(new Dimension(300, 50));
        txtPhone.setForeground(new Color(100, 100, 100));
        txtPhone.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 220), 1, true),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
     // Password field
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPassword.setForeground(new Color(60, 60, 80));

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPassword.setPreferredSize(new Dimension(300, 50));
        txtPassword.setMaximumSize(new Dimension(300, 50));
        txtPassword.setEchoChar('•');
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 220), 1, true),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        // Remember me + Forgot password
        JPanel bottomRow = new JPanel(new BorderLayout());
        bottomRow.setMaximumSize(new Dimension(300, 30));
        bottomRow.setBackground(null);

        JCheckBox remember = new JCheckBox("Remember Me");
        remember.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        remember.setForeground(new Color(70, 70, 90));
        remember.setBackground(null);

        JLabel forgot = new JLabel("Forgot Password?", SwingConstants.RIGHT);
        forgot.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        forgot.setForeground(new Color(33, 150, 243));
        forgot.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottomRow.add(remember, BorderLayout.WEST);
        bottomRow.add(forgot, BorderLayout.EAST);

        // Login Button
        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(33, 150, 243));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setPreferredSize(new Dimension(300, 54));
        btnLogin.setMaximumSize(new Dimension(300, 54));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(30, 136, 229));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(new Color(33, 150, 243));
            }
        });

        // ── Add components in order ────────────────────────────────
        centerPanel.add(lblPhone);
        centerPanel.add(Box.createVerticalStrut(6));
        centerPanel.add(txtPhone);
        centerPanel.add(Box.createVerticalStrut(20));

        centerPanel.add(lblPassword);
        centerPanel.add(Box.createVerticalStrut(6));
        centerPanel.add(txtPassword);
        centerPanel.add(Box.createVerticalStrut(12));

        centerPanel.add(bottomRow);
        centerPanel.add(Box.createVerticalStrut(35));

        centerPanel.add(btnLogin);
        centerPanel.add(Box.createVerticalStrut(40));

        // Or continue with
        JLabel or = new JLabel("Or continue with", SwingConstants.CENTER);
        or.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        or.setForeground(new Color(140, 140, 160));
        or.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(or);

        centerPanel.add(Box.createVerticalStrut(20));

        // Google button (simplified)
        JButton btnGoogle = new JButton("G  Continue with Google");
        btnGoogle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGoogle.setForeground(new Color(60, 60, 70));
        btnGoogle.setBackground(Color.WHITE);
        btnGoogle.setFocusPainted(false);
        btnGoogle.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 230), 1, true),
                BorderFactory.createEmptyBorder(12, 20, 12, 20)));
        btnGoogle.setPreferredSize(new Dimension(300, 50));
        btnGoogle.setMaximumSize(new Dimension(300, 50));
        btnGoogle.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(btnGoogle);

        centerPanel.add(Box.createVerticalStrut(30));

        // Sign Up link
        JPanel signupPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        signupPanel.setBackground(null);
        JLabel noAccount = new JLabel("Don't have an account? ");
        noAccount.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        noAccount.setForeground(new Color(100, 100, 120));

        JLabel signUp = new JLabel("Sign Up");
        signUp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signUp.setForeground(new Color(33, 150, 243));
        signUp.setCursor(new Cursor(Cursor.HAND_CURSOR));

        signupPanel.add(noAccount);
        signupPanel.add(signUp);

        centerPanel.add(signupPanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        add(mainPanel);

        // Action listeners (just examples)
        btnLogin.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Login button clicked!\nPhone: " + txtPhone.getText());
        });

        signUp.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(null, "Redirect to Sign Up page");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CreditLedgerLogin());
    }

}
