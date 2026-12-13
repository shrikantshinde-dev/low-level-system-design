# S — Single Responsibility Principle

## Principle

A class should have **only one reason to change**. Each class owns one job.

## How our code follows it

| Class | Single job |
| --- | --- |
| `TextElement`, `ImageElement`, … | Know how to render **one** kind of content |
| `Document` | Store elements and render the full document |
| `SaveToFile` / `SaveToConsole` | Persist (or print) a string |
| `DocumentEditor` | Coordinate: add elements, ask document to render, ask saver to save |
| `Main` | Wire objects and run the demo |

### Before (anti-pattern)

One class that adds content, renders, **and** writes files — any change (new element type, new save target, render format) touches the same class.

### After (our design)

```java
// Document only manages content + render
class Document {
    public void addElement(DocumentElement element) { ... }
    public String render() { ... }
}

// Saving is a separate responsibility
class SaveToFile implements DocumentSaver {
    public void save(String document) { ... }
}

// Editor orchestrates; it does not write files itself
class DocumentEditor {
    public void saveDocument() {
        documentSaver.save(renderDocument());
    }
}
```

If file I/O changes, only `SaveToFile` changes. If render rules change for images, only `ImageElement` changes. That is SRP.
