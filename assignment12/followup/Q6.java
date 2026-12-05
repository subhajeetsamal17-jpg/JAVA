import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q6 extends JFrame implements ActionListener {
    JTextField t1, t2;
    JButton b;

    Q6() {
        setTitle("Reverse");
        setSize(300, 200);
        setLayout(new FlowLayout());
        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t2.setEditable(false);
        b = new JButton("Reverse");
        add(t1); add(t2); add(b);
        b.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = t1.getText();
        String r = "";
        for (int i = s.length() - 1; i >= 0; i--)
            r = r + s.charAt(i);
        t2.setText(r);
    }

    public static void main(String[] args) {
        new Q6();
    }
}
