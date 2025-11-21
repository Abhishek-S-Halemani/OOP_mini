const express = require('express');
const { v4: uuidv4 } = require('uuid');
const db = require('../models/Database');

const router = express.Router();

// Create account
router.post('/accounts', async (req, res) => {
  try {
    const { accountNumber, accountHolderName, balance, accountType } = req.body;

    // Validate input
    if (!accountNumber || !accountHolderName || balance === undefined || !accountType) {
      return res.status(400).json({ error: 'Missing required fields' });
    }

    // Check if account already exists
    const existing = await db.getAccount(accountNumber);
    if (existing) {
      return res.status(409).json({ error: 'Account already exists' });
    }

    const id = uuidv4();
    const account = await db.createAccount(id, accountNumber, accountHolderName, balance, accountType);
    
    // Add initial deposit transaction if balance > 0
    if (balance > 0) {
      await db.addTransaction(uuidv4(), accountNumber, 'deposit', balance, balance, 'Initial deposit');
    }

    res.status(201).json({ success: true, account });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Get all accounts
router.get('/accounts', async (req, res) => {
  try {
    const accounts = await db.getAllAccounts();
    res.json({ success: true, accounts });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Get single account
router.get('/accounts/:accountNumber', async (req, res) => {
  try {
    const { accountNumber } = req.params;
    const account = await db.getAccount(accountNumber);
    
    if (!account) {
      return res.status(404).json({ error: 'Account not found' });
    }

    res.json({ success: true, account });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Deposit money
router.post('/accounts/:accountNumber/deposit', async (req, res) => {
  try {
    const { accountNumber } = req.params;
    const { amount } = req.body;

    if (!amount || amount <= 0) {
      return res.status(400).json({ error: 'Invalid amount' });
    }

    const account = await db.getAccount(accountNumber);
    if (!account) {
      return res.status(404).json({ error: 'Account not found' });
    }

    const newBalance = account.balance + amount;
    await db.updateBalance(accountNumber, newBalance);
    await db.addTransaction(uuidv4(), accountNumber, 'deposit', amount, newBalance, `Deposit of $${amount}`);

    res.json({ success: true, newBalance });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Withdraw money
router.post('/accounts/:accountNumber/withdraw', async (req, res) => {
  try {
    const { accountNumber } = req.params;
    const { amount } = req.body;

    if (!amount || amount <= 0) {
      return res.status(400).json({ error: 'Invalid amount' });
    }

    const account = await db.getAccount(accountNumber);
    if (!account) {
      return res.status(404).json({ error: 'Account not found' });
    }

    if (account.balance < amount) {
      return res.status(400).json({ error: 'Insufficient balance' });
    }

    const newBalance = account.balance - amount;
    await db.updateBalance(accountNumber, newBalance);
    await db.addTransaction(uuidv4(), accountNumber, 'withdrawal', amount, newBalance, `Withdrawal of $${amount}`);

    res.json({ success: true, newBalance });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Transfer money
router.post('/transfer', async (req, res) => {
  try {
    const { fromAccount, toAccount, amount } = req.body;

    if (!fromAccount || !toAccount || !amount || amount <= 0) {
      return res.status(400).json({ error: 'Invalid transfer details' });
    }

    const senderAccount = await db.getAccount(fromAccount);
    const receiverAccount = await db.getAccount(toAccount);

    if (!senderAccount || !receiverAccount) {
      return res.status(404).json({ error: 'One or both accounts not found' });
    }

    if (senderAccount.balance < amount) {
      return res.status(400).json({ error: 'Insufficient balance' });
    }

    const senderNewBalance = senderAccount.balance - amount;
    const receiverNewBalance = receiverAccount.balance + amount;

    await db.updateBalance(fromAccount, senderNewBalance);
    await db.updateBalance(toAccount, receiverNewBalance);
    await db.addTransfer(uuidv4(), fromAccount, toAccount, amount);
    await db.addTransaction(uuidv4(), fromAccount, 'transfer', amount, senderNewBalance, `Transfer to ${toAccount}`);
    await db.addTransaction(uuidv4(), toAccount, 'transfer_received', amount, receiverNewBalance, `Transfer from ${fromAccount}`);

    res.json({ success: true, message: 'Transfer successful' });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Get transactions for account
router.get('/accounts/:accountNumber/transactions', async (req, res) => {
  try {
    const { accountNumber } = req.params;
    const transactions = await db.getTransactions(accountNumber);
    res.json({ success: true, transactions });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Get bank statistics
router.get('/statistics', async (req, res) => {
  try {
    const accounts = await db.getAllAccounts();
    const totalBalance = await db.getTotalBalance();
    
    res.json({
      success: true,
      statistics: {
        totalAccounts: accounts.length,
        totalBalance: totalBalance || 0,
        averageBalance: accounts.length > 0 ? (totalBalance || 0) / accounts.length : 0
      }
    });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// Delete account
router.delete('/accounts/:accountNumber', async (req, res) => {
  try {
    const { accountNumber } = req.params;
    const account = await db.getAccount(accountNumber);
    
    if (!account) {
      return res.status(404).json({ error: 'Account not found' });
    }

    await db.deleteAccount(accountNumber);
    res.json({ success: true, message: 'Account deleted successfully' });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

module.exports = router;
