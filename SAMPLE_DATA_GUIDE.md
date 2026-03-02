# Sample Data for FinTrack Application

## 📝 How to Use This Sample Data

### Method 1: Using the Web UI (Recommended)

Open **http://localhost:8080** and enter the data manually using the forms.

---

## 👤 STEP 1: Create Users

### User 1
- **Username**: john_doe
- **Email**: john.doe@gmail.com
- **Action**: Click "Create User"
- **Expected Result**: You'll get User ID: 1

### User 2
- **Username**: alice_smith
- **Email**: alice.smith@gmail.com
- **Action**: Click "Create User"
- **Expected Result**: You'll get User ID: 2

### User 3
- **Username**: bob_wilson
- **Email**: bob.wilson@gmail.com
- **Action**: Click "Create User"
- **Expected Result**: You'll get User ID: 3

---

## 📁 STEP 2: Create Categories (for User ID: 1)

### Category 1: Food
- **User ID**: 1
- **Name**: Food
- **Description**: Food and dining expenses
- **Expected Result**: Category ID: 1

### Category 2: Travel
- **User ID**: 1
- **Name**: Travel
- **Description**: Transportation and travel costs
- **Expected Result**: Category ID: 2

### Category 3: Shopping
- **User ID**: 1
- **Name**: Shopping
- **Description**: Shopping and retail purchases
- **Expected Result**: Category ID: 3

### Category 4: Entertainment
- **User ID**: 1
- **Name**: Entertainment
- **Description**: Movies, games, and entertainment
- **Expected Result**: Category ID: 4

### Category 5: Utilities
- **User ID**: 1
- **Name**: Utilities
- **Description**: Electricity, water, internet bills
- **Expected Result**: Category ID: 5

### Category 6: Healthcare
- **User ID**: 1
- **Name**: Healthcare
- **Description**: Medical and health expenses
- **Expected Result**: Category ID: 6

---

## 💳 STEP 3: Add Expenses (for User ID: 1)

### Expense 1
- **User ID**: 1
- **Category ID**: 1 (Food)
- **Amount**: 500.00
- **Description**: Lunch at restaurant
- **Date**: 2026-03-01

### Expense 2
- **User ID**: 1
- **Category ID**: 1 (Food)
- **Amount**: 1200.00
- **Description**: Grocery shopping
- **Date**: 2026-03-02

### Expense 3
- **User ID**: 1
- **Category ID**: 2 (Travel)
- **Amount**: 2500.00
- **Description**: Flight ticket to Mumbai
- **Date**: 2026-03-03

### Expense 4
- **User ID**: 1
- **Category ID**: 2 (Travel)
- **Amount**: 150.00
- **Description**: Uber ride
- **Date**: 2026-03-04

### Expense 5
- **User ID**: 1
- **Category ID**: 3 (Shopping)
- **Amount**: 3500.00
- **Description**: New shoes
- **Date**: 2026-03-05

### Expense 6
- **User ID**: 1
- **Category ID**: 3 (Shopping)
- **Amount**: 2000.00
- **Description**: Clothing
- **Date**: 2026-03-06

### Expense 7
- **User ID**: 1
- **Category ID**: 4 (Entertainment)
- **Amount**: 800.00
- **Description**: Movie tickets
- **Date**: 2026-03-07

### Expense 8
- **User ID**: 1
- **Category ID**: 5 (Utilities)
- **Amount**: 1500.00
- **Description**: Electricity bill
- **Date**: 2026-03-08

### Expense 9
- **User ID**: 1
- **Category ID**: 5 (Utilities)
- **Amount**: 900.00
- **Description**: Internet bill
- **Date**: 2026-03-09

### Expense 10
- **User ID**: 1
- **Category ID**: 6 (Healthcare)
- **Amount**: 2500.00
- **Description**: Doctor consultation
- **Date**: 2026-03-10

---

## 📊 STEP 4: Calculate Monthly Budget

### Monthly Analysis for March 2026
- **User ID**: 1
- **Month**: 3
- **Year**: 2026
- **Action**: Click "Get Analysis"

### Expected Result:
```
Total Expenses: ₹16,050.00

Breakdown by Category:
- Food: ₹1,700.00 (2 expenses)
- Travel: ₹2,650.00 (2 expenses)
- Shopping: ₹5,500.00 (2 expenses)
- Entertainment: ₹800.00 (1 expense)
- Utilities: ₹2,400.00 (2 expenses)
- Healthcare: ₹2,500.00 (1 expense)
```

---

## 🎯 Quick Test Scenario

### Scenario: Personal Monthly Budget Tracking

1. **Create User**: john_doe (ID: 1)
2. **Create 3 Categories**:
   - Food (ID: 1)
   - Transport (ID: 2)
   - Entertainment (ID: 3)

3. **Add 5 Expenses**:
   - ₹500 - Breakfast (Food, 2026-03-01)
   - ₹200 - Bus fare (Transport, 2026-03-02)
   - ₹800 - Dinner (Food, 2026-03-03)
   - ₹300 - Movie (Entertainment, 2026-03-04)
   - ₹150 - Auto (Transport, 2026-03-05)

4. **Calculate Budget**:
   - Month: 3, Year: 2026
   - **Total**: ₹1,950.00

---

## 💡 Additional Test Cases

### Test Case 1: Multiple Users
- Create 3 users
- Each user creates their own categories
- Each user adds their own expenses
- Verify data is separate for each user

### Test Case 2: Different Months
- Add expenses for January (month: 1)
- Add expenses for February (month: 2)
- Add expenses for March (month: 3)
- Calculate analysis for each month separately

### Test Case 3: Bulk Import
Use the bulk import endpoint:
```
POST http://localhost:8080/api/expenses/bulk
```
With the JSON from `sample-data/3-expenses.json`

---

## 📋 Summary of IDs

After creating all sample data:

| Entity | ID | Name/Description |
|--------|----|--------------------|
| User 1 | 1 | john_doe |
| User 2 | 2 | alice_smith |
| User 3 | 3 | bob_wilson |
| Category 1 | 1 | Food |
| Category 2 | 2 | Travel |
| Category 3 | 3 | Shopping |
| Category 4 | 4 | Entertainment |
| Category 5 | 5 | Utilities |
| Category 6 | 6 | Healthcare |
| Expenses | 1-10 | Various expenses |

**Total March 2026 Expenses for User 1: ₹16,050.00**
