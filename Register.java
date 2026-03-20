package project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Register extends JFrame {
	private JPanel contentPane;
    private JTextField txtFullName;
    private JTextField txtPhone;
    private JTextField txtBusinessName;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Register frame = new Register();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Register() {
        setTitle("Credit Management - Create Account");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Set size matching the login window
        setBounds(100, 100, 480, 720); 
        setResizable(false);
        
        // Define colors based on upper photos
        Color primaryBlue = new Color(0, 71, 171); // #0047AB
        Color backgroundWhite = Color.WHITE;
        Color labelGrey = new Color(102, 102, 102);

        // Content Pane
        contentPane = new JPanel();
        contentPane.setBackground(backgroundWhite);
        contentPane.setBorder(new EmptyBorder(30, 40, 30, 40)); // Consistent margins
        setContentPane(contentPane);
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));

        // 1. Branding Header (Matching Upper Photo)
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(backgroundWhite);
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        // Blue Ledger Icon Placeholder (Replicating the logo from Image 1)
     // Blue Ledger Icon Placeholder ko sato yo code use garnu hos:
        JPanel logoIcon = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                
                // Anti-aliasing for smooth circles (IMPORTANT for visual quality)
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 1. Draw a generic Blue Circular Background (Matching Image 11/12 style)
                g2.setColor(new Color(0, 71, 171)); // Professional Blue
                g2.fillOval(0, 0, 70, 70); // Fill the generic visual initials circular circle
                
                // 2. Draw Initials Text generic visual initials (Matching Merchant Kumar style from Image 11)
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 30)); // Large bold visual font generic visual initials
                
                // Center the initials 'KA' (for generic visual initials Khata App)
                FontMetrics fm = g2.getFontMetrics();
                int x = (70 - fm.stringWidth("KA")) / 2;
                int y = ((70 - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString("KA", x, y); 
            }
        };
        logoIcon.setPreferredSize(new Dimension(70, 70));
        logoIcon.setBackground(backgroundWhite);
        headerPanel.add(logoIcon);
        contentPane.add(headerPanel);

        // 2. Titles (Matching Upper Photo)
        contentPane.add(Box.createVerticalStrut(20)); // Spacing
        JLabel lblTitle = new JLabel("Create Your Account");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblTitle);

        JLabel lblSubTitle = new JLabel("Join Credit Manager to manage your ledgers simply");
        lblSubTitle.setForeground(labelGrey);
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(lblSubTitle);
        contentPane.add(Box.createVerticalStrut(35)); // Larger spacing before fields

        // 3. Input Fields Section
        
        // Full Name Field
        addInputLabeledField("Full Name", txtFullName = new JTextField());
        contentPane.add(Box.createVerticalStrut(15)); // Field Spacing

        // Phone Number Field (Consistent with upper photo style)
        txtPhone = new JTextField();
        txtPhone.setText("+977 "); // Pre-fill with country code like in Image 1
        addInputLabeledField("Phone Number", txtPhone);
        contentPane.add(Box.createVerticalStrut(15));

        // Business/Shop Name Field (Contextual to Credit Management System)
        addInputLabeledField("Business Name (Optional)", txtBusinessName = new JTextField());
        contentPane.add(Box.createVerticalStrut(15));

        // Password Field
        txtPassword = new JPasswordField();
        addInputLabeledField("Password", txtPassword);
        contentPane.add(Box.createVerticalStrut(15));

        // Confirm Password Field (Data integrity best practice)
        txtConfirmPassword = new JPasswordField();
        addInputLabeledField("Confirm Password", txtConfirmPassword);
        contentPane.add(Box.createVerticalStrut(30)); // Spacing before button

        // 4. Primary Call to Action Button
        JButton btnRegister = new JButton("Sign Up");
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setBackground(primaryBlue);
        btnRegister.setOpaque(true);
        btnRegister.setBorderPainted(false);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setMaximumSize(new Dimension(Short.MAX_VALUE, 50)); // Full width like Image 1
        contentPane.add(btnRegister);
        contentPane.add(Box.createVerticalStrut(25));

        // 5. Secondary Options (Divider and Alternative Sign Up)
        
        // Horizontal Divider "Or continue with" (Replicating Image 1)
        JPanel dividerPanel = new JPanel();
        dividerPanel.setBackground(backgroundWhite);
        dividerPanel.setLayout(new BoxLayout(dividerPanel, BoxLayout.X_AXIS));
        
        JSeparator sep1 = new JSeparator(SwingConstants.HORIZONTAL);
        sep1.setForeground(Color.LIGHT_GRAY);
        
        JLabel lblOr = new JLabel("  Or register with  ");
        lblOr.setForeground(labelGrey);
        
        JSeparator sep2 = new JSeparator(SwingConstants.HORIZONTAL);
        sep2.setForeground(Color.LIGHT_GRAY);
        
        dividerPanel.add(sep1);
        dividerPanel.add(lblOr);
        dividerPanel.add(sep2);
        dividerPanel.add(Box.createHorizontalStrut(10));
        contentPane.add(dividerPanel);
        contentPane.add(Box.createVerticalStrut(20));

        // Alternative: Continue with Google Button (Matching Image 1 style)
        JButton btnGoogle = new JButton("  Continue with Google");
        //btnGoogle.setIcon(new ImageIcon(new ImageIcon(KhataRegisterUI.class.getResource("/resources/google_logo.png")).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH))); 
        // NOTE: Replace "/resources/google_logo.png" with the path to your google logo file.
        btnGoogle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btnGoogle.setForeground(Color.BLACK);
        btnGoogle.setBackground(Color.WHITE);
        btnGoogle.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1)); // Faint border
        btnGoogle.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGoogle.setMaximumSize(new Dimension(Short.MAX_VALUE, 45));
        contentPane.add(btnGoogle);
        contentPane.add(Box.createVerticalStrut(30));

        // 6. Footer Link back to Login (Matching Image 1)
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(backgroundWhite);
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        
        JLabel lblHaveAcc = new JLabel("Already have an account?");
        lblHaveAcc.setForeground(labelGrey);
        
        JLabel lblLogin = new JLabel("Login");
        lblLogin.setForeground(primaryBlue);
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblLogin.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Hand cursor on hover
        
        // Optional action to navigate back to login screen
        lblLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                // To do: Show Login Screen, Hide Register Screen
                JOptionPane.showMessageDialog(null, "Navigating to Login Screen");
            }
        });

        footerPanel.add(lblHaveAcc);
        footerPanel.add(lblLogin);
        contentPane.add(footerPanel);

        // Final layout adjustment
        contentPane.add(Box.createVerticalGlue()); // Push content up
    }
    
    // Helper method to create labeled input fields consistently
    private void addInputLabeledField(String labelText, JTextField textField) {
        Color labelGrey = new Color(102, 102, 102);
        
        // Inner Container for label+field
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Label
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13)); // Smaller bold label like Image 1
        label.setForeground(labelGrey);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // Align left relative to input field
        panel.add(label);
        panel.add(Box.createVerticalStrut(6)); // Label-to-field spacing

        // Text Field Stylization
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        textField.setMaximumSize(new Dimension(Short.MAX_VALUE, 40)); // Fixed height
        // Add minimal internal padding (matching upper photos)
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1), 
            BorderFactory.createEmptyBorder(0, 10, 0, 10)
        ));
        
        panel.add(textField);
        contentPane.add(panel);
    }
}


