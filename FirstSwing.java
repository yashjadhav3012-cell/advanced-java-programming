import javax.swing.*;

public class FirstSwing {
    public static void main(String[] args) {

        JFrame f = new JFrame("My First Window");

        JLabel l = new JLabel("Welcome to Advanced Java");
        l.setBounds(80, 80, 250, 30);

        f.add(l);

        f.setSize(400, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}