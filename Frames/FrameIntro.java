package Frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entities.*;
public class FrameIntro extends JFrame implements MouseListener, ActionListener {
    JLabel namelbl, passlbl, titlelbl;
    JTextField namefld;
    JPasswordField passfld;
    JButton lgnbtn, rgstrbtn, guestBtn;
    Color mycolor, lblcolor;
    Font myfont, titleFont;
    
    JPanel panel;
    
    public FrameIntro() {
        super("Welcome to FoodPanda");
        this.setSize(850, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        mycolor = new Color(255, 102, 102); 
        lblcolor = new Color(255, 255, 255); 
        
        myfont = new Font("Cambria", Font.PLAIN, 28);
        titleFont = new Font("Cambria", Font.BOLD, 36);
        
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(mycolor);
        
        titlelbl = new JLabel("Welcome to FoodPanda");
        titlelbl.setBounds(250, 30, 400, 50);
        titlelbl.setForeground(Color.WHITE);
        titlelbl.setFont(titleFont);
        panel.add(titlelbl);
        
        namelbl = new JLabel("Username:");
        namelbl.setBounds(250, 100, 150, 50);
        namelbl.setForeground(Color.WHITE);
        namelbl.setFont(myfont);
        panel.add(namelbl);
        
        namefld = new JTextField();
        namefld.setBounds(400, 100, 200, 50);
        panel.add(namefld);
        
        passlbl = new JLabel("Password:");
        passlbl.setBounds(250, 170, 150, 50);
        passlbl.setForeground(Color.WHITE);
        passlbl.setFont(myfont);
        panel.add(passlbl);
        
        passfld = new JPasswordField();
        passfld.setBounds(400, 170, 200, 50);
        passfld.setEchoChar('*');
        panel.add(passfld);
        
        lgnbtn = new JButton("Sign In");
        lgnbtn.setBounds(250, 250, 150, 50);
        lgnbtn.setBackground(lblcolor);
        lgnbtn.setForeground(mycolor);
        lgnbtn.addMouseListener(this);
        lgnbtn.addActionListener(this);
        panel.add(lgnbtn);
        
        rgstrbtn = new JButton("Sign Up");
        rgstrbtn.setBounds(450, 250, 150, 50);
        rgstrbtn.setBackground(lblcolor);
        rgstrbtn.setForeground(mycolor);
        rgstrbtn.addMouseListener(this);
        rgstrbtn.addActionListener(this);
        panel.add(rgstrbtn);
        
        guestBtn = new JButton("Continue as Guest");
        guestBtn.setBounds(250, 320, 350, 50);
        guestBtn.setBackground(lblcolor);
        guestBtn.setForeground(mycolor);
        guestBtn.addMouseListener(this);
        guestBtn.addActionListener(this);
        panel.add(guestBtn);
        
        this.add(panel);
    }
    
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    
    public void mouseEntered(MouseEvent me) {
        if(me.getSource() == lgnbtn || me.getSource() == rgstrbtn || me.getSource() == guestBtn) {
            ((JButton)me.getSource()).setBackground(new Color(100, 100, 100));
        }
    }
    
    public void mouseExited(MouseEvent me) {
        if(me.getSource() == lgnbtn || me.getSource() == rgstrbtn || me.getSource() == guestBtn) {
            ((JButton)me.getSource()).setBackground(lblcolor);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        String username = namefld.getText();
        String password = new String(passfld.getPassword());
        
        if(ae.getSource() == rgstrbtn) {
            this.setVisible(false);
            new Register().setVisible(true);
        }
        else if(ae.getSource() == lgnbtn) {
            Account account = new Account();
            if(account.getAccount(username, password)) {
                this.setVisible(false);
                new FoodSelectionFrame(username).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password");
            }
        }
        else if(ae.getSource() == guestBtn) {
            this.setVisible(false);
            new FoodSelectionFrame("Guest").setVisible(true);
			
        }
    }
}