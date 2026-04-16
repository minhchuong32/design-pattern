# 🧩 Java Design Patterns – GoF & UML Demos
<p align="left">
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License: MIT">
  <img src="https://img.shields.io/badge/JDK-8%2B-blue.svg" alt="JDK Version">
  <img src="https://img.shields.io/badge/Focus-Software%20Architecture-green.svg" alt="Focus">
</p>
A collection of clean, minimal Java examples illustrating **Gang of Four (GoF) design patterns** and **UML relationships**. Each example is intentionally kept simple — ideal for studying, teaching, or quickly comparing patterns side by side.

---

## 📁 Contents

| Folder / File              | Pattern / Topic                                                                | Entry Point                  |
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

> Each folder includes an `image.png` with the corresponding UML class diagram.

---

## ✅ Requirements

- **Java Development Kit (JDK) 8** or newer
- A terminal or any IDE that can compile and run Java source files (e.g., IntelliJ IDEA, Eclipse, VS Code)

---

## 🚀 Getting Started

All demos are compiled from the project root (`design-pattern/`). Compiled `.class` files are placed into an `out/` directory to keep things tidy.

### Compile & Run — `UMLRelationshipDemo`

```powershell
mkdir out
javac -d out UMLRelationshipDemo.java
java -cp out UMLRelationshipDemo
```

### Compile & Run — Package-based demos

For patterns inside a subfolder, compile the source file and run using the fully qualified class name:

```powershell
javac -d out AbstractFactory/Main.java
java -cp out AbstractFactory.Main
```

### More Examples

```powershell
# Adapter
javac -d out Adapter/Main.java
java -cp out Adapter.Main

# Builder
javac -d out Builder/BuilderPatternDemo.java
java -cp out Builder.BuilderPatternDemo

# Command
javac -d out Command/Client.java
java -cp out Command.Client
```

The same two-step pattern applies to all remaining folders:
1. `javac -d out <Folder>/<MainFile>.java`
2. `java -cp out <Folder>.<MainClass>`

---

## 📝 Notes

- The folder `TemplateMothod/` preserves its original spelling to match the package name declared in the source code. Renaming it would break compilation.
- All demos print plain text to the console. The focus is on **illustrating pattern structure and intent**, not on production-ready implementations.
- This project is meant as a **learning reference** — feel free to fork, extend, or adapt any example for your own use.

---

## 🤝 Contributing

Contributions are welcome! If you'd like to add a new pattern demo, fix a bug, or improve an existing example:

1. Fork this repository
2. Create a new branch (`git checkout -b feature/your-pattern`)
3. Commit your changes (`git commit -m 'Add: YourPattern demo'`)
4. Push to your branch and open a Pull Request

Please keep new examples consistent with the existing style: simple, focused, and accompanied by a UML diagram (`image.png`).

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
