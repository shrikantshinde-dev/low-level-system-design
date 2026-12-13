# D — Dependency Inversion Principle

## Principle

High-level modules should not depend on low-level modules. Both should depend on **abstractions**. Abstractions should not depend on details; details depend on abstractions.

## How our code follows it

### High-level module: `DocumentEditor`

It depends on the **abstraction** `DocumentSaver`, not on `SaveToFile` or `SaveToConsole`:

```java
class DocumentEditor {
    private final Document document;
    private final DocumentSaver documentSaver; // abstraction

    public DocumentEditor(Document document, DocumentSaver documentSaver) {
        this.document = document;
        this.documentSaver = documentSaver;
    }

    public void saveDocument() {
        documentSaver.save(renderDocument());
    }
}
```

### Low-level modules: `SaveToFile`, `SaveToConsole`

They implement the abstraction. Details (file I/O, `System.out`) live only there.

### Who wires the concrete type?

`Main` (composition root) chooses the concrete saver and injects it:

```java
DocumentSaver saver = new SaveToFile("document.txt");
DocumentEditor editor = new DocumentEditor(document, saver);
```

So:

- `DocumentEditor` (policy / high level) → depends on `DocumentSaver`
- `SaveToFile` (detail / low level) → depends on `DocumentSaver`

That is dependency inversion: both sides point at the interface, and the concrete dependency is injected from outside.
