# Design Pattern Demo

This folder contains a set of small Java examples that demonstrate UML relationships and common GoF design patterns. Each example is intentionally simple so it can be used for studying, teaching, or quick comparison between patterns.

## Contents

| Folder / File              | Pattern / Topic                                                                | Main entry point             |
| -------------------------- | ------------------------------------------------------------------------------ | ---------------------------- |
| `UMLRelationshipDemo.java` | Dependency, Association, Aggregation, Composition, Implementation, Inheritance | `UMLRelationshipDemo`        |
| `AbstractFactory/`         | Abstract Factory                                                               | `AbstractFactory.Main`       |
| `Adapter/`                 | Adapter                                                                        | `Adapter.Main`               |
| `Builder/`                 | Builder                                                                        | `Builder.BuilderPatternDemo` |
| `Command/`                 | Command                                                                        | `Command.Client`             |
| `Decorator/`               | Decorator                                                                      | `Decorator.Main`             |
| `Facade/`                  | Facade                                                                         | `Facade.Main`                |
| `FactoryMethod/`           | Factory Method                                                                 | `FactoryMethod.Main`         |
| `Observer/`                | Observer                                                                       | `Observer.Client`            |
| `Proxy/`                   | Proxy                                                                          | `Proxy.Main`                 |
| `Singleton/`               | Singleton                                                                      | `Singleton.Main`             |
| `State/`                   | State                                                                          | `State.Main`                 |
| `Strategy/`                | Strategy                                                                       | `Strategy.Main`              |
| `TemplateMothod/`          | Template Method                                                                | `TemplateMothod.Main`        |

Each folder also includes an `image.png` file that shows the corresponding UML diagram.

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal or IDE that can compile and run Java source files

## How to run

All demos can be compiled from the `design-pattern` root folder. A simple approach is to place compiled classes in an `out` directory.

### Windows PowerShell

```powershell
mkdir out
javac -d out UMLRelationshipDemo.java
java -cp out UMLRelationshipDemo
```

For a pattern inside a package folder, compile the source file and run the fully qualified class name.

```powershell
javac -d out AbstractFactory/Main.java
java -cp out AbstractFactory.Main
```

### Examples for other demos

```powershell
javac -d out Adapter/Main.java
java -cp out Adapter.Main

javac -d out Builder/BuilderPatternDemo.java
java -cp out Builder.BuilderPatternDemo

javac -d out Command/Client.java
java -cp out Command.Client
```

The same pattern applies to the remaining folders: compile the `.java` file inside the folder and run it by using the package name as part of the class name.

## Notes

- The folder name `TemplateMothod` is kept as-is because it matches the source code structure in this project.
- The examples print simple text to the console to highlight the role of each pattern rather than providing a production-ready implementation.
