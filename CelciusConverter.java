import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CelciusConverter extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CelciusConverter frame = new CelciusConverter();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CelciusConverter() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblCelsius = new JLabel("Enter Celsius:");
        lblCelsius.setBounds(61, 74, 90, 33);
        contentPane.add(lblCelsius);

        JLabel lblFahrenheit = new JLabel("Fahrenheit:");
        lblFahrenheit.setBounds(61, 117, 83, 38);
        contentPane.add(lblFahrenheit);

        textField = new JTextField();
        textField.setBounds(154, 71, 96, 36);
        contentPane.add(textField);

        JLabel lblResult = new JLabel("");
        lblResult.setBounds(154, 117, 100, 30);
        contentPane.add(lblResult);

        JButton btnConvert = new JButton("Convert");
        btnConvert.setBounds(97, 181, 100, 25);
        contentPane.add(btnConvert);

        // ---------- Convert Celsius → Fahrenheit ----------
        btnConvert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double c = Double.parseDouble(textField.getText());
                    double f = (c * 9 / 5) + 32;
                    lblResult.setText(String.format("%.2f °F", f));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        CelciusConverter.this,
                        "Enter a valid number"
                    );
                }
            }
        });
    }
}
