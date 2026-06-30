package Frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import Entities.*;
public class OrderConfirmationFrame extends JFrame implements ActionListener {
    private String username;
    private ArrayList<FoodItem> cart;
    private double total;
    private DecimalFormat df = new DecimalFormat("#.00");
    
    public OrderConfirmationFrame(String username, ArrayList<FoodItem> cart, double total) {
        super("FoodPanda - Order Confirmation");
        this.username = username;
        this.cart = cart;
        this.total = total;
        
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 102, 102));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JPanel centerPanel = new JPanel(new GridLayout(0, 1, 20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        JLabel thankYouLabel = new JLabel("Thank you for your order, " + username + "!");
        thankYouLabel.setFont(new Font("Cambria", Font.BOLD, 24));
        thankYouLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(thankYouLabel);
        
        JLabel itemsLabel = new JLabel("Your order:");
        itemsLabel.setFont(new Font("Cambria", Font.PLAIN, 18));
        centerPanel.add(itemsLabel);
        for (FoodItem item : cart) {
            JLabel itemLabel = new JLabel(item.getQuantity() + " x " + item.getName() + " - ৳" + df.format(item.getTotalPrice()));
            itemLabel.setFont(new Font("Cambria", Font.PLAIN, 16));
            centerPanel.add(itemLabel);
        }
        
        JLabel totalLabel = new JLabel("Total: ৳" + df.format(total));
        totalLabel.setFont(new Font("Cambria", Font.BOLD, 20));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        centerPanel.add(totalLabel);
        
        JLabel deliveryLabel = new JLabel("Your food will be delivered soon!");
        deliveryLabel.setFont(new Font("Cambria", Font.ITALIC, 18));
        deliveryLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(deliveryLabel);
        
        JButton exit = new JButton("EXIT");
        exit.setFont(new Font("Cambria", Font.BOLD, 18));
        exit.setBackground(new Color(255, 102, 102));
        exit.setForeground(Color.WHITE);
        exit.addActionListener(this);
        centerPanel.add(exit);
        
        panel.add(centerPanel, BorderLayout.CENTER);
        add(panel);
    }
    
    public void actionPerformed(ActionEvent ae) {
        this.setVisible(false);
        System.exit(0);
    }
}