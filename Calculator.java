import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

public class Calculator extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textFieldNum1;
    private JTextField textFieldNum2;
    private JTextField textFieldResult;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Calculator frame = new Calculator();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Calculator() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNum1 = new JLabel("Enter Number:");
        lblNum1.setBounds(71, 64, 96, 26);
        contentPane.add(lblNum1);

        JLabel lblNum2 = new JLabel("Another Number:");
        lblNum2.setBounds(71, 113, 120, 26);
        contentPane.add(lblNum2);

        textFieldNum1 = new JTextField();
        textFieldNum1.setBounds(200, 64, 96, 26);
        contentPane.add(textFieldNum1);

        textFieldNum2 = new JTextField();
        textFieldNum2.setBounds(200, 111, 96, 28);
        contentPane.add(textFieldNum2);

        JLabel lblResults = new JLabel("Result:");
        lblResults.setBounds(71, 149, 96, 28);
        contentPane.add(lblResults);

        textFieldResult = new JTextField();
        textFieldResult.setBounds(200, 149, 96, 28);
        textFieldResult.setEditable(false);
        contentPane.add(textFieldResult);

        JButton btnAdd = new JButton("Addition");
        btnAdd.setBounds(40, 196, 95, 21);
        contentPane.add(btnAdd);

        JButton btnSub = new JButton("Subtraction");
        btnSub.setBounds(145, 196, 110, 21);
        contentPane.add(btnSub);

        JButton btnDiv = new JButton("Division");
        btnDiv.setBounds(270, 196, 95, 21);
        contentPane.add(btnDiv);

        JButton btnMul = new JButton("Multiply");
        btnMul.setBounds(163, 227, 110, 26);
        contentPane.add(btnMul);

        // -------- Helper: Convert input safely --------
        ActionListener calculate = evt -> {
            try {
                double n1 = Double.parseDouble(textFieldNum1.getText());
                double n2 = Double.parseDouble(textFieldNum2.getText());
                JButton src = (JButton) evt.getSource();

                double result = 0;

                switch (src.getText()) {
                    case "Addition":     result = n1 + n2; break;
                    case "Subtraction":  result = n1 - n2; break;
                    case "Multiply":     result = n1 * n2; break;
                    case "Division":
                        if (n2 == 0) {
                            JOptionPane.showMessageDialog(this, "Cannot divide by zero");
                            return;
                        }
                        result = n1 / n2;
                        break;
                }

                textFieldResult.setText(String.valueOf(result));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers");
            }
        };

        // Attach same handler to all buttons
        btnAdd.addActionListener(calculate);
        btnSub.addActionListener(calculate);
        btnMul.addActionListener(calculate);
        btnDiv.addActionListener(calculate);
    }
}
