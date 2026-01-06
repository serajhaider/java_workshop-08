import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.sql.*;
import java.awt.event.*;

public class LoginPage extends JFrame {

    private JPanel contentPane;
    private JTextField txtName;
    private JLabel lblEmailValue;
    private JLabel lblPasswordValue;

    static final String URL = "jdbc:mysql://localhost:3306/signup_list?useSSL=false";
    static final String USER = "root";
    static final String PASS = "";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                LoginPage frame = new LoginPage();
                frame.setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    public LoginPage() {
        setTitle("Login (Fetch User by Name)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblName = new JLabel("Enter Name:");
        lblName.setBounds(60, 50, 100, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(160, 50, 150, 25);
        contentPane.add(txtName);

        JButton btnFetch = new JButton("Fetch From DB");
        btnFetch.setBounds(140, 95, 140, 30);
        contentPane.add(btnFetch);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(60, 150, 100, 25);
        contentPane.add(lblEmail);

        lblEmailValue = new JLabel("-");
        lblEmailValue.setBounds(160, 150, 200, 25);
        contentPane.add(lblEmailValue);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(60, 185, 100, 25);
        contentPane.add(lblPassword);

        lblPasswordValue = new JLabel("-");
        lblPasswordValue.setBounds(160, 185, 200, 25);
        contentPane.add(lblPasswordValue);

        btnFetch.addActionListener(e -> fetchUser());
    }

    // ===== FETCH USER BY NAME FROM DATABASE =====
    private void fetchUser() {
        String name = txtName.getText();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a name first");
            return;
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            String query = "SELECT email, password FROM signup_list WHERE name = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                lblEmailValue.setText(rs.getString("email"));
                lblPasswordValue.setText(rs.getString("password"));

                JOptionPane.showMessageDialog(this,
                        "User Found — Data Loaded From Database");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No user found with name: " + name);

                lblEmailValue.setText("-");
                lblPasswordValue.setText("-");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        }
    }
}
