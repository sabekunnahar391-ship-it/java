package Frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import Entities.*;
public class FoodSelectionFrame extends JFrame implements ActionListener {
    private String username;
    private ArrayList<FoodItem> foodItems;
    private ArrayList<FoodItem> cart;
    
    private JPanel panel, foodPanel;
    private JLabel titlelbl;
    private JButton viewCartBtn, logoutBtn;
    private JScrollPane scrollPane;
    
    public FoodSelectionFrame(String username) {
        super("FoodPanda - Select Food");
        this.username = username;
        this.cart = new ArrayList<>();
        initializeFoodItems();
        
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 102, 102));
        
        titlelbl = new JLabel("Welcome, " + username + "! Select your food");
        titlelbl.setFont(new Font("Cambria", Font.BOLD, 24));
        titlelbl.setForeground(Color.WHITE);
        titlelbl.setHorizontalAlignment(SwingConstants.CENTER);
        titlelbl.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titlelbl, BorderLayout.NORTH);
       
        foodPanel = new JPanel();
        foodPanel.setLayout(new GridLayout(0, 1, 10, 10));
        foodPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        foodPanel.setBackground(Color.WHITE);
        
        for (FoodItem item : foodItems) {
            JPanel itemPanel = createFoodItemPanel(item);
            foodPanel.add(itemPanel);
        }
        
        scrollPane = new JScrollPane(foodPanel);
        panel.add(scrollPane, BorderLayout.CENTER);
        

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        bottomPanel.setBackground(new Color(255, 102, 102));
        
        viewCartBtn = new JButton("View Cart (" + cart.size() + ")");
        viewCartBtn.setFont(new Font("Cambria", Font.BOLD, 18));
        viewCartBtn.setBackground(Color.WHITE);
        viewCartBtn.setForeground(new Color(255, 102, 102));
        viewCartBtn.addActionListener(this);
        bottomPanel.add(viewCartBtn);
        
        logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Cambria", Font.BOLD, 18));
        logoutBtn.setBackground(Color.WHITE);
        logoutBtn.setForeground(new Color(255, 102, 102));
        logoutBtn.addActionListener(this);
        bottomPanel.add(logoutBtn);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(panel);
		
    }
    
    private void initializeFoodItems() {
        foodItems = new ArrayList<>();
        foodItems.add(new FoodItem("Burger", 200));
        foodItems.add(new FoodItem("Pizza", 300));
        foodItems.add(new FoodItem("Chicken Fry", 120));
        foodItems.add(new FoodItem("French Fries", 80));
        foodItems.add(new FoodItem("Pasta", 180));
        foodItems.add(new FoodItem("Sandwich", 150));
    }
    
    private JPanel createFoodItemPanel(FoodItem item) {
        JPanel itemPanel = new JPanel(new BorderLayout());
        itemPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        itemPanel.setBackground(Color.WHITE);
        
        JLabel nameLabel = new JLabel(item.getName());
        nameLabel.setFont(new Font("Cambria", Font.BOLD, 20));
        nameLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel priceLabel = new JLabel("৳" + item.getPrice());
        priceLabel.setFont(new Font("Cambria", Font.BOLD, 18));
        priceLabel.setForeground(new Color(255, 102, 102));
        
        JButton addButton = new JButton("Add to Cart");
        addButton.setBackground(new Color(255, 102, 102));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> {
            addToCart(item);
            viewCartBtn.setText("View Cart (" + cart.size() + ")");
            JOptionPane.showMessageDialog(this, item.getName() + " added to cart!");
        });
        
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        
        itemPanel.add(infoPanel, BorderLayout.CENTER);
        itemPanel.add(addButton, BorderLayout.EAST);
        
        return itemPanel;
    }
    
    private void addToCart(FoodItem item) {
        for (FoodItem cartItem : cart) {
            if (cartItem.getName().equals(item.getName())) {
                cartItem.setQuantity(cartItem.getQuantity() + 1);
                return;
            }
        }
   
        FoodItem newItem = new FoodItem(item.getName(), item.getPrice());
        cart.add(newItem);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == viewCartBtn) {
            this.setVisible(false);
            new CartFrame(username, cart, this).setVisible(true);
        }
        else if (ae.getSource() == logoutBtn) {
            this.setVisible(false);
            System.exit(0);
        }
    }
    
    public void updateCart(ArrayList<FoodItem> updatedCart) {
        this.cart = updatedCart;
        viewCartBtn.setText("View Cart (" + cart.size() + ")");
    }
}