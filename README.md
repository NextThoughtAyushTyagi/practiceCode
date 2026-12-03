# javaCodePractice

Spring Boot 3.5 + Java 21 + Gradle 8.14 project for interview coding practice.

`gradle.properties` pins Gradle to `/opt/jdk-21.0.10`, so it works even if your shell is on Java 8 (`source ~/java8.sh`).

## Layout

```
src/main/java/com/practice/
├── JavaCodePracticeApplication.java   Spring Boot entry point
├── PracticeController.java            Sample REST endpoints
├── playground/Playground.java         Scratch pad: write anything in main()
├── problems/                          One class per problem, each with its own main()
│   ├── arrays/  strings/  linkedlist/  trees/  dp/
└── util/
    ├── ListNode.java   ListNode.of(1,2,3), prints "1 -> 2 -> 3"
    ├── TreeNode.java   TreeNode.of(3,9,20,null,null,15,7), prints level order
    └── Printer.java    print(any array), check(name, expected, actual), time(...)
src/test/java/...                      JUnit 5 + AssertJ tests (see TwoSumTest)
```

## Adding a problem

1. Create `src/main/java/com/practice/problems/<topic>/MyProblem.java` with the solution and a `main()`.
2. Use `Printer.check("case", expected, actual)` in `main()` for quick PASS/FAIL output.
3. Optionally add a JUnit test under `src/test/java/...` (copy `TwoSumTest`).

## Run

| What | Command |
|---|---|
| Playground | `./gradlew runMain -q` |
| Any class with main() | `./gradlew runMain -q -Pmain=com.practice.problems.arrays.TwoSum` |
| All tests | `./gradlew test` |
| One test class | `./gradlew test --tests TwoSumTest` |
| Spring Boot app | `./gradlew bootRun`, then open http://localhost:8080/two-sum?nums=2,7,11,15&target=9 |

## Debug

**From the IDE (easiest):** open the folder as a Gradle project, set a breakpoint, then click the debug icon next to `main()` or a test method.
- IntelliJ: use a 2023.3+ version (it has to support Java 21). The 2019 build in `/opt` is too old.
- VS Code: install "Extension Pack for Java". `.vscode/launch.json` includes "Run/Debug current file".

**From the terminal + attach a debugger on port 5005:**
```
./gradlew runMain -Pmain=com.practice.problems.arrays.TwoSum -Pdebug   # waits for debugger
./gradlew bootRun --debug-jvm                                          # Spring app
./gradlew test --tests TwoSumTest --debug-jvm                          # a test
```
Then attach with IntelliJ's "Remote JVM Debug" (localhost:5005) or VS Code's "Attach to Gradle (port 5005)".
# practiceCode
