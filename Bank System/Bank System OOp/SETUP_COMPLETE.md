# JAVA BANK Management System - Complete Setup

## 🎉 What's Included

### 1. **Java GUI Application** ✅
Located in: `src/BankManagementSystemGUI.java`
- Beautiful pastel-colored interface
- JAVA BANK logo (airline-inspired design)
- 8 main features:
  - Create Account
  - Deposit Money
  - Withdraw Money
  - Check Balance
  - Transfer Money
  - View All Accounts
  - Bank Statistics
  - Exit

### 2. **Node.js Backend API** ✅
Located in: `backend/`

**Files Created:**
- `server.js` - Main Express server
- `routes/accounts.js` - API endpoints
- `models/Database.js` - SQLite database handler
- `package.json` - Dependencies and scripts
- `.env.example` - Environment configuration template
- `.gitignore` - Git ignore rules

**API Endpoints:**
```
GET    /api/health                           - Health check
GET    /api/accounts                         - Get all accounts
GET    /api/accounts/{accountNumber}         - Get single account
POST   /api/accounts                         - Create account
DELETE /api/accounts/{accountNumber}         - Delete account
POST   /api/accounts/{accountNumber}/deposit - Deposit money
POST   /api/accounts/{accountNumber}/withdraw- Withdraw money
POST   /api/transfer                         - Transfer money
GET    /api/accounts/{accountNumber}/transactions - Get transactions
GET    /api/statistics                       - Bank statistics
```

### 3. **SQLite Database** ✅
Automatically created with 3 tables:
- **accounts** - Store account information
- **transactions** - Track all transactions
- **transfers** - Record money transfers

### 4. **Netlify Deployment Ready** ✅
Files for deployment:
- `netlify.toml` - Netlify configuration
- `netlify/functions/api.js` - Serverless function
- `DEPLOYMENT_GUIDE.md` - Step-by-step deployment instructions

### 5. **Configuration Files** ✅
- `APIConfig.java` - Java API configuration
- `backend/README.md` - Backend documentation
- `DEPLOYMENT_GUIDE.md` - Complete deployment guide

## 📁 Project Structure

```
Bank System OOp/
├── src/
│   ├── App.java
│   ├── APIConfig.java
│   └── BankManagementSystemGUI.java
├── backend/
│   ├── models/
│   │   └── Database.js
│   ├── routes/
│   │   └── accounts.js
│   ├── middleware/
│   ├── server.js
│   ├── package.json
│   ├── .env.example
│   ├── .gitignore
│   └── README.md
├── netlify/
│   └── functions/
│       └── api.js
├── netlify.toml
├── DEPLOYMENT_GUIDE.md
└── README.md
```

## 🚀 Quick Start

### Local Development

1. **Start Backend Server:**
   ```bash
   cd backend
   npm install
   npm start
   ```
   Server runs on: `http://localhost:5000`

2. **Run Java GUI:**
   ```bash
   cd src
   javac BankManagementSystemGUI.java
   java BankManagementSystemGUI
   ```

### Deploy to Netlify

1. **Push to GitHub:**
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git branch -M main
   git remote add origin https://github.com/USERNAME/bank-system.git
   git push -u origin main
   ```

2. **Deploy via Netlify:**
   - Go to netlify.com
   - Connect GitHub repository
   - Build command: `npm install`
   - Functions directory: `netlify/functions`
   - Deploy!

3. **Update Java Configuration:**
   Edit `src/APIConfig.java`:
   ```java
   public static final String API_BASE = "https://YOUR_SITE.netlify.app/.netlify/functions/api";
   ```

## 📊 Database Schema

### Accounts Table
| Field | Type | Notes |
|-------|------|-------|
| id | TEXT | Primary Key (UUID) |
| accountNumber | TEXT | Unique account number |
| accountHolderName | TEXT | Name of account holder |
| accountType | TEXT | Savings/Current |
| balance | REAL | Current balance |
| createdAt | TIMESTAMP | Account creation time |
| updatedAt | TIMESTAMP | Last update time |

### Transactions Table
| Field | Type | Notes |
|-------|------|-------|
| id | TEXT | Primary Key (UUID) |
| accountNumber | TEXT | Foreign Key to accounts |
| type | TEXT | deposit/withdrawal/transfer |
| amount | REAL | Transaction amount |
| balanceAfter | REAL | Balance after transaction |
| description | TEXT | Transaction description |
| timestamp | TIMESTAMP | Transaction time |

### Transfers Table
| Field | Type | Notes |
|-------|------|-------|
| id | TEXT | Primary Key (UUID) |
| fromAccount | TEXT | Sender account |
| toAccount | TEXT | Receiver account |
| amount | REAL | Transfer amount |
| status | TEXT | Transfer status |
| timestamp | TIMESTAMP | Transfer time |

## 🔌 API Request Examples

### Create Account
```bash
curl -X POST http://localhost:5000/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "accountHolderName": "John Doe",
    "balance": 5000,
    "accountType": "Savings"
  }'
```

### Deposit Money
```bash
curl -X POST http://localhost:5000/api/accounts/ACC001/deposit \
  -H "Content-Type: application/json" \
  -d '{"amount": 500}'
```

### Transfer Money
```bash
curl -X POST http://localhost:5000/api/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccount": "ACC001",
    "toAccount": "ACC002",
    "amount": 1000
  }'
```

## 📋 Environment Variables

Create `backend/.env`:
```env
PORT=5000
NODE_ENV=development
DB_PATH=./data/bank.db
CORS_ORIGIN=*
API_VERSION=1.0.0
```

## ✨ Features Implemented

✅ GUI with pastel colors
✅ JAVA BANK logo on main screen
✅ SQLite database integration
✅ Complete REST API
✅ CRUD operations for accounts
✅ Transaction tracking
✅ Money transfer functionality
✅ Bank statistics
✅ Error handling
✅ CORS enabled
✅ Netlify ready
✅ Environment configuration
✅ Complete documentation

## 🔒 Security Features

- Input validation on all endpoints
- CORS configuration
- Environment variables for sensitive data
- Database foreign key constraints
- Transaction logging

## 📚 Documentation

1. `backend/README.md` - Backend API documentation
2. `DEPLOYMENT_GUIDE.md` - Netlify deployment guide
3. `src/APIConfig.java` - API configuration reference

## 🔄 Next Steps

1. ✅ Install backend dependencies: `npm install`
2. ✅ Start backend server: `npm start`
3. ✅ Test API endpoints locally
4. ✅ Push to GitHub
5. ✅ Deploy to Netlify
6. ✅ Update `APIConfig.java` with production URL
7. ✅ Recompile Java GUI
8. ✅ Test end-to-end functionality

## 🐛 Troubleshooting

### Backend won't start
- Check Node.js is installed: `node --version`
- Install dependencies: `npm install`
- Check port 5000 is not in use

### Database errors
- Database file is created automatically
- Check `backend/data` directory has write permissions

### CORS errors
- Ensure backend is running on localhost:5000
- Check CORS_ORIGIN in .env

### Netlify deployment fails
- Verify netlify.toml exists in root
- Check package.json has correct scripts
- Review Netlify build logs

## 💡 Tips

1. **Development**: Use `npm run dev` for hot-reload
2. **Testing**: Use Postman or curl to test API
3. **Production**: Change environment variables
4. **Database**: Consider PostgreSQL for larger deployments
5. **Security**: Update CORS origin in production

## 📞 Support

For issues:
1. Check logs in Netlify dashboard
2. Review error messages in console
3. Verify API endpoints are correct
4. Check network requests in browser DevTools

---

**Your Bank Management System is ready to use and deploy!** 🎉
