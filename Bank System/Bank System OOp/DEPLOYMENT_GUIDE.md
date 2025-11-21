# Deployment Guide - JAVA BANK Management System

## Quick Start Deployment to Netlify

### Step 1: Prepare Your Repository

```bash
# Initialize git if not already done
cd "c:\Users\abhis\Desktop\Bank System\Bank System OOp"
git init

# Create .gitignore at root
echo node_modules/ > .gitignore
echo .env >> .gitignore
echo .env.local >> .gitignore
echo data/ >> .gitignore
echo *.log >> .gitignore

# Add all files
git add .
git commit -m "Initial commit: Bank Management System with Database"
```

### Step 2: Create GitHub Repository

1. Go to [GitHub.com](https://github.com)
2. Click "New Repository"
3. Name it: `bank-management-system`
4. Do NOT initialize with README (we already have one)
5. Click "Create Repository"

### Step 3: Push to GitHub

```bash
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/bank-management-system.git
git push -u origin main
```

### Step 4: Deploy to Netlify

#### Option A: Using Netlify UI

1. Go to [Netlify.com](https://netlify.com) and sign up/login
2. Click "New site from Git"
3. Select "GitHub"
4. Authorize Netlify to access your GitHub
5. Select your `bank-management-system` repository
6. Configure build settings:
   - **Build command**: `npm install && npm run build`
   - **Functions directory**: `netlify/functions`
   - **Publish directory**: `backend`
7. Click "Deploy site"
8. Add environment variables:
   - Go to Site settings → Build & Deploy → Environment
   - Add the following:
     ```
     PORT=5000
     NODE_ENV=production
     DB_PATH=./data/bank.db
     CORS_ORIGIN=*
     API_VERSION=1.0.0
     ```

#### Option B: Using Netlify CLI

1. Install Netlify CLI:
   ```bash
   npm install -g netlify-cli
   ```

2. Login to Netlify:
   ```bash
   netlify login
   ```

3. Deploy:
   ```bash
   cd "c:\Users\abhis\Desktop\Bank System\Bank System OOp"
   netlify deploy --prod
   ```

### Step 5: Test Your API

After deployment, test the endpoints:

```bash
# Replace YOUR_SITE_NAME with your Netlify domain
YOUR_API_URL=https://YOUR_SITE_NAME.netlify.app

# Health check
curl $YOUR_API_URL/.netlify/functions/api/health

# Get all accounts
curl $YOUR_API_URL/.netlify/functions/api/accounts

# Create account
curl -X POST $YOUR_API_URL/.netlify/functions/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "accountHolderName": "John Doe",
    "balance": 5000,
    "accountType": "Savings"
  }'
```

## Environment Setup

### Install Node.js Dependencies

```bash
cd backend
npm install
```

This will install:
- express
- sqlite3
- cors
- dotenv
- body-parser
- uuid
- nodemon (dev)

### Create .env File

```bash
# Copy the example
cp .env.example .env

# Edit .env with your settings
# PORT=5000
# NODE_ENV=development
# DB_PATH=./data/bank.db
```

## Local Testing

### Start Development Server

```bash
cd backend
npm run dev
```

The server will run at `http://localhost:5000`

### Test API Endpoints

Using PowerShell or curl:

```powershell
# Health check
Invoke-RestMethod -Uri "http://localhost:5000/api/health" -Method Get

# Create account
$body = @{
    accountNumber = "ACC001"
    accountHolderName = "John Doe"
    balance = 5000
    accountType = "Savings"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:5000/api/accounts" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

## Production Checklist

- [ ] Set `NODE_ENV=production` in Netlify
- [ ] Configure proper CORS origin (not `*`)
- [ ] Set up database backup strategy
- [ ] Enable HTTPS (Netlify does this automatically)
- [ ] Set up monitoring and logging
- [ ] Configure rate limiting for production
- [ ] Review security headers in netlify.toml
- [ ] Test all API endpoints in production
- [ ] Set up custom domain (optional)

## Troubleshooting

### Build Fails
- Check that all dependencies are in package.json
- Ensure netlify.toml exists in root directory
- Verify Node.js version compatibility (>=14)

### Database Connection Issues
- Ensure database directory exists: `/backend/data`
- Check file permissions
- Review database path in .env

### CORS Errors
- Verify CORS configuration in server.js
- Check frontend origin matches CORS_ORIGIN

### Database File Not Found
- Netlify may not persist files. Consider using:
  - Firebase Realtime Database
  - MongoDB Atlas
  - Supabase
  - AWS DynamoDB

## Upgrading to Production Database

For production, consider migrating from SQLite to:

### Option 1: MongoDB Atlas (Recommended)
1. Create free account at [MongoDB.com](https://mongodb.com)
2. Create cluster
3. Get connection string
4. Update Database.js to use mongoose

### Option 2: PostgreSQL on Heroku
1. Create Heroku account
2. Use Heroku PostgreSQL add-on
3. Update Database.js for PostgreSQL

### Option 3: Supabase
1. Go to [Supabase.com](https://supabase.com)
2. Create project
3. Use PostgreSQL connection

## Support & Resources

- [Express.js Documentation](https://expressjs.com)
- [Netlify Functions](https://docs.netlify.com/functions/overview)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [Node.js Best Practices](https://nodejs.org/en/docs/)

## Next Steps

1. Deploy to Netlify ✅
2. Connect your Java GUI to the API
3. Add authentication (JWT)
4. Implement rate limiting
5. Add API documentation (Swagger/OpenAPI)
6. Set up automated testing
7. Configure monitoring and analytics
