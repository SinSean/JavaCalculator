import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUIVer3 extends JFrame implements ActionListener, KeyListener {
    private JTextField textField;
    private String operator = "";
    private double num1 = 0;
    private JLabel historyLabel;

    public CalculatorGUIVer3() {
        setTitle("Java GUI 計算器 Ver3");
        setSize(320, 450);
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
                if (text.equals("C")) button.setBackground(new Color(255, 182, 193));
                else if ("/*-+".contains(text)) button.setBackground(new Color(255, 200, 120));
                else button.setBackground(new Color(211, 211, 211));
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

        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    private void calculate(String cmd) {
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
            historyLabel.setText(num1 + " " + operator + " " + num2 + " = " + result);
            textField.setText(String.valueOf(result));
        } else if ("C".equals(cmd)) {
            textField.setText("");
            num1 = 0;
            operator = "";
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        calculate(e.getActionCommand());
    }

    // KeyListener methods
    @Override
    public void keyTyped(KeyEvent e) {
        char keyChar = e.getKeyChar();
        if ("0123456789+-*/.".indexOf(keyChar) != -1) {
            calculate(String.valueOf(keyChar));
        } else if (keyChar == '\n') { // Enter
            calculate("=");
        } else if (keyChar == '\b') { // Backspace
            String text = textField.getText();
            if (!text.isEmpty()) textField.setText(text.substring(0, text.length() - 1));
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorGUIVer3::new);
    }
}
