const sqlite3 = require('sqlite3').verbose();
const path = require('path');

// Database path
const dbPath = path.join(__dirname, '../../data/bank.db');

class Database {
  constructor() {
    this.db = new sqlite3.Database(dbPath, (err) => {
      if (err) {
        console.error('Error opening database:', err);
      } else {
        console.log('Connected to SQLite database');
        this.initializeTables();
      }
    });
  }

  initializeTables() {
    // Create accounts table
    this.db.run(`
      CREATE TABLE IF NOT EXISTS accounts (
        id TEXT PRIMARY KEY,
        accountNumber TEXT UNIQUE NOT NULL,
        accountHolderName TEXT NOT NULL,
        accountType TEXT NOT NULL,
        balance REAL NOT NULL,
        createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
        updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
      )
    `, (err) => {
      if (err) console.error('Error creating accounts table:', err);
      else console.log('Accounts table ready');
    });

    // Create transactions table
    this.db.run(`
      CREATE TABLE IF NOT EXISTS transactions (
        id TEXT PRIMARY KEY,
        accountNumber TEXT NOT NULL,
        type TEXT NOT NULL,
        amount REAL NOT NULL,
        balanceAfter REAL NOT NULL,
        description TEXT,
        timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
        FOREIGN KEY(accountNumber) REFERENCES accounts(accountNumber)
      )
    `, (err) => {
      if (err) console.error('Error creating transactions table:', err);
      else console.log('Transactions table ready');
    });

    // Create transfers table
    this.db.run(`
      CREATE TABLE IF NOT EXISTS transfers (
        id TEXT PRIMARY KEY,
        fromAccount TEXT NOT NULL,
        toAccount TEXT NOT NULL,
        amount REAL NOT NULL,
        status TEXT DEFAULT 'completed',
        timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
        FOREIGN KEY(fromAccount) REFERENCES accounts(accountNumber),
        FOREIGN KEY(toAccount) REFERENCES accounts(accountNumber)
      )
    `, (err) => {
      if (err) console.error('Error creating transfers table:', err);
      else console.log('Transfers table ready');
    });
  }

  // Create account
  createAccount(id, accountNumber, accountHolderName, balance, accountType) {
    return new Promise((resolve, reject) => {
      this.db.run(
        `INSERT INTO accounts (id, accountNumber, accountHolderName, balance, accountType)
         VALUES (?, ?, ?, ?, ?)`,
        [id, accountNumber, accountHolderName, balance, accountType],
        function(err) {
          if (err) reject(err);
          else resolve({ id, accountNumber, accountHolderName, balance, accountType });
        }
      );
    });
  }

  // Get all accounts
  getAllAccounts() {
    return new Promise((resolve, reject) => {
      this.db.all(
        `SELECT * FROM accounts ORDER BY createdAt DESC`,
        (err, rows) => {
          if (err) reject(err);
          else resolve(rows || []);
        }
      );
    });
  }

  // Get account by account number
  getAccount(accountNumber) {
    return new Promise((resolve, reject) => {
      this.db.get(
        `SELECT * FROM accounts WHERE accountNumber = ?`,
        [accountNumber],
        (err, row) => {
          if (err) reject(err);
          else resolve(row);
        }
      );
    });
  }

  // Update account balance
  updateBalance(accountNumber, newBalance) {
    return new Promise((resolve, reject) => {
      this.db.run(
        `UPDATE accounts SET balance = ?, updatedAt = CURRENT_TIMESTAMP WHERE accountNumber = ?`,
        [newBalance, accountNumber],
        function(err) {
          if (err) reject(err);
          else resolve({ accountNumber, balance: newBalance });
        }
      );
    });
  }

  // Delete account
  deleteAccount(accountNumber) {
    return new Promise((resolve, reject) => {
      this.db.run(
        `DELETE FROM accounts WHERE accountNumber = ?`,
        [accountNumber],
        function(err) {
          if (err) reject(err);
          else resolve({ accountNumber });
        }
      );
    });
  }

  // Add transaction
  addTransaction(id, accountNumber, type, amount, balanceAfter, description) {
    return new Promise((resolve, reject) => {
      this.db.run(
        `INSERT INTO transactions (id, accountNumber, type, amount, balanceAfter, description)
         VALUES (?, ?, ?, ?, ?, ?)`,
        [id, accountNumber, type, amount, balanceAfter, description],
        function(err) {
          if (err) reject(err);
          else resolve({ id, accountNumber, type, amount, balanceAfter, description });
        }
      );
    });
  }

  // Get account transactions
  getTransactions(accountNumber) {
    return new Promise((resolve, reject) => {
      this.db.all(
        `SELECT * FROM transactions WHERE accountNumber = ? ORDER BY timestamp DESC`,
        [accountNumber],
        (err, rows) => {
          if (err) reject(err);
          else resolve(rows || []);
        }
      );
    });
  }

  // Add transfer record
  addTransfer(id, fromAccount, toAccount, amount) {
    return new Promise((resolve, reject) => {
      this.db.run(
        `INSERT INTO transfers (id, fromAccount, toAccount, amount)
         VALUES (?, ?, ?, ?)`,
        [id, fromAccount, toAccount, amount],
        function(err) {
          if (err) reject(err);
          else resolve({ id, fromAccount, toAccount, amount });
        }
      );
    });
  }

  // Get total bank balance
  getTotalBalance() {
    return new Promise((resolve, reject) => {
      this.db.get(
        `SELECT SUM(balance) as totalBalance FROM accounts`,
        (err, row) => {
          if (err) reject(err);
          else resolve(row?.totalBalance || 0);
        }
      );
    });
  }

  close() {
    return new Promise((resolve, reject) => {
      this.db.close((err) => {
        if (err) reject(err);
        else resolve();
      });
    });
  }
}

module.exports = new Database();
