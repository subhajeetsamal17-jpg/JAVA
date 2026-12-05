import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q8 extends JFrame implements ActionListener {
    JTextField t1, t2;
    JButton b;

    Q8() {
        setTitle("Count Digits");
        setSize(350, 200);
        setLayout(new FlowLayout());
        add(new JLabel("Input number"));
        t1 = new JTextField(10);
        add(t1);
        add(new JLabel("Number of digits:"));
        t2 = new JTextField(10);
        t2.setEditable(false);
        add(t2);
        b = new JButton("Count");
        add(b);
        b.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = t1.getText();
        int n = s.length();
        if (s.startsWith("-"))
            n--;
        t2.setText(String.valueOf(n));
    }

    public static void main(String[] args) {
        new Q8();
    }
}
