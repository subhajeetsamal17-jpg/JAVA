import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q7 extends JFrame implements ActionListener {
    JButton b1, b2, b3;
    JLabel l;

    Q7() {
        setTitle("My Buttons");
        setSize(350, 200);
        setLayout(new FlowLayout());
        b1 = new JButton("Red");
        b2 = new JButton("Blue");
        b3 = new JButton("Green");
        l = new JLabel("Welcome");
        l.setForeground(Color.BLACK);
        add(b1); add(b2); add(b3); add(l);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1)
            l.setForeground(Color.RED);
        else if (e.getSource() == b2)
            l.setForeground(Color.BLUE);
        else
            l.setForeground(Color.GREEN);
    }

    public static void main(String[] args) {
        new Q7();
    }
}
