import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Customer {
    private String username;
    private String password;

    public Customer(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
}

class LoginSystem {
    private Customer[] customers;
    private int customerCount;

    public LoginSystem(int capacity) {
        customers = new Customer[capacity];
        customerCount = 0;
    }

    public void addCustomer(Customer customer) {
        if (customerCount < customers.length) {
            customers[customerCount] = customer;
            customerCount++;
        }
    }

    public boolean authenticate(String username, String password) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getUsername().equals(username)) {
                if (customers[i].verifyPassword(password)) {
                    return true;
                } else {
                    return false; // Found user but wrong password
                }
            }
        }
        return false; // User not found
    }
}

public class Main {
    public static void main(String[] args) {
        LoginSystem system = new LoginSystem(5);
        
        // Hardcoded users for demonstration
        system.addCustomer(new Customer("admin", "admin123"));
        system.addCustomer(new Customer("user", "password"));
        system.addCustomer(new Customer("alice", "wonderland"));

        // Run GUI construction in the Event-Dispatching thread for thread safety
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI(system);
        });
    }

    private static void createAndShowGUI(LoginSystem system) {
        JFrame frame = new JFrame("Customer Login System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLocationRelativeTo(null); // Center the window on screen

        // Main panel with a grid layout for input fields
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        // Message label at the bottom
        JLabel messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);
        panel.add(new JLabel("")); // Empty cell for alignment
        panel.add(loginButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.add(messageLabel, BorderLayout.SOUTH);

        // Action listener for the login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                if (system.authenticate(username, password)) {
                    messageLabel.setForeground(new Color(0, 153, 0)); // Success green color
                    messageLabel.setText("Login successful! Welcome, " + username + ".");
                } else {
                    messageLabel.setForeground(Color.RED); // Error red color
                    messageLabel.setText("Login failed! Invalid credentials.");
                }
            }
        });

        // Optional: Trigger login when Enter is pressed in the password field
        passText.addActionListener(e -> loginButton.doClick());

        frame.setVisible(true);
    }
}
