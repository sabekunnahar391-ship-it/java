package Frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entities.*;

public class Register extends JFrame implements ActionListener {
    JLabel namelbl, passlbl, titlelbl;
    JTextField namefld;
    JPasswordField passfld;
    JButton signbtn, backbtn;
    JPanel panel;
    Font titleFont, myfont;
    Color mycolor;
    
    public Register() {
        super("FoodPanda Registration");
        this.setSize(850, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        mycolor = new Color(255, 102, 102); 
        myfont = new Font("Cambria", Font.PLAIN, 28);
        titleFont = new Font("Cambria", Font.BOLD, 36);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(mycolor);
        
        titlelbl = new JLabel("Create Account");
        titlelbl.setBounds(300, 30, 300, 50);
        titlelbl.setForeground(Color.WHITE);
        titlelbl.setFont(titleFont);
        panel.add(titlelbl);
        
        namelbl = new JLabel("Username:");
        namelbl.setBounds(250, 120, 150, 50);
        namelbl.setForeground(Color.WHITE);
        namelbl.setFont(myfont);
        panel.add(namelbl);
        
        namefld = new JTextField();
        namefld.setBounds(400, 120, 200, 50);
        panel.add(namefld);
        
        passlbl = new JLabel("Password:");
        passlbl.setBounds(250, 190, 150, 50);
        passlbl.setForeground(Color.WHITE);
        passlbl.setFont(myfont);
        panel.add(passlbl);
        
        passfld = new JPasswordField();
        passfld.setBounds(400, 190, 200, 50);
        panel.add(passfld);
        
        signbtn = new JButton("Sign Up");
        signbtn.setBounds(250, 280, 150, 50);
        signbtn.setBackground(Color.WHITE);
        signbtn.setForeground(mycolor);
        signbtn.addActionListener(this);
        panel.add(signbtn);
        
        backbtn = new JButton("Back");
        backbtn.setBounds(450, 280, 150, 50);
        backbtn.setBackground(Color.WHITE);
        backbtn.setForeground(mycolor);
        backbtn.addActionListener(this);
        panel.add(backbtn);
        
        this.add(panel);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String username = namefld.getText();
        String password = new String(passfld.getPassword());
        
        if(ae.getSource() == signbtn) {
            if(username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
            } else {
                Account account = new Account(username, password);
                account.addAccount();
                JOptionPane.showMessageDialog(null, "Registration successful!");
                this.setVisible(false);
                new FrameIntro().setVisible(true);
            }
        }
        else if(ae.getSource() == backbtn) {
            this.setVisible(false);
            new FrameIntro().setVisible(true);
        }
    }
}