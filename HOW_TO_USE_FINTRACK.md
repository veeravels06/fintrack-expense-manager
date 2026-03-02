# How to Use FinTrack Application

## 🚀 Getting Started

The application is now running with a complete UI connected to the backend!

### Access the Application
Open your browser and go to: **http://localhost:8080**

---

## 📋 Step-by-Step Guide

### Step 1: Create a User Account
1. Go to the **User Management** section
2. Enter your username (e.g., "john_doe")
3. Enter your email (e.g., "john@example.com")
4. Click **"Create User"** button
5. You'll see a response with your **User ID** (remember this number!)

**Example Response:**
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com"
}
```

### Step 2: Create Expense Categories
1. Go to the **Category Management** section
2. Enter your **User ID** (from Step 1)
3. Enter category name (e.g., "Food", "Travel", "Shopping")
4. Enter description (optional)
5. Click **"Create Category"**
6. Repeat for multiple categories
7. Click **"View My Categories"** to see all your categories with their IDs

**Example Categories:**
- Food (ID: 1)
- Travel (ID: 2)
- Shopping (ID: 3)
- Entertainment (ID: 4)

### Step 3: Add Expenses
1. Go to the **Expense Management** section
2. Enter your **User ID**
3. Enter **Category ID** (from Step 2)
4. Enter the **Amount** (e.g., 500.00)
5. Enter **Description** (e.g., "Lunch at restaurant")
6. Select the **Date**
7. Click **"Add Expense"**
8. Repeat to add more expenses

**Example Expenses:**
- Amount: 500, Description: "Lunch", Category: Food (1), Date: 2026-03-02
- Amount: 2000, Description: "Flight ticket", Category: Travel (2), Date: 2026-03-01
- Amount: 1500, Description: "Groceries", Category: Food (1), Date: 2026-03-03

### Step 4: View All Your Expenses
1. In the **Expense Management** section
2. Enter your **User ID**
3. Click **"View My Expenses"**
4. You'll see a table with all your expenses

### Step 5: Calculate Monthly Budget/Analysis
1. Go to the **Monthly Expense Analysis** section
2. Enter your **User ID**
3. Enter **Month** (1-12, e.g., 3 for March)
4. Enter **Year** (e.g., 2026)
5. Click **"Get Analysis"**
6. You'll see:
   - **Total Expenses** for that month
   - **Detailed list** of all expenses in that month

---

## 🔄 How Frontend & Backend Are Connected

### Frontend (HTML/JavaScript)
- Located at: `src/main/resources/static/index.html`
- Uses JavaScript `fetch()` API to communicate with backend
- Sends HTTP requests (GET, POST) to backend APIs

### Backend (Spring Boot)
- REST API endpoints at: `http://localhost:8080/api/*`
- Receives requests from frontend
- Processes data and stores in MySQL database
- Sends responses back to frontend

### Connection Flow:
```
User fills form → JavaScript sends data → Backend API receives → 
Saves to MySQL → Backend responds → JavaScript displays result
```

---

## 📊 API Endpoints (Already Connected in UI)

### Users
- **Create User**: `POST /api/users`
- **Get All Users**: `GET /api/users`
- **Get User by ID**: `GET /api/users/{id}`

### Categories
- **Create Category**: `POST /api/categories`
- **Get User Categories**: `GET /api/categories/user/{userId}`

### Expenses
- **Add Expense**: `POST /api/expenses`
- **Get User Expenses**: `GET /api/expenses/user/{userId}`
- **Monthly Analysis**: `GET /api/expenses/analysis?userId={id}&month={m}&year={y}`

---

## 💡 Tips

1. **Remember your User ID** - You'll need it for all operations
2. **Remember Category IDs** - Use "View My Categories" to see them
3. **Date Format** - Use the date picker or format as YYYY-MM-DD
4. **View Results** - After each action, check the result box below the buttons
5. **Multiple Users** - You can create multiple users and switch between them

---

## 🎯 Example Workflow

1. Create user "Alice" → Get User ID: 1
2. Create categories:
   - Food → Category ID: 1
   - Transport → Category ID: 2
3. Add expenses:
   - ₹500 for "Breakfast" (Food, Category 1)
   - ₹200 for "Bus fare" (Transport, Category 2)
   - ₹800 for "Dinner" (Food, Category 1)
4. View all expenses → See 3 expenses
5. Get monthly analysis → Total: ₹1500

---

## ✅ Your Application is Fully Connected!

- ✅ Frontend UI is ready
- ✅ Backend API is running
- ✅ MySQL database is connected
- ✅ All data is being saved and retrieved

Just open **http://localhost:8080** and start using it!
