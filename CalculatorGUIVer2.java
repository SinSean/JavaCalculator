import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUIVer2 extends JFrame implements ActionListener {
    private JTextField textField;
    private String operator = "";
    private double num1 = 0;

    public CalculatorGUIVer2() {
        setTitle("Java GUI 計算器 Ver2");
        setSize(320, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 顯示欄
        textField = new JTextField();
        textField.setEditable(false);
        textField.setFont(new Font("Consolas", Font.BOLD, 28));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField, BorderLayout.NORTH);

        // 按鈕面板
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "C", "", "", "",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setOpaque(true);
            button.setBorderPainted(false);

            if (!text.equals("")) {
                button.addActionListener(this);
                if (text.equals("C")) button.setBackground(new Color(255, 182, 193)); // 粉紅
                else if ("/*-+".contains(text)) button.setBackground(new Color(255, 200, 120)); // 淺橘
                else button.setBackground(new Color(211, 211, 211)); // 淺灰
            } else {
                button.setEnabled(false); // 保留位置用
            }

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("0123456789.".contains(cmd)) {
            textField.setText(textField.getText() + cmd);
        } else if ("+-*/".contains(cmd)) {
            try {
                num1 = Double.parseDouble(textField.getText());
            } catch (NumberFormatException ex) {
                textField.setText("");
                return;
            }
            operator = cmd;
            textField.setText("");
        } else if ("=".equals(cmd)) {
            double num2;
            try {
                num2 = Double.parseDouble(textField.getText());
            } catch (NumberFormatException ex) {
                textField.setText("");
                return;
            }
            double result = 0;
            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/":
                    if (num2 != 0) result = num1 / num2;
                    else { textField.setText("錯誤：除以零"); return; }
                    break;
            }
            textField.setText(String.valueOf(result));
        } else if ("C".equals(cmd)) {
            textField.setText("");
            num1 = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorGUIVer2::new);
    }
}
