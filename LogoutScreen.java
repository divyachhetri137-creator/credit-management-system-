package project;
import javax.swing.*;
import java.awt.*;

public class LogoutScreen extends JFrame {

    public LogoutScreen(JFrame previousFrame) {
        super("Logging Out - Credit Management System");
        setSize(420, 280);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(previousFrame);
        setUndecorated(true);  // modern borderless look

        getContentPane().setBackground(new Color(245, 245, 247));

        initComponents(previousFrame);
    }

    private void initComponents(JFrame previousFrame) {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(getContentPane().getBackground());

        JLabel msg = new JLabel("Are you sure you want to logout?", SwingConstants.CENTER);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        msg.setForeground(new Color(40, 40, 60));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        buttonPanel.setBackground(panel.getBackground());

        JButton btnYes = createStyledButton("Yes, Logout", new Color(220, 53, 69));
        JButton btnNo  = createStyledButton("Cancel", new Color(108, 117, 125));

        btnYes.addActionListener(e -> {
            dispose();                           // close logout dialog

            if (previousFrame != null) {
                previousFrame.dispose();         // close the main window
            }

            // TODO: clear session / user data here
            // SessionManager.clearSession();
            // UserSession.getInstance().logout();
            // isLoggedIn = false;  // if you use simple flag

            // Open login screen
            //new Logout().setVisible(true);   // ← must be INSIDE the lambda
            // or: new Login().setVisible(true);
            // or: SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
        });

        buttonPanel.add(btnYes);
        buttonPanel.add(btnNo);

        panel.add(msg, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(140, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    

    // ─────────────────────────────────────────────
    // Temporary test main (remove after testing)
    // ─────────────────────────────────────────────
    /*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LogoutScreen(null).setVisible(true);
        });
    }
    */
}