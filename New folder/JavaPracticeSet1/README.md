# JavaPracticeSet1

A beginner-friendly Java project containing all 60 Basic Java Programming Practice Set 1 programs.

## Files

- `BasicPrograms.java` — Questions 1–10: input, output and operators
- `ConditionalPrograms.java` — Questions 11–20: if, if-else and else-if
- `SwitchPrograms.java` — Questions 21–25: switch statements
- `LoopPrograms.java` — Questions 26–35: loops
- `NumberPrograms.java` — Questions 36–45: number-based programs
- `PatternPrograms.java` — Questions 46–50: patterns
- `ArrayPrograms.java` — Questions 51–60: arrays

## Requirements

- JDK installed
- VS Code or another Java IDE
- Java compiler (`javac`) available in the terminal PATH

## Open and run in VS Code

1. Extract `JavaPracticeSet1.zip`.
2. Open the extracted `JavaPracticeSet1` folder in VS Code.
3. Open Terminal > New Terminal.
4. Compile all files:

   ```powershell
   javac *.java
   ```

5. Run the section you want. For example:

   ```powershell
   java BasicPrograms
   ```

Other classes:

```powershell
java ConditionalPrograms
java SwitchPrograms
java LoopPrograms
java NumberPrograms
java PatternPrograms
java ArrayPrograms
```

Each class displays a menu. Enter a question number to run that program. Enter `0` to exit the menu.

## Sample runs

### BasicPrograms — question 2

```text
Enter question number: 2
Enter two numbers: 12 8
Sum: 20
```

### ConditionalPrograms — question 6

```text
Enter question number: 6
Enter year: 2024
Leap year
```

### SwitchPrograms — question 2

```text
Enter question number: 2
Enter day number (1-7): 3
Wednesday
```

### LoopPrograms — question 4

```text
Enter question number: 4
Enter number: 5
5 x 1 = 5
...
5 x 10 = 50
```

### NumberPrograms — question 1

```text
Enter question number: 1
Enter number: 121
Palindrome
```

### PatternPrograms — question 1

```text
Enter question number: 1
*
**
***
****
*****
```

### ArrayPrograms — question 2

```text
Enter question number: 2
Enter array size: 5
Enter 5 elements:
2 4 6 8 10
Sum: 30
```

## Notes

- In the product-category bill program, example tax rates are used because the question does not specify rates: Electronics 18%, Clothing 5%, Grocery 2%.
- The calculator checks division by zero.
- Grade calculation validates marks from 0 to 100.
- The second-largest array program finds the second-largest distinct value.
- The array duplicate-removal program preserves the original order of first occurrences.
- These are console-based Java programs and do not require Spring Boot, Maven or MySQL.
