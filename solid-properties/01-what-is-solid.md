# What are SOLID Properties?

**SOLID** is a set of five design principles for writing maintainable object-oriented code. They help keep classes focused, easy to extend, and loosely coupled.

| Letter | Principle | Short meaning |
| --- | --- | --- |
| **S** | Single Responsibility Principle | One class → one reason to change |
| **O** | Open/Closed Principle | Open for extension, closed for modification |
| **L** | Liskov Substitution Principle | Subtypes must be usable wherever the base type is expected |
| **I** | Interface Segregation Principle | Prefer small, specific interfaces over large ones |
| **D** | Dependency Inversion Principle | Depend on abstractions, not concrete classes |

## Why SOLID matters

Without SOLID, code often becomes a “god class” that mixes UI, business logic, and persistence. Changes become risky: fixing save logic can break rendering, and adding a new feature means editing many existing classes.

With SOLID:

- New features are usually **new classes**, not edits to old ones
- Tests and replacements (e.g. save to console vs file) are easier
- Each class has a clear job

## In this project

We apply SOLID to a **Document Editor** that:

1. Adds elements (text, image, table, video, newline, space)
2. Renders the document
3. Saves it (file or console)

Folder guide:

1. [`00-diagram.md`](00-diagram.md) — architecture diagram  
2. [`01-what-is-solid.md`](01-what-is-solid.md) — this file  
3. [`Main.java`](Main.java) — full working code  
4. Principle walkthroughs:  
   - [`S-single-responsibility.md`](S-single-responsibility.md)  
   - [`O-open-closed.md`](O-open-closed.md)  
   - [`L-liskov-substitution.md`](L-liskov-substitution.md)  
   - [`I-interface-segregation.md`](I-interface-segregation.md)  
   - [`D-dependency-inversion.md`](D-dependency-inversion.md)
