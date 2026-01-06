import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;
import java.sql.*;

public class SignupDatabase extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;     // name
    private JTextField textField_1;   // email
    private JTextField textField_2;   // password

    // DB credentials
    static final String URL = "jdbc:mysql://localhost:3306/signup_list?useSSL=false";
    static final String USER = "root";
    static final String PASS = "";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                SignupDatabase frame = new SignupDatabase();
                frame.setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    public SignupDatabase() {
        setTitle("User Signup");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(65, 56, 89, 21);
        contentPane.add(lblName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(65, 103, 89, 21);
        contentPane.add(lblEmail);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(65, 142, 89, 19);
        contentPane.add(lblPassword);

        textField = new JTextField();
        textField.setBounds(145, 57, 150, 20);
        contentPane.add(textField);

        textField_1 = new JTextField();
        textField_1.setBounds(145, 104, 150, 20);
        contentPane.add(textField_1);

        textField_2 = new JTextField();
        textField_2.setBounds(145, 142, 150, 20);
        contentPane.add(textField_2);

        JButton btnSignup = new JButton("Signup");
        btnSignup.setBounds(130, 190, 140, 35);
        contentPane.add(btnSignup);

        btnSignup.addActionListener(e -> saveUser());
    }

    // ===== SAVE USER TO DATABASE =====
    private void saveUser() {
        String name = textField.getText();
        String email = textField_1.getText();
        String password = textField_2.getText();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            return;
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            // Check duplicate email
            String check = "SELECT COUNT(*) FROM signup_list WHERE email = ?";
            PreparedStatement cs = conn.prepareStatement(check);
            cs.setString(1, email);
            ResultSet rs = cs.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "Email already registered");
                return;
            }

            // Insert user
            String insert = "INSERT INTO signup_list(name, email, password) VALUES(?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insert);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Signup Successful");

            textField.setText("");
            textField_1.setText("");
            textField_2.setText("");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        }
    }
}
