# Java OOP Uni Projects

A collection of Java programs developed as part of university coursework, focusing on object-oriented programming, class design, and basic algorithms.

---

## Projects

### 1. Name Change System (`Task1_ChangeName.java`)

A console-based application that manages name change records for multiple persons, enforcing a 3-year waiting period between name changes.

**Features:**
- Stores data for 3 persons, each with a first name, last name, and name change date
- Validates that at least 3 years have passed before allowing a name change
- Displays updated information for all persons
- Menu-driven input loop (enter 1–3 to edit a person, 4 to view all, 0 to exit)

**Classes:**
- `Task1_ChangeName` — main class with program logic and menu handling
- `Person` — stores first name, last name, and name change date
- `Date` — stores day, month, and year

**How to run:**
```
javac Task1_ChangeName.java
java Task1_ChangeName
```

**Example interaction:**
```
Which person's data would you like to edit?
> 1
Enter new first name: John
Enter new last name: Doe
Enter date from when change is valid:
new day: 5
new month: 3
new year: 2023
Change successful!
```

---

### 2. Text Analyser (`Task6.java`)

A console-based program that analyses a user-entered sentence and returns detailed character and word statistics.

**Features:**
- Counts total characters (with and without spaces)
- Counts vowels and consonants separately
- Counts total words and sentences
- Identifies the longest word in the input

**How to run:**
```
javac Task6.java
java Task6
```

**Example interaction:**
```
Enter a sentence:
Hello world. How are you?

Total characters with spaces: 25
Total characters without spaces: 20
Total vowels: 8
Total consonants: 10
Total words: 5
Total sentences: 2
Longest word: Hello
```

---

## Technologies Used

- **Language:** Java
- **IDE:** IntelliJ IDEA
- **Concepts:** OOP, classes, Scanner input, loops, conditionals, StringBuilder

---

## Author
**Hemant Bheekarry**

Developed as part of university programming assignments.
