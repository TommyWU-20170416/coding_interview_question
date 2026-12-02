# Repository Guidelines

## Project Structure

This repository collects Java coding interview solutions. `src/` contains top-level examples; `leetcode/` organizes LeetCode problems by topic and study list, such as `leetcode/blind75/array/`; `hackrank/` contains HackerRank exercises; and `pattern_learned/` groups algorithm-pattern practice. IntelliJ module files sit beside their modules. `out/` is generated output, not source.

## Build and Development

Open the root project in IntelliJ IDEA and use its configured JDK to run a solution class. There is no root Maven or Gradle build, so no standard project-wide build or test command is configured. For a standalone class with no package declaration, compile and run it with the JDK, for example:

```sh
javac src/WordBreak.java
java -cp src WordBreak
```

For packaged solutions, run from the appropriate module/source root and include the package path in the class name.

## Coding Style and Naming

Use four-space indentation, standard Java brace placement, `UpperCamelCase` class names, and `lowerCamelCase` methods and variables. Existing solution filenames often use descriptive problem names and numeric IDs, such as `MergeString_1768.java`; preserve the naming and directory conventions of the relevant topic. Keep changes focused on the solution being added or fixed.

## Testing

No repository-wide test framework or coverage threshold is configured. Some solution files include test cases or a `main` method. Run the changed class and check normal, boundary, and empty-input cases where relevant. Keep checks alongside the solution and follow nearby package conventions.

## Commits and Pull Requests

Recent commits use concise imperative summaries that name the problem and implementation, for example, “Add … class with … implementation and test cases.” Follow that style. A pull request should explain the problem and approach, list affected paths, and state how the change was run or verified. Include screenshots only for changes to documentation or tooling with a visual interface.

## Configuration

Use the existing IntelliJ and JDK setup. Do not commit compiled `.class` files or generated contents of `out/`. Keep credentials and machine-specific settings out of version control.
