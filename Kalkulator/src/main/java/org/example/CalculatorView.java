package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CalculatorView extends JFrame {

    private JTextField display = new JTextField();

    private JButton[] numberButtons = new JButton[10];
    private JButton addBtn = new JButton("+");
    private JButton subBtn = new JButton("-");
    private JButton mulBtn = new JButton("*");
    private JButton divBtn = new JButton("/");
    private JButton eqBtn = new JButton("=");
    private JButton clearBtn = new JButton("C");
    private JButton backBtn = new JButton("⌫");

    public CalculatorView() {
        setTitle("MVC Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));

        for (int i = 0; i <= 9; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            panel.add(numberButtons[i]);
        }

        panel.add(addBtn);
        panel.add(subBtn);
        panel.add(mulBtn);
        panel.add(divBtn);
        panel.add(eqBtn);
        panel.add(clearBtn);
        panel.add(backBtn);

        add(panel, BorderLayout.CENTER);
    }

    public void setDisplay(String text) {
        display.setText(text);
    }

    public String getDisplay() {
        return display.getText();
    }

    public JButton[] getNumberButtons() {
        return numberButtons;
    }

    public JButton getAddBtn() { return addBtn; }
    public JButton getSubBtn() { return subBtn; }
    public JButton getMulBtn() { return mulBtn; }
    public JButton getDivBtn() { return divBtn; }
    public JButton getEqBtn() { return eqBtn; }
    public JButton getClearBtn() { return clearBtn; }
    public JButton getBackBtn() { return backBtn; }

    public void addListener(JButton button, ActionListener listener) {
        button.addActionListener(listener);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
