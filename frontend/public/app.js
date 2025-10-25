const API_BASE = 'http://localhost:8080/api';
let currentUser = null;
let pieChart = null;

// Authentication functions
function showAuthTab(tab) {
    document.querySelectorAll('.tab-btn').forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll('.auth-form').forEach(form => form.classList.remove('active'));
    
    if (tab === 'login') {
        document.querySelector('.tab-btn:nth-child(1)').classList.add('active');
        document.getElementById('login-form').classList.add('active');
    } else {
        document.querySelector('.tab-btn:nth-child(2)').classList.add('active');
        document.getElementById('register-form').classList.add('active');
    }
}

async function register() {
    const username = document.getElementById('register-username').value;
    const email = document.getElementById('register-email').value;
    const password = document.getElementById('register-password').value;

    try {
        const response = await fetch(`${API_BASE}/users/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, email, password })
        });

        const data = await response.json();
        showMessage(data.message, response.ok);
        
        if (response.ok) {
            showAuthTab('login');
            clearAuthForms();
        }
    } catch (error) {
        showMessage('Registration failed: ' + error.message, false);
    }
}

async function login() {
    const username = document.getElementById('login-username').value;
    const password = document.getElementById('login-password').value;

    try {
        const response = await fetch(`${API_BASE}/users/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        const data = await response.json();
        
        if (response.ok) {
            currentUser = data.user;
            showDashboard();
            loadUserData();
        } else {
            showMessage(data.message, false);
        }
    } catch (error) {
        showMessage('Login failed: ' + error.message, false);
    }
}

function logout() {
    currentUser = null;
    showAuthSection();
    clearAuthForms();
}

function showMessage(message, isSuccess) {
    const messageDiv = document.getElementById('auth-message');
    messageDiv.textContent = message;
    messageDiv.style.background = isSuccess ? '#d4edda' : '#f8d7da';
    messageDiv.style.color = isSuccess ? '#155724' : '#721c24';
    messageDiv.style.display = 'block';
}

function clearAuthForms() {
    document.getElementById('login-username').value = '';
    document.getElementById('login-password').value = '';
    document.getElementById('register-username').value = '';
    document.getElementById('register-email').value = '';
    document.getElementById('register-password').value = '';
}

// Navigation functions
function showAuthSection() {
    document.getElementById('auth-section').classList.add('active');
    document.getElementById('dashboard-section').classList.remove('active');
}

function showDashboard() {
    document.getElementById('auth-section').classList.remove('active');
    document.getElementById('dashboard-section').classList.add('active');
    document.getElementById('welcome-user').textContent = `Welcome, ${currentUser.username}!`;
}

function showTab(tabName) {
    document.querySelectorAll('.tab-content').forEach(tab => tab.classList.remove('active'));
    document.querySelectorAll('.nav-btn').forEach(btn => btn.classList.remove('active'));
    
    document.getElementById(`${tabName}-tab`).classList.add('active');
    
    // Update active nav button based on tab name
    const tabIndex = {
        'transactions': 1,
        'budgets': 2,
        'goals': 3,
        'analytics': 4
    };
    document.querySelector(`.nav-btn:nth-child(${tabIndex[tabName]})`).classList.add('active');
    
    if (tabName === 'transactions') {
        loadTransactions();
    } else if (tabName === 'budgets') {
        loadBudgets();
    } else if (tabName === 'goals') {
        loadGoals();
    } else if (tabName === 'analytics') {
        loadAnalytics();
    }
}

// Transaction functions
async function addTransaction() {
    const amount = document.getElementById('amount').value;
    const description = document.getElementById('description').value;
    const category = document.getElementById('category').value;
    const type = document.getElementById('type').value;
    const paymentType = document.getElementById('payment-type').value;
    const date = document.getElementById('date').value;

    if (!amount || !description || !category || !type || !paymentType || !date) {
        alert('Please fill all fields');
        return;
    }

    const transaction = {
        userId: currentUser.id,
        amount: parseFloat(amount),
        description: description,
        category: category,
        type: type,
        paymentType: paymentType,
        date: date
    };

    try {
        const response = await fetch(`${API_BASE}/transactions`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(transaction)
        });

        if (response.ok) {
            clearTransactionForm();
            loadTransactions();
            alert('Transaction added successfully!');
        } else {
            const error = await response.text();
            alert('Failed to add transaction: ' + error);
        }
    } catch (error) {
        alert('Failed to add transaction: ' + error.message);
    }
}

async function loadTransactions() {
    try {
        const response = await fetch(`${API_BASE}/transactions/user/${currentUser.id}`);
        if (!response.ok) {
            throw new Error('Failed to fetch transactions');
        }
        const transactions = await response.json();
        
        const container = document.getElementById('transactions-container');
        container.innerHTML = '';
        
        if (transactions.length === 0) {
            container.innerHTML = '<p>No transactions found.</p>';
            return;
        }
        
        transactions.forEach(transaction => {
            const transactionDiv = document.createElement('div');
            transactionDiv.className = `item-card ${transaction.type.toLowerCase()}`;
            transactionDiv.innerHTML = `
                <strong>${transaction.description}</strong>
                <br>Amount: $${transaction.amount} | Category: ${transaction.category}
                <br>Type: ${transaction.type} | Payment: ${transaction.paymentType}
                <br>Date: ${transaction.date}
                <button class="delete-btn" onclick="deleteTransaction(${transaction.id})">Delete</button>
            `;
            container.appendChild(transactionDiv);
        });
    } catch (error) {
        console.error('Error loading transactions:', error);
        document.getElementById('transactions-container').innerHTML = '<p>Error loading transactions.</p>';
    }
}

async function deleteTransaction(id) {
    if (!confirm('Are you sure you want to delete this transaction?')) return;
    
    try {
        const response = await fetch(`${API_BASE}/transactions/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            loadTransactions();
            loadAnalytics();
        } else {
            alert('Failed to delete transaction');
        }
    } catch (error) {
        alert('Error deleting transaction: ' + error.message);
    }
}

function clearTransactionForm() {
    document.getElementById('amount').value = '';
    document.getElementById('description').value = '';
    document.getElementById('category').value = '';
    document.getElementById('type').value = '';
    document.getElementById('payment-type').value = '';
    document.getElementById('date').value = '';
}

// Budget functions
async function addBudget() {
    const category = document.getElementById('budget-category').value;
    const amount = document.getElementById('budget-amount').value;
    const monthYear = document.getElementById('budget-month').value;

    if (!category || !amount || !monthYear) {
        alert('Please fill all fields');
        return;
    }

    const budget = {
        userId: currentUser.id,
        category: category,
        amount: parseFloat(amount),
        monthYear: monthYear
    };

    try {
        const response = await fetch(`${API_BASE}/budgets`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(budget)
        });

        if (response.ok) {
            clearBudgetForm();
            loadBudgets();
            alert('Budget added successfully!');
        } else {
            const error = await response.text();
            alert('Failed to add budget: ' + error);
        }
    } catch (error) {
        alert('Failed to add budget: ' + error.message);
    }
}

async function loadBudgets() {
    try {
        const response = await fetch(`${API_BASE}/budgets/user/${currentUser.id}`);
        if (!response.ok) {
            throw new Error('Failed to fetch budgets');
        }
        const budgets = await response.json();
        
        const container = document.getElementById('budgets-container');
        container.innerHTML = '';
        
        if (budgets.length === 0) {
            container.innerHTML = '<p>No budgets found.</p>';
            return;
        }
        
        budgets.forEach(budget => {
            const budgetDiv = document.createElement('div');
            budgetDiv.className = 'item-card';
            budgetDiv.innerHTML = `
                <strong>${budget.category}</strong>
                <br>Amount: $${budget.amount} | Month: ${budget.monthYear}
                <button class="delete-btn" onclick="deleteBudget(${budget.id})">Delete</button>
            `;
            container.appendChild(budgetDiv);
        });
    } catch (error) {
        console.error('Error loading budgets:', error);
        document.getElementById('budgets-container').innerHTML = '<p>Error loading budgets.</p>';
    }
}

async function deleteBudget(id) {
    if (!confirm('Are you sure you want to delete this budget?')) return;
    
    try {
        const response = await fetch(`${API_BASE}/budgets/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            loadBudgets();
        } else {
            alert('Failed to delete budget');
        }
    } catch (error) {
        alert('Error deleting budget: ' + error.message);
    }
}

function clearBudgetForm() {
    document.getElementById('budget-category').value = '';
    document.getElementById('budget-amount').value = '';
    document.getElementById('budget-month').value = '';
}

// Goal functions
async function addGoal() {
    const goalName = document.getElementById('goal-name').value;
    const goalAmount = document.getElementById('goal-amount').value;
    const currentAmount = document.getElementById('current-amount').value || 0;
    const targetDate = document.getElementById('target-date').value;

    if (!goalName || !goalAmount || !targetDate) {
        alert('Please fill all fields');
        return;
    }

    const goal = {
        userId: currentUser.id,
        goalName: goalName,
        goalAmount: parseFloat(goalAmount),
        currentAmount: parseFloat(currentAmount),
        targetDate: targetDate
    };

    try {
        const response = await fetch(`${API_BASE}/goals`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(goal)
        });

        if (response.ok) {
            clearGoalForm();
            loadGoals();
            alert('Financial goal added successfully!');
        } else {
            const error = await response.text();
            alert('Failed to add goal: ' + error);
        }
    } catch (error) {
        alert('Failed to add goal: ' + error.message);
    }
}

async function loadGoals() {
    try {
        const response = await fetch(`${API_BASE}/goals/user/${currentUser.id}`);
        if (!response.ok) {
            throw new Error('Failed to fetch goals');
        }
        const goals = await response.json();
        
        const container = document.getElementById('goals-container');
        container.innerHTML = '';
        
        if (goals.length === 0) {
            container.innerHTML = '<p>No financial goals found.</p>';
            return;
        }
        
        goals.forEach(goal => {
            const progress = (goal.currentAmount / goal.goalAmount) * 100;
            const goalDiv = document.createElement('div');
            goalDiv.className = 'item-card';
            goalDiv.innerHTML = `
                <strong>${goal.goalName}</strong>
                <br>Target: $${goal.goalAmount} | Current: $${goal.currentAmount}
                <br>Progress: ${progress.toFixed(1)}% | Target Date: ${goal.targetDate}
                <div style="background: #ddd; height: 10px; border-radius: 5px; margin: 5px 0;">
                    <div style="background: #667eea; height: 100%; width: ${Math.min(progress, 100)}%; border-radius: 5px;"></div>
                </div>
                <button class="delete-btn" onclick="deleteGoal(${goal.id})">Delete</button>
            `;
            container.appendChild(goalDiv);
        });
    } catch (error) {
        console.error('Error loading goals:', error);
        document.getElementById('goals-container').innerHTML = '<p>Error loading goals.</p>';
    }
}

async function deleteGoal(id) {
    if (!confirm('Are you sure you want to delete this goal?')) return;
    
    try {
        const response = await fetch(`${API_BASE}/goals/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            loadGoals();
        } else {
            alert('Failed to delete goal');
        }
    } catch (error) {
        alert('Error deleting goal: ' + error.message);
    }
}

function clearGoalForm() {
    document.getElementById('goal-name').value = '';
    document.getElementById('goal-amount').value = '';
    document.getElementById('current-amount').value = '0';
    document.getElementById('target-date').value = '';
}

// Analytics functions
async function loadAnalytics() {
    try {
        const response = await fetch(`${API_BASE}/transactions/user/${currentUser.id}`);
        if (!response.ok) {
            throw new Error('Failed to fetch transactions for analytics');
        }
        const transactions = await response.json();
        
        let totalIncome = 0;
        let totalExpenses = 0;
        const expensesByCategory = {};
        
        transactions.forEach(transaction => {
            if (transaction.type === 'INCOME') {
                totalIncome += parseFloat(transaction.amount);
            } else if (transaction.type === 'EXPENSE') {
                totalExpenses += parseFloat(transaction.amount);
                
                if (!expensesByCategory[transaction.category]) {
                    expensesByCategory[transaction.category] = 0;
                }
                expensesByCategory[transaction.category] += parseFloat(transaction.amount);
            }
        });
        
        document.getElementById('total-income').textContent = `$${totalIncome.toFixed(2)}`;
        document.getElementById('total-expenses').textContent = `$${totalExpenses.toFixed(2)}`;
        document.getElementById('net-balance').textContent = `$${(totalIncome - totalExpenses).toFixed(2)}`;
        
        createPieChart(expensesByCategory);
    } catch (error) {
        console.error('Error loading analytics:', error);
    }
}

function createPieChart(expensesByCategory) {
    const ctx = document.getElementById('pieChart').getContext('2d');
    
    if (pieChart) {
        pieChart.destroy();
    }
    
    const categories = Object.keys(expensesByCategory);
    const amounts = Object.values(expensesByCategory);
    
    if (categories.length === 0) {
        ctx.clearRect(0, 0, ctx.canvas.width, ctx.canvas.height);
        ctx.font = '16px Arial';
        ctx.fillText('No expense data available', 50, 50);
        return;
    }
    
    pieChart = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: categories,
            datasets: [{
                data: amounts,
                backgroundColor: [
                    '#FF6384', '#36A2EB', '#FFCE56', '#4BC0C0',
                    '#9966FF', '#FF9F40', '#FF6384', '#C9CBCF'
                ]
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: {
                    position: 'bottom'
                },
                title: {
                    display: true,
                    text: 'Expenses by Category'
                }
            }
        }
    });
}

// Load all user data
function loadUserData() {
    loadTransactions();
    loadBudgets();
    loadGoals();
    loadAnalytics();
}

// Initialize app
document.addEventListener('DOMContentLoaded', function() {
    showAuthSection();
    
    // Set default date to today
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('date').value = today;
    document.getElementById('target-date').value = today;
    
    // Set default month to current month
    const currentMonth = new Date().toISOString().slice(0, 7);
    document.getElementById('budget-month').value = currentMonth;
});