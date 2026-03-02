# MySQL Setup Instructions for FinTrack

## Problem
The application cannot connect to MySQL because of incorrect credentials.

Error: `Access denied for user 'root'@'localhost' (using password: YES)`

## Solutions (Choose ONE)

### Solution 1: Use Correct Root Password ✅ EASIEST

1. Open MySQL Command Line Client or PowerShell
2. Test your connection:
   ```bash
   mysql -u root -p
   ```
3. Enter your password when prompted
4. If successful, update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=YOUR_ACTUAL_PASSWORD
   ```

### Solution 2: Create New User (RECOMMENDED) ✅

1. Open MySQL Workbench or MySQL Command Line Client
2. Login with root credentials
3. Run the SQL script `setup-mysql-user.sql`:
   ```bash
   mysql -u root -p < setup-mysql-user.sql
   ```
   OR copy and paste the contents into MySQL Workbench

4. Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=fintrack_user
   spring.datasource.password=fintrack123
   ```

### Solution 3: Reset Root Password

If you forgot your root password:

1. Stop MySQL service:
   ```powershell
   Stop-Service MySQL80
   ```

2. Start MySQL in safe mode (skip grant tables)
3. Reset password using MySQL documentation
4. This is more complex - use Solution 2 instead if possible

## After Fixing MySQL Credentials

1. Save the `application.properties` file
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## Verify MySQL is Running

Check if MySQL service is running:
```powershell
Get-Service -Name MySQL80
```

If not running, start it:
```powershell
Start-Service MySQL80
```
