# JAVA BANK Management System - Backend API

A comprehensive banking system backend built with Node.js, Express, and SQLite database.

## Features

- ✈️ Create and manage bank accounts
- 💰 Deposit and withdraw money
- 🔄 Transfer money between accounts
- 📊 Transaction history tracking
- 📈 Bank statistics and reporting
- 🔐 CORS enabled for secure API access
- 🚀 Ready for Netlify deployment

## Project Structure

```
backend/
├── models/
│   └── Database.js          # SQLite database handler
├── routes/
│   └── accounts.js          # Account management routes
├── middleware/
├── netlify/
│   └── functions/
│       └── api.js           # Netlify serverless function
├── server.js                # Main Express server
├── package.json             # Project dependencies
├── .env.example             # Environment variables template
└── README.md                # This file
```

## Installation

### Local Development

1. **Install Dependencies**
   ```bash
   cd backend
   npm install
   ```

2. **Set up Environment Variables**
   ```bash
   cp .env.example .env
   ```

3. **Run the Server**
   ```bash
   npm start
   ```
   
   For development with auto-reload:
   ```bash
   npm run dev
   ```

The server will run on `http://localhost:5000`

## API Endpoints

### Health Check
- `GET /api/health` - Check API status

### Account Management
- `GET /api/accounts` - Get all accounts
- `GET /api/accounts/:accountNumber` - Get specific account
- `POST /api/accounts` - Create new account
- `DELETE /api/accounts/:accountNumber` - Delete account

### Transactions
- `POST /api/accounts/:accountNumber/deposit` - Deposit money
- `POST /api/accounts/:accountNumber/withdraw` - Withdraw money
- `POST /api/transfer` - Transfer between accounts
- `GET /api/accounts/:accountNumber/transactions` - Get account transactions

### Statistics
- `GET /api/statistics` - Get bank statistics

## Request/Response Examples

### Create Account
```bash
POST /api/accounts
Content-Type: application/json

{
  "accountNumber": "ACC001",
  "accountHolderName": "John Doe",
  "balance": 5000,
  "accountType": "Savings"
}

Response:
{
  "success": true,
  "account": {
    "id": "uuid",
    "accountNumber": "ACC001",
    "accountHolderName": "John Doe",
    "balance": 5000,
    "accountType": "Savings"
  }
}
```

### Deposit Money
```bash
POST /api/accounts/ACC001/deposit
Content-Type: application/json

{
  "amount": 500
}

Response:
{
  "success": true,
  "newBalance": 5500
}
```

### Transfer Money
```bash
POST /api/transfer
Content-Type: application/json

{
  "fromAccount": "ACC001",
  "toAccount": "ACC002",
  "amount": 1000
}

Response:
{
  "success": true,
  "message": "Transfer successful"
}
```

## Database Schema

### Accounts Table
- `id` (TEXT, PRIMARY KEY) - Unique identifier
- `accountNumber` (TEXT, UNIQUE) - Account number
- `accountHolderName` (TEXT) - Account holder name
- `accountType` (TEXT) - Savings/Current
- `balance` (REAL) - Current balance
- `createdAt` (TIMESTAMP) - Creation timestamp
- `updatedAt` (TIMESTAMP) - Last update timestamp

### Transactions Table
- `id` (TEXT, PRIMARY KEY) - Transaction ID
- `accountNumber` (TEXT) - Related account
- `type` (TEXT) - deposit/withdrawal/transfer
- `amount` (REAL) - Transaction amount
- `balanceAfter` (REAL) - Balance after transaction
- `description` (TEXT) - Transaction description
- `timestamp` (TIMESTAMP) - Transaction time

### Transfers Table
- `id` (TEXT, PRIMARY KEY) - Transfer ID
- `fromAccount` (TEXT) - Sender account
- `toAccount` (TEXT) - Receiver account
- `amount` (REAL) - Transfer amount
- `status` (TEXT) - Transfer status
- `timestamp` (TIMESTAMP) - Transfer time

## Deployment to Netlify

### Prerequisites
- GitHub account with repository
- Netlify account

### Steps

1. **Push to GitHub**
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git branch -M main
   git remote add origin https://github.com/username/bank-system.git
   git push -u origin main
   ```

2. **Connect to Netlify**
   - Go to [Netlify](https://netlify.com)
   - Click "New site from Git"
   - Select GitHub repository
   - Configure build settings:
     - Build command: `npm install`
     - Functions directory: `netlify/functions`
     - Publish directory: `public`

3. **Environment Variables**
   - In Netlify Dashboard, go to Settings → Build & Deploy → Environment
   - Add your environment variables from `.env`

4. **Deploy**
   - Netlify will automatically deploy on git push
   - Your API will be available at `https://your-site.netlify.app/.netlify/functions/api`

### Accessing the API on Netlify
```
https://your-site.netlify.app/.netlify/functions/api/accounts
https://your-site.netlify.app/.netlify/functions/api/health
https://your-site.netlify.app/.netlify/functions/api/statistics
```

## Environment Variables

Create a `.env` file in the backend directory:

```env
PORT=5000
NODE_ENV=development
DB_PATH=./data/bank.db
CORS_ORIGIN=*
API_VERSION=1.0.0
```

## Security Notes

1. **CORS**: Currently allowing all origins. Restrict in production:
   ```javascript
   cors({
     origin: 'https://yourdomain.com',
     credentials: true
   })
   ```

2. **Environment Variables**: Never commit `.env` file
   - Add `.env` to `.gitignore`
   - Use `.env.example` for reference

3. **Input Validation**: All endpoints validate input data

4. **Database**: SQLite is suitable for development. Consider PostgreSQL for production.

## Dependencies

- `express` - Web framework
- `sqlite3` - Database engine
- `cors` - Cross-origin resource sharing
- `dotenv` - Environment variables
- `body-parser` - Request parsing
- `uuid` - Unique ID generation
- `nodemon` - Development auto-reload

## License

MIT

## Support

For issues or questions, please create an issue in the GitHub repository.
