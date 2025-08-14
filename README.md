# Library Management System

Welcome! This is a **console-based Library Management System** written in Java 17, developed as part of the Elevate Labs Java Developer Internship Task 3. The project helps practice OOP concepts, collections, input validation, and modern Java features like records and enhanced switch expressions.

## Features

- Add, view books and users with unique IDs
- Issue books to users and return them
- Track multiple books issued per user
- Display books and users information
- Input validation and user-friendly error messages
- Uses Java 17 features such as `record`, switch expressions, and `Optional`
- Runs continuously until the user opts to exit

## Getting Started

### Prerequisites

- Java 17 or later installed (tested on Java 17 and 18)
- Code editor such as **VS Code** or **IntelliJ IDEA Community Edition**
- Access to a Terminal or Command Prompt

### How to Compile & Run

1. Clone or download the repository, or copy all `.java` files (`Book.java`, `User.java`, `Library.java`, `Main.java`) into the same folder.
2. Open your Terminal or Command Prompt in that folder.
3. Compile the Java files with:
4. Run the application with:

   
> **Tip:** Ensure your current directory in the terminal matches the location of the Java files.

## Usage

- On running, a menu appears with options to show books/users, issue or return books, view issued books by a user, and exit.
- Enter the number corresponding to your choice.
- Follow prompts to provide user ID or book ID where required.
- The system validates inputs to prevent incorrect or duplicate operations.
- Issue multiple books to users and return them individually.
- Use the exit option to close the program safely.

## Code Structure

- `Book` — A Java 17 `record` representing book details plus mutable issued state.
- `User` — A Java 17 `record` representing user details.
- `Library` — Manages collections of books and users, handles issuing and returning books, and querying data.
- `Main` — Contains the CLI loop, handles user interaction and input.

### Modern Java Concepts Used

- Java Records for concise, immutable data representations
- Enhanced switch expressions for readable menu navigation
- Optionals to avoid null checks and handle absent data gracefully
- Collections (Map and Set) for efficient storage and retrieval
- Functional operations with streams for display and sorting (optional extension)

## What I Learned

- Applying core OOP principles using modern Java features
- Efficiently managing collections with generics and functional programming
- Building user-friendly console applications with validation and error handling
- Structuring code for maintainability and future extensibility

## Example Session

=== Library Menu ===
1. Show all Books
2. Show all Users
3. Issue Book
4. Return Book
5. Show User's Issued Books
0. Exit
Choice: 1

[1] The Alchemist by Paulo Coelho
[2] Java: The Complete Reference by Herbert Schildt
[3] Clean Code by Robert C. Martin

=== Library Menu ===
Choice: 2

User[101] Alice
User[102] Bob

=== Library Menu ===
Choice: 3
Enter User ID: 101
Enter Book ID: 2
Book issued!

=== Library Menu ===
Choice: 5
Enter User ID: 101
[2] Java: The Complete Reference by Herbert Schildt (Issued)

=== Library Menu ===
Choice: 3
Enter User ID: 101
Enter Book ID: 3
Book issued!

=== Library Menu ===
Choice: 5
Enter User ID: 101
[2] Java: The Complete Reference by Herbert Schildt (Issued)
[3] Clean Code by Robert C. Martin (Issued)

=== Library Menu ===
Choice: 4
Enter User ID: 101
Enter Book ID: 2
Book returned!

=== Library Menu ===
Choice: 5
Enter User ID: 101
[3] Clean Code by Robert C. Martin (Issued)

=== Library Menu ===
Choice: 0
Goodbye!


## FAQ / Common Errors

- **"No such user" or "No such book":** Check that entered IDs exist.
- **"Book is already issued":** Cannot issue the same book to two users at once.
- **Returning books not issued by user:** The system prevents this to maintain data integrity.
- **Invalid menu choice:** Program prompts you to enter a valid selection.

## Interview Prep Questions (Cheat Sheet)

- What is abstraction in OOP?
- Differences between interface and abstract class
- Polymorphism and method overriding examples
- "IS-A" vs "HAS-A" relationships in design
- Benefits of inheritance and encapsulation
- Java features like constructor chaining and the `super` keyword
- Use of Optionals and records in Java 17

## License

This is a learning-focused project. Feel free to adapt, enhance, or repurpose it in any way that suits your needs.
