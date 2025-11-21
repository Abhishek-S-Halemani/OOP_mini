import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.ArrayList;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName != null && !accountHolderName.trim().isEmpty()) {
            this.accountHolderName = accountHolderName;
        }
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class Bank {
    private ArrayList<BankAccount> accounts;
    
    public Bank() {
        accounts = new ArrayList<>();
    }
    
    public boolean addAccount(BankAccount account) {
        accounts.add(account);
        return true;
    }
    
    public BankAccount findAccount(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    public ArrayList<BankAccount> getAllAccounts() {
        return accounts;
    }
    
    public double getTotalBankBalance() {
        double total = 0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
    
    public int getAccountCount() {
        return accounts.size();
    }
    
    public boolean transferMoney(String fromAccount, String toAccount, double amount) {
        BankAccount sender = findAccount(fromAccount);
        BankAccount receiver = findAccount(toAccount);
        
        if (sender == null || receiver == null) {
            return false;
        }
        
        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }
}

public class BankManagementSystemGUI extends JFrame {
    // Pastel color palette
    private static final Color PASTEL_PINK = new Color(255, 209, 220);
    private static final Color PASTEL_BLUE = new Color(189, 224, 254);
    private static final Color PASTEL_LAVENDER = new Color(221, 212, 232);
    private static final Color PASTEL_MINT = new Color(197, 239, 220);
    private static final Color PASTEL_PEACH = new Color(255, 218, 193);
    private static final Color PASTEL_YELLOW = new Color(253, 253, 207);
    private static final Color TEXT_DARK = new Color(80, 80, 80);
    private static final Color BACKGROUND = new Color(250, 248, 245);
    
    private Bank bank;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    public BankManagementSystemGUI() {
        bank = new Bank();
        setupFrame();
        createMainMenu();
    }
    
    private void setupFrame() {
        setTitle("Bank Management System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(BACKGROUND);
        add(mainPanel);
    }
    
    private JPanel createStyledPanel(Color bgColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setBackground(bgColor);
        button.setForeground(TEXT_DARK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 1),
            BorderFactory.createEmptyBorder(12, 25, 12, 25)
        ));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PASTEL_LAVENDER, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(TEXT_DARK);
        return label;
    }
    
    private JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(TEXT_DARK);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }
    
    private void drawBankLogo(Graphics g, int width, int height) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Center the logo
        int logoSize = Math.min(width, height) - 20;
        int startX = (width - logoSize) / 2;
        int startY = (height - logoSize) / 2;
        
        // Draw outer oval border (red)
        g2d.setColor(new Color(192, 0, 0)); // Dark red
        g2d.setStroke(new BasicStroke(3));
        g2d.drawOval(startX, startY, logoSize, logoSize / 2);
        
        // Draw wings (lines representing wings)
        int centerX = startX + logoSize / 2;
        int centerY = startY + logoSize / 4;
        
        // Left wing lines
        for (int i = 0; i < 5; i++) {
            int offset = i * 3;
            g2d.drawLine(centerX - 10 - offset, centerY - 5 - i, centerX - 50 - offset, centerY - 8 - i);
        }
        
        // Right wing lines
        for (int i = 0; i < 5; i++) {
            int offset = i * 3;
            g2d.drawLine(centerX + 10 + offset, centerY - 5 - i, centerX + 50 + offset, centerY - 8 - i);
        }
        
        // Draw center circle
        int circleSize = logoSize / 12;
        g2d.fillOval(centerX - circleSize / 2, centerY + logoSize / 8, circleSize, circleSize);
        g2d.drawOval(centerX - circleSize / 2, centerY + logoSize / 8, circleSize, circleSize);
        
        // Draw "JAVA BANK" text
        Font logoFont = new Font("Segoe UI", Font.BOLD, 16);
        g2d.setFont(logoFont);
        g2d.setColor(new Color(192, 0, 0));
        String bankText = "JAVA BANK";
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(bankText);
        g2d.drawString(bankText, centerX - textWidth / 2, centerY - 10);
    }
    
    private void createMainMenu() {
        JPanel menuPanel = createStyledPanel(BACKGROUND);
        
        // Logo panel at the top
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBankLogo(g, getWidth(), getHeight());
            }
        };
        logoPanel.setBackground(BACKGROUND);
        logoPanel.setPreferredSize(new Dimension(900, 120));
        logoPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Title
        JLabel title = createTitleLabel("Bank Management System");
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BACKGROUND);
        titlePanel.add(title, BorderLayout.CENTER);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // North panel with logo and title
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(BACKGROUND);
        northPanel.add(logoPanel, BorderLayout.NORTH);
        northPanel.add(titlePanel, BorderLayout.CENTER);
        
        menuPanel.add(northPanel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 20, 20));
        buttonPanel.setBackground(BACKGROUND);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        
        JButton createAccBtn = createStyledButton("Create Account", PASTEL_PINK);
        JButton depositBtn = createStyledButton("Deposit Money", PASTEL_BLUE);
        JButton withdrawBtn = createStyledButton("Withdraw Money", PASTEL_LAVENDER);
        JButton balanceBtn = createStyledButton("Check Balance", PASTEL_MINT);
        JButton transferBtn = createStyledButton("Transfer Money", PASTEL_PEACH);
        JButton allAccountsBtn = createStyledButton("All Accounts", PASTEL_YELLOW);
        JButton statsBtn = createStyledButton("Statistics", PASTEL_PINK);
        JButton exitBtn = createStyledButton("Exit", PASTEL_BLUE);
        
        createAccBtn.addActionListener(e -> showCreateAccountPanel());
        depositBtn.addActionListener(e -> showDepositPanel());
        withdrawBtn.addActionListener(e -> showWithdrawPanel());
        balanceBtn.addActionListener(e -> showBalancePanel());
        transferBtn.addActionListener(e -> showTransferPanel());
        allAccountsBtn.addActionListener(e -> showAllAccountsPanel());
        statsBtn.addActionListener(e -> showStatisticsPanel());
        exitBtn.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(createAccBtn);
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(balanceBtn);
        buttonPanel.add(transferBtn);
        buttonPanel.add(allAccountsBtn);
        buttonPanel.add(statsBtn);
        buttonPanel.add(exitBtn);
        
        menuPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(menuPanel, "MENU");
    }
    
    private void showCreateAccountPanel() {
        JPanel panel = createStyledPanel(PASTEL_PINK);
        
        JLabel title = createTitleLabel("Create New Account");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PASTEL_PINK);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField accNumberField = createStyledTextField();
        JTextField nameField = createStyledTextField();
        JTextField balanceField = createStyledTextField();
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Savings", "Current"});
        typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(accNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(createStyledLabel("Account Holder Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(createStyledLabel("Initial Deposit:"), gbc);
        gbc.gridx = 1;
        formPanel.add(balanceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(createStyledLabel("Account Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(typeCombo, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PASTEL_PINK);
        
        JButton createBtn = createStyledButton("Create", PASTEL_MINT);
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        
        createBtn.addActionListener(e -> {
            try {
                String accNum = accNumberField.getText();
                String name = nameField.getText();
                double balance = Double.parseDouble(balanceField.getText());
                String type = (String) typeCombo.getSelectedItem();
                
                if (bank.findAccount(accNum) != null) {
                    JOptionPane.showMessageDialog(this, "Account already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                BankAccount newAccount = new BankAccount(accNum, name, balance, type);
                bank.addAccount(newAccount);
                JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, "MENU");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid balance amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(createBtn);
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "CREATE");
        cardLayout.show(mainPanel, "CREATE");
    }
    
    private void showDepositPanel() {
        JPanel panel = createStyledPanel(PASTEL_BLUE);
        
        JLabel title = createTitleLabel("Deposit Money");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PASTEL_BLUE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField accNumberField = createStyledTextField();
        JTextField amountField = createStyledTextField();
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(accNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(createStyledLabel("Amount:"), gbc);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PASTEL_BLUE);
        
        JButton depositBtn = createStyledButton("Deposit", PASTEL_MINT);
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        
        depositBtn.addActionListener(e -> {
            try {
                String accNum = accNumberField.getText();
                double amount = Double.parseDouble(amountField.getText());
                
                BankAccount account = bank.findAccount(accNum);
                if (account == null) {
                    JOptionPane.showMessageDialog(this, "Account not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                account.deposit(amount);
                JOptionPane.showMessageDialog(this, "Deposited: $" + amount + "\nNew Balance: $" + account.getBalance(), "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, "MENU");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(depositBtn);
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "DEPOSIT");
        cardLayout.show(mainPanel, "DEPOSIT");
    }
    
    private void showWithdrawPanel() {
        JPanel panel = createStyledPanel(PASTEL_LAVENDER);
        
        JLabel title = createTitleLabel("Withdraw Money");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PASTEL_LAVENDER);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField accNumberField = createStyledTextField();
        JTextField amountField = createStyledTextField();
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(accNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(createStyledLabel("Amount:"), gbc);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PASTEL_LAVENDER);
        
        JButton withdrawBtn = createStyledButton("Withdraw", PASTEL_MINT);
        JButton backBtn = createStyledButton("Back", PASTEL_PINK);
        
        withdrawBtn.addActionListener(e -> {
            try {
                String accNum = accNumberField.getText();
                double amount = Double.parseDouble(amountField.getText());
                
                BankAccount account = bank.findAccount(accNum);
                if (account == null) {
                    JOptionPane.showMessageDialog(this, "Account not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (account.withdraw(amount)) {
                    JOptionPane.showMessageDialog(this, "Withdrawn: $" + amount + "\nNew Balance: $" + account.getBalance(), "Success", JOptionPane.INFORMATION_MESSAGE);
                    cardLayout.show(mainPanel, "MENU");
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance or invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "WITHDRAW");
        cardLayout.show(mainPanel, "WITHDRAW");
    }
    
    private void showBalancePanel() {
        JPanel panel = createStyledPanel(PASTEL_MINT);
        
        JLabel title = createTitleLabel("Check Balance");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PASTEL_MINT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField accNumberField = createStyledTextField();
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        formPanel.add(accNumberField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PASTEL_MINT);
        
        JButton checkBtn = createStyledButton("Check", PASTEL_BLUE);
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        
        checkBtn.addActionListener(e -> {
            String accNum = accNumberField.getText();
            BankAccount account = bank.findAccount(accNum);
            
            if (account == null) {
                JOptionPane.showMessageDialog(this, "Account not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String message = "Account Details:\n\n" +
                           "Account Number: " + account.getAccountNumber() + "\n" +
                           "Account Holder: " + account.getAccountHolderName() + "\n" +
                           "Account Type: " + account.getAccountType() + "\n" +
                           "Balance: $" + String.format("%.2f", account.getBalance());
            
            JOptionPane.showMessageDialog(this, message, "Account Details", JOptionPane.INFORMATION_MESSAGE);
        });
        
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(checkBtn);
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "BALANCE");
        cardLayout.show(mainPanel, "BALANCE");
    }
    
    private void showTransferPanel() {
        JPanel panel = createStyledPanel(PASTEL_PEACH);
        
        JLabel title = createTitleLabel("Transfer Money");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PASTEL_PEACH);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField fromField = createStyledTextField();
        JTextField toField = createStyledTextField();
        JTextField amountField = createStyledTextField();
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createStyledLabel("From Account:"), gbc);
        gbc.gridx = 1;
        formPanel.add(fromField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(createStyledLabel("To Account:"), gbc);
        gbc.gridx = 1;
        formPanel.add(toField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(createStyledLabel("Amount:"), gbc);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PASTEL_PEACH);
        
        JButton transferBtn = createStyledButton("Transfer", PASTEL_MINT);
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        
        transferBtn.addActionListener(e -> {
            try {
                String fromAcc = fromField.getText();
                String toAcc = toField.getText();
                double amount = Double.parseDouble(amountField.getText());
                
                if (bank.transferMoney(fromAcc, toAcc, amount)) {
                    JOptionPane.showMessageDialog(this, "Transfer successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    cardLayout.show(mainPanel, "MENU");
                } else {
                    JOptionPane.showMessageDialog(this, "Transfer failed! Check account numbers and balance.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(transferBtn);
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "TRANSFER");
        cardLayout.show(mainPanel, "TRANSFER");
    }
    
    private void showAllAccountsPanel() {
        JPanel panel = createStyledPanel(PASTEL_YELLOW);
        
        JLabel title = createTitleLabel("All Accounts");
        panel.add(title, BorderLayout.NORTH);
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textArea.setBackground(Color.WHITE);
        textArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        StringBuilder sb = new StringBuilder();
        ArrayList<BankAccount> accounts = bank.getAllAccounts();
        
        if (accounts.isEmpty()) {
            sb.append("No accounts found!");
        } else {
            for (BankAccount account : accounts) {
                sb.append("Account Number: ").append(account.getAccountNumber()).append("\n");
                sb.append("Account Holder: ").append(account.getAccountHolderName()).append("\n");
                sb.append("Account Type: ").append(account.getAccountType()).append("\n");
                sb.append("Balance: $").append(String.format("%.2f", account.getBalance())).append("\n");
                sb.append("-----------------------------------\n");
            }
        }
        
        textArea.setText(sb.toString());
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(PASTEL_LAVENDER, 2));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(PASTEL_YELLOW);
        
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "ACCOUNTS");
        cardLayout.show(mainPanel, "ACCOUNTS");
    }
    
    private void showStatisticsPanel() {
        JPanel panel = createStyledPanel(PASTEL_PINK);
        
        JLabel title = createTitleLabel("Bank Statistics");
        panel.add(title, BorderLayout.NORTH);
        
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBackground(PASTEL_PINK);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.CENTER;
        
        JLabel countLabel = new JLabel("Total Accounts: " + bank.getAccountCount());
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        countLabel.setForeground(TEXT_DARK);
        
        JLabel balanceLabel = new JLabel("Total Bank Balance: $" + String.format("%.2f", bank.getTotalBankBalance()));
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        balanceLabel.setForeground(TEXT_DARK);
        
        gbc.gridx = 0; gbc.gridy = 0;
        statsPanel.add(countLabel, gbc);
        
        gbc.gridy = 1;
        statsPanel.add(balanceLabel, gbc);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(PASTEL_PINK);
        
        JButton backBtn = createStyledButton("Back", PASTEL_LAVENDER);
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        
        buttonPanel.add(backBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "STATS");
        cardLayout.show(mainPanel, "STATS");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankManagementSystemGUI gui = new BankManagementSystemGUI();
            gui.setVisible(true);
        });
    }
}
