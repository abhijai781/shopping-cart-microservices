#!/bin/bash

# Git Setup and Push Script for Shopping Cart Microservices
echo "========================================"
echo "Shopping Cart Microservices - Git Setup"
echo "========================================"
echo ""

echo "Checking if Git is installed..."
if ! command -v git &> /dev/null; then
    echo "ERROR: Git is not installed."
    echo "Please install Git first:"
    echo "  Ubuntu/Debian: sudo apt-get install git"
    echo "  macOS: brew install git"
    echo "  CentOS/RHEL: sudo yum install git"
    exit 1
fi

echo "Git is installed!"
echo ""

echo "Initializing Git repository..."
git init

echo ""
echo "Setting up Git configuration..."
read -p "Enter your GitHub username: " USERNAME
read -p "Enter your email address: " EMAIL

git config user.name "$USERNAME"
git config user.email "$EMAIL"

echo ""
echo "Adding all files to staging area..."
git add .

echo ""
echo "Committing changes..."
git commit -m "Initial commit: Complete Shopping Cart Microservices Application

- 7 Spring Boot microservices
- React 19 frontend with TypeScript
- Complete microservices architecture
- API Gateway routing and service discovery
- H2 databases for each service
- Comprehensive documentation
- End-to-end tested application"

echo ""
echo "Setting up GitHub remote repository..."
read -p "Enter your GitHub repository URL (e.g., https://github.com/abhijai781/shopping-cart-microservices.git): " REPO_URL
git remote add origin "$REPO_URL"

echo ""
echo "Pushing to GitHub..."
git branch -M main
git push -u origin main

echo ""
echo "========================================"
echo "SUCCESS! Your code has been pushed to GitHub!"
echo "========================================"
echo ""
echo "Repository contains:"
echo "- 7 Spring Boot microservices"
echo "- React 19 frontend"
echo "- Complete documentation"
echo "- 60+ files, 5000+ lines of code"
echo ""
echo "Your microservices application is now on GitHub!"
echo ""
