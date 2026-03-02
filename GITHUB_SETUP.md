# Push FinTrack Project to GitHub

## Step 1: Configure Git with Your GitHub Credentials

Open PowerShell or Command Prompt in this folder and run:

```bash
git config user.name "YOUR_GITHUB_USERNAME"
git config user.email "YOUR_GITHUB_EMAIL"
```

Replace `YOUR_GITHUB_USERNAME` and `YOUR_GITHUB_EMAIL` with your actual GitHub credentials.

## Step 2: Add All Files to Git

```bash
git add .
```

## Step 3: Commit the Files

```bash
git commit -m "Initial commit: FinTrack Personal Expense Management System"
```

## Step 4: Create a New Repository on GitHub

1. Go to https://github.com
2. Click the "+" icon in the top right
3. Click "New repository"
4. Repository name: `fintrack-expense-manager` (or any name you prefer)
5. Description: "Personal Expense & Budget Management System built with Spring Boot and MySQL"
6. Choose "Public" or "Private"
7. **DO NOT** initialize with README, .gitignore, or license (we already have these)
8. Click "Create repository"

## Step 5: Link Your Local Repository to GitHub

After creating the repository on GitHub, you'll see a page with commands. Use these:

```bash
git remote add origin https://github.com/YOUR_USERNAME/fintrack-expense-manager.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your actual GitHub username.

## Step 6: Enter Your Credentials

When prompted:
- **Username**: Your GitHub username
- **Password**: Use a Personal Access Token (NOT your GitHub password)

### How to Create a Personal Access Token:

1. Go to GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Click "Generate new token (classic)"
3. Give it a name: "FinTrack Project"
4. Select scopes: Check "repo" (full control of private repositories)
5. Click "Generate token"
6. **COPY THE TOKEN** (you won't see it again!)
7. Use this token as your password when pushing to GitHub

## Alternative: Using GitHub CLI (Easier)

If you have GitHub CLI installed:

```bash
gh auth login
gh repo create fintrack-expense-manager --public --source=. --remote=origin --push
```

## Verify Your Upload

After pushing, go to:
```
https://github.com/YOUR_USERNAME/fintrack-expense-manager
```

You should see all your project files!

## Important Notes

- Your MySQL password is NOT included in the repository (it's in .gitignore)
- The `application.properties.template` file is included as a reference
- Anyone cloning your repo will need to create their own `application.properties` file

## Future Updates

To push future changes:

```bash
git add .
git commit -m "Description of changes"
git push
```
