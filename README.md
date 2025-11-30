# Library Management System

A comprehensive console-based library management system built in Java that allows you to manage books, members, and track book transactions.

## Features

### Book Management
- Add new books to the library
- Remove books from the library
- Search books by title or author
- Display all books or only available books
- Track book availability status

### Member Management
- Add new members to the library
- Remove members from the library
- Search members by name
- Display all members
- View books borrowed by a specific member

### Transaction Management
- Borrow books (link books to members)
- Return books (update availability status)
- Automatic tracking of which member borrowed which book

### Statistics
- View library statistics including:
  - Total books count
  - Available vs borrowed books
  - Total members
  - Active members (members with borrowed books)

## Files Structure

- `Book.java` - Represents a book with properties: id, title, author, ISBN, and availability status
- `Member.java` - Represents a library member with properties: id, name, email, and list of borrowed books
- `Library.java` - Core library management class that handles all operations
- `LibraryManagementSystem.java` - Main application class with console menu interface
- `index.java` - Simple entry point launcher

## How to Run

1. Compile all Java files:
   ```bash
   javac *.java
   ```

2. Run the application:
   ```bash
   java LibraryManagementSystem
   ```
   or
   ```bash
   java index
   ```

## Usage

The application provides a menu-driven interface:

1. **Book Management** - Add, remove, search, and display books
2. **Member Management** - Add, remove, search, and display members
3. **Transactions** - Borrow and return books
4. **Statistics** - View library statistics
5. **Exit** - Close the application

## Sample Data

The application comes pre-loaded with sample books and members to help you get started:
- 5 sample books (classic literature)
- 3 sample members

## Notes

- Books cannot be removed if they are currently borrowed
- Members cannot be removed if they have borrowed books
- Email addresses must be unique for members
- Book IDs and Member IDs are auto-generated

