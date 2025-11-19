import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUIVer4 extends JFrame implements ActionListener, KeyListener {
    private JTextField textField;
    private String operator = "";
    private double num1 = 0;
    private JLabel historyLabel;

    public CalculatorGUIVer4() {
        setTitle("Java GUI 計算器 Ver4");
        setSize(330, 470);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 歷史顯示
        historyLabel = new JLabel(" ");
        historyLabel.setFont(new Font("Consolas", Font.PLAIN, 16));
        historyLabel.setHorizontalAlignment(JLabel.RIGHT);
        add(historyLabel, BorderLayout.NORTH);

        // 顯示欄
        textField = new JTextField();
        textField.setEditable(false);
        textField.setFont(new Font("Consolas", Font.BOLD, 28));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField, BorderLayout.CENTER);

        // 按鈕面板
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 5, 5));

        String[] buttons = {
                "C", "±", "", "",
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

                // 顏色微調
                if (text.equals("C"))
                    button.setBackground(new Color(255, 140, 140));
                else if (text.equals("±"))
                    button.setBackground(new Color(230, 200, 255));
                else if ("/*-+".contains(text))
                    button.setBackground(new Color(255, 200, 120));
                else if (text.equals("="))
                    button.setBackground(new Color(255, 220, 160));
                else
                    button.setBackground(new Color(220, 220, 220));
            } else {
                button.setEnabled(false);
            }

            panel.add(button);
        }

        add(panel, BorderLayout.SOUTH);

        // 鍵盤事件
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        setVisible(true);
    }

    private void calculate(String cmd) {

        // 數字或小數點
        if ("0123456789.".contains(cmd)) {

            // 小數點保護
            if (cmd.equals(".") && textField.getText().contains(".")) return;

            textField.setText(textField.getText() + cmd);
        }

        // 運算符
        else if ("+-*/".contains(cmd)) {
            try {
                num1 = Double.parseDouble(textField.getText());
            } catch (NumberFormatException ex) {
                textField.setText("");
                return;
            }
            operator = cmd;
            textField.setText("");
        }

        // = 計算
        else if ("=".equals(cmd)) {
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
                    else {
                        textField.setText("錯誤：除以零");
                        return;
                    }
                    break;
            }

            historyLabel.setText(num1 + " " + operator + " " + num2 + " = " + result);
            textField.setText(String.valueOf(result));
        }

        // C 清除
        else if ("C".equals(cmd)) {
            textField.setText("");
            num1 = 0;
            operator = "";
            historyLabel.setText(" ");
        }

        // ± 正負號切換
        else if ("±".equals(cmd)) {
            String text = textField.getText();

            if (text.isEmpty()) return;

            if (text.startsWith("-"))
                textField.setText(text.substring(1));
            else
                textField.setText("-" + text);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        calculate(e.getActionCommand());
    }

    // KeyListener
    @Override
    public void keyTyped(KeyEvent e) {
        char keyChar = e.getKeyChar();

        if ("0123456789+-*/.".indexOf(keyChar) != -1) {
            calculate(String.valueOf(keyChar));
        } else if (keyChar == '\n') {
            calculate("=");
        } else if (keyChar == '\b') {
            // Backspace
            String text = textField.getText();
            if (!text.isEmpty()) textField.setText(text.substring(0, text.length() - 1));
        }
    }

    @Override public void keyPressed(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorGUIVer4::new);
    }
}
