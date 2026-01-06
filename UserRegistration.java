import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserRegistration extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtPassword;
    private JCheckBox rememberMe;

    // ---- DB Connection ----
    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/register_user", "root", ""
        );
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UserRegistration frame = new UserRegistration();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public UserRegistration() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(90, 35, 80, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(165, 35, 152, 28);
        contentPane.add(txtName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(90, 80, 80, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(165, 80, 152, 28);
        contentPane.add(txtEmail);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(90, 125, 80, 25);
        contentPane.add(lblPassword);

        txtPassword = new JTextField();
        txtPassword.setBounds(165, 125, 152, 28);
        contentPane.add(txtPassword);

        rememberMe = new JCheckBox("Remember Me");
        rememberMe.setBounds(165, 160, 150, 25);
        contentPane.add(rememberMe);

        JLabel msg = new JLabel("");
        msg.setBounds(80, 280, 300, 25);
        contentPane.add(msg);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(90, 200, 100, 28);
        contentPane.add(btnRegister);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(220, 200, 100, 28);
        contentPane.add(btnLogin);

        // -------- REGISTER BUTTON --------
        btnRegister.addActionListener(e -> {
            String name = txtName.getText();
            String email = txtEmail.getText();
            String pass = txtPassword.getText();

            if(name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                msg.setText("Fill all fields");
                return;
            }

            try (Connection con = getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(name,email,password) VALUES(?,?,?)"
                );
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.executeUpdate();

                msg.setText("User Registered Successfully");
                txtName.setText("");
                txtEmail.setText("");
                txtPassword.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                msg.setText("Database Error");
            }
        });

        // -------- LOGIN BUTTON --------
        btnLogin.addActionListener(e -> {
            String email = txtEmail.getText();
            String pass = txtPassword.getText();

            if(email.isEmpty() || pass.isEmpty()) {
                msg.setText("Enter Email and Password");
                return;
            }

            try (Connection con = getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE email=? AND password=?"
                );
                ps.setString(1, email);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    msg.setText("Login Successful");

                    // Optional: Remember Me feature
                    if(rememberMe.isSelected()) {
                        JOptionPane.showMessageDialog(this,
                            "You will be remembered next time!");
                    }

                } else {
                    msg.setText("Invalid Credentials");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                msg.setText("Database Error");
            }
        });
    }
}
