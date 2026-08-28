# OOP Week 3 — Category C Assignment (5 of 15 problems)

Java solutions to five problems from the CodInClub / BridgeLab Category C
assignment, one from Level 1 and two each from Level 2 and Level 3, chosen
to cover the full spread of control-flow concepts in the problem set.

| # | File | Level | Problem | Concepts |
|---|------|-------|---------|----------|
| 1 | `src/P1_DayNameFromNumber.java` | 1 | Day Name From Number | `switch`, `case`, `break`, `default` |
| 2 | `src/P2_GradeClassifier.java` | 2 | Grade Classifier With Logical Operators | `&&`, `if / else if / else` |
| 3 | `src/P3_SkipMultiplesUsingContinue.java` | 2 | Skip Multiples Printer Using Continue | `for`, `%`, `continue` |
| 4 | `src/P4_NumberPyramidPattern.java` | 3 | Number Pyramid Pattern Printer | nested `for` loops |
| 5 | `src/P5_GuessTheNumberGame.java` | 3 | Guess the Number Game | `while`, `if / else if / else`, `break`, boolean flags |

## How to compile and run

Each file is standalone with its own `main` method.

```bash
cd src
javac *.java

java P1_DayNameFromNumber
java P2_GradeClassifier
java P3_SkipMultiplesUsingContinue
java P4_NumberPyramidPattern
java P5_GuessTheNumberGame
```

P1, P2, and P4 read input from the console (via `Scanner`). P3 has no
input. P5 runs the two sample test cases from the assignment sheet
directly, since its method signature takes a pre-built `guesses` array.

All five have been compiled and verified against the sample input/output
given in the assignment sheet.
