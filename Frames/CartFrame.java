package Frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import Entities.*;
public class CartFrame extends JFrame implements ActionListener {
    private String username;
    private ArrayList<FoodItem> cart;
    private FoodSelectionFrame foodSelectionFrame;
    
    private JPanel panel, cartPanel;
    private JLabel titlelbl, totalLbl;
    private JButton backBtn, checkoutBtn, clearBtn;
    private JScrollPane scrollPane;
    private DecimalFormat df = new DecimalFormat("#.00");
    
    public CartFrame(String username, ArrayList<FoodItem> cart, FoodSelectionFrame foodSelectionFrame) {
        super("FoodPanda - Your Cart");
        this.username = username;
        this.cart = cart;
        this.foodSelectionFrame = foodSelectionFrame;
        
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 102, 102));
        
        titlelbl = new JLabel(username + "'s Shopping Cart");
        titlelbl.setFont(new Font("Cambria", Font.BOLD, 24));
        titlelbl.setForeground(Color.WHITE);
        titlelbl.setHorizontalAlignment(SwingConstants.CENTER);
        titlelbl.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titlelbl, BorderLayout.NORTH);
      
        cartPanel = new JPanel();
        cartPanel.setLayout(new GridLayout(0, 1, 10, 10));
        cartPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        cartPanel.setBackground(Color.WHITE);
        
        if (cart.isEmpty()) {
            JLabel emptyLabel = new JLabel("Your cart is empty");
            emptyLabel.setFont(new Font("Cambria", Font.PLAIN, 20));
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
            cartPanel.add(emptyLabel);
        } else {
            for (FoodItem item : cart) {
                JPanel itemPanel = createCartItemPanel(item);
                cartPanel.add(itemPanel);
            }
        }
        
        scrollPane = new JScrollPane(cartPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(255, 102, 102));
        
     
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(Color.WHITE);
        totalPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        double total = calculateTotal();
        totalLbl = new JLabel("Total: ৳" + df.format(total));
        totalLbl.setFont(new Font("Cambria", Font.BOLD, 20));
        totalPanel.add(totalLbl);
        
        bottomPanel.add(totalPanel, BorderLayout.NORTH);
       
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setBackground(new Color(255, 102, 102));
        
        backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("Cambria", Font.BOLD, 18));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(255, 102, 102));
        backBtn.addActionListener(this);
        buttonPanel.add(backBtn);
        
        clearBtn = new JButton("Clear Cart");
        clearBtn.setFont(new Font("Cambria", Font.BOLD, 18));
        clearBtn.setBackground(Color.WHITE);
        clearBtn.setForeground(new Color(255, 102, 102));
        clearBtn.addActionListener(this);
        buttonPanel.add(clearBtn);
        
        checkoutBtn = new JButton("Checkout");
        checkoutBtn.setFont(new Font("Cambria", Font.BOLD, 18));
        checkoutBtn.setBackground(new Color(76, 175, 80));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.addActionListener(this);
        buttonPanel.add(checkoutBtn);
        
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(panel);
    }
    
    private JPanel createCartItemPanel(FoodItem item) {
        JPanel itemPanel = new JPanel(new BorderLayout());
        itemPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        itemPanel.setBackground(Color.WHITE);
        
        JLabel nameLabel = new JLabel(item.getName() + " x " + item.getQuantity());
        nameLabel.setFont(new Font("Cambria", Font.BOLD, 18));
        
        JLabel priceLabel = new JLabel("৳" + df.format(item.getTotalPrice()));
        priceLabel.setFont(new Font("Cambria", Font.BOLD, 18));
        priceLabel.setForeground(new Color(255, 102, 102));
        
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton minusBtn = new JButton("-");
        minusBtn.setBackground(Color.WHITE);
        minusBtn.setForeground(new Color(255, 102, 102));
        minusBtn.addActionListener(e -> {
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
                updateCartDisplay();
            } else {
                cart.remove(item);
                updateCartDisplay();
            }
        });
        
        JButton plusBtn = new JButton("+");
        plusBtn.setBackground(Color.WHITE);
        plusBtn.setForeground(new Color(255, 102, 102));
        plusBtn.addActionListener(e -> {
            item.setQuantity(item.getQuantity() + 1);
            updateCartDisplay();
        });
        
        JButton removeBtn = new JButton("Remove");
        removeBtn.setBackground(new Color(255, 102, 102));
        removeBtn.setForeground(Color.WHITE);
        removeBtn.addActionListener(e -> {
            cart.remove(item);
            updateCartDisplay();
        });
        
        buttonPanel.add(minusBtn);
        buttonPanel.add(plusBtn);
        buttonPanel.add(removeBtn);
        
        itemPanel.add(infoPanel, BorderLayout.CENTER);
        itemPanel.add(buttonPanel, BorderLayout.EAST);
        
        return itemPanel;
    }
    
    private double calculateTotal() {
        double total = 0;
        for (FoodItem item : cart) {
            total += item.getTotalPrice();
        }
        return total;
    }
    
    private void updateCartDisplay() {
        cartPanel.removeAll();
        
        if (cart.isEmpty()) {
            JLabel emptyLabel = new JLabel("Your cart is empty");
            emptyLabel.setFont(new Font("Cambria", Font.PLAIN, 20));
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
            cartPanel.add(emptyLabel);
        } else {
            for (FoodItem item : cart) {
                JPanel itemPanel = createCartItemPanel(item);
                cartPanel.add(itemPanel);
            }
        }
        
        double total = calculateTotal();
        totalLbl.setText("Total: ৳" + df.format(total));
        
        cartPanel.revalidate();
        cartPanel.repaint();
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backBtn) {
            foodSelectionFrame.updateCart(cart);
            this.setVisible(false);
            foodSelectionFrame.setVisible(true);
        }
        else if (ae.getSource() == clearBtn) {
            cart.clear();
            updateCartDisplay();
        }
        else if (ae.getSource() == checkoutBtn) {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty!");
            } else {
                double total = calculateTotal();
                this.setVisible(false);
                new OrderConfirmationFrame(username, cart, total).setVisible(true);
            }
        }
    }
}