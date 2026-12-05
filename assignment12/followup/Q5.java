import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q5 extends JFrame implements ActionListener {
    JTextField t1, t2, t3;
    JButton b1, b2;

    Q5() {
        setTitle("Calculator");
        setSize(350, 250);
        setLayout(new FlowLayout());
        add(new JLabel("Enter 1st No.:"));
        t1 = new JTextField(10);
        add(t1);
        add(new JLabel("Enter 2nd No.:"));
        t2 = new JTextField(10);
        add(t2);
        add(new JLabel("Result:"));
        t3 = new JTextField(10);
        t3.setEditable(false);
        add(t3);
        b1 = new JButton("+");
        b2 = new JButton("-");
        add(b1); add(b2);
        b1.addActionListener(this);
        b2.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        if (e.getSource() == b1)
            t3.setText(String.valueOf(a + b));
        else
            t3.setText(String.valueOf(a - b));
    }

    public static void main(String[] args) {
        new Q5();
    }
}
