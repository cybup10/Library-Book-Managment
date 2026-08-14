# Departmental Library Management System

A simple console-based Library Management System written in Java. It lets a department manage a small book catalog — adding books, issuing them to students, and processing returns — all through a menu-driven terminal interface.

## Features

- **Preloaded catalog** — Starts up with 5 sample books already in the system (Introduction to Java, Data Structures in C, Database Management Systems, Operating System Concepts, Computer Networks).
- **Add Book** — Add new titles to the catalog at runtime.
- **Issue Book** — Mark a book as issued and record which student it was issued to.
- **Return Book** — Mark an issued book as returned and clear the borrower record.
- **Status listing** — Every issue/return action shows the current list of books with their availability status.

## How It Works

The system uses three parallel arrays (fixed size of 100) to track book data:

| Array | Purpose |
|---|---|
| `bookName[]` | Title of each book |
| `isIssued[]` | Whether the book is currently checked out |
| `issuedTo[]` | Name of the student holding the book (if issued) |

A `count` variable tracks how many books are currently in the catalog, and also acts as the next free index when adding a book.

## Menu Options

```
--- DEPARTMENTAL LIBRARY MANAGEMENT ---
1. Add Book
2. Issue Book
3. Return Book
4. Exit
```

1. **Add Book** — Prompts for a book name and appends it to the catalog.
2. **Issue Book** — Displays the catalog, prompts for a book number, and (if available) prompts for a student name to issue it to.
3. **Return Book** — Displays the catalog, prompts for a book number, and marks it as returned if it was issued.
4. **Exit** — Ends the program.

## Requirements

- Java Development Kit (JDK) 8 or later

## Compiling and Running

```bash
javac Library.java
java Library
```

## Example Session

```
Preloaded 5 books into library.

--- DEPARTMENTAL LIBRARY MANAGEMENT ---
1. Add Book
2. Issue Book
3. Return Book
4. Exit
Enter your choice: 2

Books:
1. Introduction to Java - Available
2. Data Structures in C - Available
3. Database Management Systems - Available
4. Operating System Concepts - Available
5. Computer Networks - Available
Enter book number to issue: 1
Enter student name: Trueone
Book issued to Trueone.
```

## Known Limitations

- **Fixed capacity** — The book arrays are hardcoded to size 100 (`new String[100]`). Adding more than 100 books will throw an `ArrayIndexOutOfBoundsException`. Consider switching to `ArrayList` for dynamic sizing.
- **No persistence** — All data is stored in memory only; the catalog resets every time the program restarts. There's no file, database, or serialization layer.
- **No input validation on numeric entries** — `sc.nextInt()` will throw an `InputMismatchException` if a non-numeric value is entered at a menu or book-number prompt.
- **No duplicate-book checking** — The same title can be added multiple times with no warning.
- **No delete-book functionality** — Books can be added and issued/returned, but not removed from the catalog.
- **Single-file design** — Everything lives in one `Library` class; there's no separation between data model, business logic, and I/O (no `Book` class, no service/repository layers).

## Suggested Improvements

- Replace fixed-size arrays with a `List<Book>` and a proper `Book` class (fields: name, issued status, borrower).
- Add file-based or database persistence so data survives restarts.
- Wrap numeric input parsing in try/catch to handle invalid entries gracefully.
- Add a "Delete Book" and "Search Book" menu option.
- Add due dates / fine calculation for overdue returns.

## Project Structure

```
Library.java   # Single-file implementation containing main(), menu logic, and all book operations
```

## License

No license specified — add one (e.g., MIT) if you intend to share or open-source this project.
