import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q4 extends JFrame implements ActionListener {
    JTextField t;
    JButton b1, b2;
    int n = 0;

    Q4() {
        setTitle("My Counter");
        setSize(350, 200);
        setLayout(new FlowLayout());
        add(new JLabel("Counter"));
        t = new JTextField("0", 10);
        t.setEditable(false);
        b1 = new JButton("Count");
        b2 = new JButton("Reset");
        add(t); add(b1); add(b2);
        b1.addActionListener(this);
        b2.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1)
            n++;
        else
            n = 0;
        t.setText(String.valueOf(n));
    }

    public static void main(String[] args) {
        new Q4();
    }
}
