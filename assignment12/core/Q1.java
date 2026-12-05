import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Q1 extends JFrame implements ActionListener {
    JButton b1, b2, b3;

    Q1() {
        setTitle("Background Color Change");
        setSize(400, 300);
        setLayout(new FlowLayout());
        b1 = new JButton("Red");
        b2 = new JButton("Green");
        b3 = new JButton("Blue");
        add(b1); add(b2); add(b3);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1)
            getContentPane().setBackground(Color.RED);
        else if (e.getSource() == b2)
            getContentPane().setBackground(Color.GREEN);
        else
            getContentPane().setBackground(Color.BLUE);
    }

    public static void main(String[] args) {
        new Q1();
    }
}
