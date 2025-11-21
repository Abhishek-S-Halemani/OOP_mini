// API Configuration for Java Bank Management System GUI
// This file contains the API endpoints configuration

public class APIConfig {
    // Development environment
    public static final String DEV_API_BASE = "http://localhost:5000/api";
    
    // Production environment (Netlify)
    public static final String PROD_API_BASE = "https://your-site.netlify.app/.netlify/functions/api";
    
    // Current environment (change as needed)
    public static final String API_BASE = DEV_API_BASE;
    
    // API Endpoints
    public static final String GET_ALL_ACCOUNTS = API_BASE + "/accounts";
    public static final String CREATE_ACCOUNT = API_BASE + "/accounts";
    public static final String GET_ACCOUNT = API_BASE + "/accounts/{accountNumber}";
    public static final String DELETE_ACCOUNT = API_BASE + "/accounts/{accountNumber}";
    public static final String DEPOSIT_MONEY = API_BASE + "/accounts/{accountNumber}/deposit";
    public static final String WITHDRAW_MONEY = API_BASE + "/accounts/{accountNumber}/withdraw";
    public static final String TRANSFER_MONEY = API_BASE + "/transfer";
    public static final String GET_TRANSACTIONS = API_BASE + "/accounts/{accountNumber}/transactions";
    public static final String GET_STATISTICS = API_BASE + "/statistics";
    public static final String HEALTH_CHECK = API_BASE + "/health";
    
    // Timeout settings
    public static final int CONNECTION_TIMEOUT = 5000; // 5 seconds
    public static final int READ_TIMEOUT = 10000; // 10 seconds
    
    // Switch between environments
    public static void switchToProduction(String netlifyDomain) {
        // Update production domain
        // Example: https://my-bank-app.netlify.app
    }
    
    public static void switchToDevelopment() {
        // Uses localhost by default
    }
}
