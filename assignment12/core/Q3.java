import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q3 extends JFrame implements ActionListener {
    JTextField t1, t2;
    JButton b;

    Q3() {
        setTitle("Factorial");
        setSize(300, 200);
        setLayout(new FlowLayout());
        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t2.setEditable(false);
        b = new JButton("Factorial");
        add(t1); add(t2); add(b);
        b.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int n = Integer.parseInt(t1.getText());
        long f = 1;
        for (int i = 1; i <= n; i++)
            f = f * i;
        t2.setText(String.valueOf(f));
    }

    public static void main(String[] args) {
        new Q3();
    }
}
