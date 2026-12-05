Program:
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q2 extends JFrame implements ActionListener {
    JTextField t1, t2, t3;
    JButton b;

    Q2() {
        setTitle("Subtract");
        setSize(300, 250);
        setLayout(new FlowLayout());
        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t3 = new JTextField(10);
        b = new JButton("Subtract");
        add(t1); add(t2); add(t3); add(b);
        b.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        t3.setText(String.valueOf(a - b));
    }

    public static void main(String[] args) {
        new Q2();
    }
}
