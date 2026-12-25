import java.awt.*;
import javax.swing.*;

public class PanelTest extends JFrame{
    //ADD BUTTONS
    private JButton b,b1,b2;
    //LABEL
    private JLabel l;
    public PanelTest(){
        //CREATE LABEL
        l= new JLabel("welcome to Java Swing");
        l.setFont(new Font("Arial",Font.BOLD,10));
        //CREATE BUTTONS
        b = new JButton("Submit");
        b1 = new JButton("Reset");
        b2 = new JButton("Exit ");

        b.setBackground(Color.GREEN);
        b1.setBackground(Color.YELLOW);        
        b2.setBackground(Color.PINK);

        b.setForeground(Color.BLACK);
        b1.setForeground(Color.BLACK);
        b2.setForeground(Color.BLACK);
    //CREATE PANEL
        JPanel p = new JPanel();
        p.add(b);
        p.add(b1);
        p.add(b2);
        p.add(l);

        //SET BACKGROUND COLOR
        p.setBackground(Color.LIGHT_GRAY);
        add(p);
        setTitle("PANEL EXAMPLE");
        setSize(300,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[]args){
        new PanelTest();


    }
} 