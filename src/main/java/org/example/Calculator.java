package org.example;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {
    TextField t1, t2;
    Label result;
    Button addBtn, subBtn, mulBtn, divBtn, modBtn;

    Calculator() {
        // Input fields
        t1 = new TextField(10);
        t2 = new TextField(10);

        // Result label
        result = new Label("Result: ");

        // Buttons
        addBtn = new Button("+");
        subBtn = new Button("-");
        mulBtn = new Button("*");
        divBtn = new Button("/");
        modBtn = new Button("%");

        // Add components
        add(new Label("Number 1:"));
        add(t1);
        add(new Label("Number 2:"));
        add(t2);
        add(addBtn);
        add(subBtn);
        add(mulBtn);
        add(divBtn);
        add(modBtn);
        add(result);

        // Set layout
        setLayout(new FlowLayout());

        // Button listeners
        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);
        modBtn.addActionListener(this);

        // Frame settings
        setSize(400, 200);
        setVisible(true);

        // Close window on click
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double res = 0;

            if (e.getSource() == addBtn) res = a + b;
            else if (e.getSource() == subBtn) res = a - b;
            else if (e.getSource() == mulBtn) res = a * b;
            else if (e.getSource() == divBtn) res = b != 0 ? a / b : 0;
            else if (e.getSource() == modBtn) res = a % b;

            result.setText("Result: " + res);
        } catch (Exception ex) {
            result.setText("Invalid Input!");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
