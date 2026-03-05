# How to Deploy to Render.com - Step by Step

## Step 1: Create GitHub Repository

1. Go to https://github.com and sign in
2. Click "+" icon → "New repository"
3. Repository name: `spring-boot-registration`
4. Make it "Public" (free)
5. Click "Create repository"

## Step 2: Push Your Code to GitHub

Open terminal in your project folder and run:

```bash
cd c:/Users/HP/Documents/SpringBoot/demo

# Initialize git (if not already)
git init

# Add all files
git add .

# Commit files
git commit -m "Initial commit - Spring Boot Registration App"

# Add your GitHub repository
git remote add origin https://github.com/wakeu146/spring-boot-registration.git

# Push to GitHub
git push -u origin main
```

Replace `YOUR_USERNAME` with your actual GitHub username.

## Step 3: Deploy on Render.com

1. Go to https://render.com and sign up with GitHub
2. Click "New" → "Web Service"
3. Find and select your `spring-boot-registration` repository
4. Configure:
   - Name: `registration-app`
   - Environment: `Java`
   - Build Command: `./mvnw clean package -DskipTests`
   - Start Command: `java -jar target/*.jar`
5. Click "Create Web Service"

## Step 4: Add MySQL Database

1. In Render dashboard, click "New" → "PostgreSQL" (or MySQL)
2. Name: `registration-db`
3. Click "Create Database"
4. Copy the "Internal Database URL"

## Step 5: Configure Environment Variables

1. Go to your web service on Render
2. Click "Environment"
3. Add these variables:
   - `DB_HOST` = (from database connection string)
   - `DB_PORT` = 3306
   - `DB_NAME` = registration_db
   - `DB_USER` = (from database connection string)
   - `DB_PASSWORD` = (from database connection string)

## Step 6: Access Your App

Once deployed, your app will be at:
`https://registration-app.onrender.com`

---

## Alternative: Run Locally First

To test locally before deploying:

1. Install MySQL and create database `registration_db`
2. Update `application.properties` with your MySQL credentials
3. Run: `mvnw.cmd spring-boot:run`
4. Open: http://localhost:8080

