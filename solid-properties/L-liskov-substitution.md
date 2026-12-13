# L — Liskov Substitution Principle

## Principle

Objects of a subtype must be **substitutable** for their base type without breaking the program’s correctness. Callers that depend on the interface should not need to know which concrete class they got.

## How our code follows it

### Any `DocumentElement` can replace another

`Document` only calls `render()` on the interface. Every implementation returns a `String` and has no surprising side effects that break rendering:

```java
public String render() {
    StringBuilder result = new StringBuilder();
    for (DocumentElement element : documentElements) {
        result.append(element.render()); // works for Text, Image, Video, ...
    }
    return result.toString();
}
```

You can pass `TextElement`, `ImageElement`, `TableElement`, `VideoElement`, `NewLineElement`, or `SpaceElement` anywhere a `DocumentElement` is expected — including `editor.addElement(...)`.

### Any `DocumentSaver` can replace another

`DocumentEditor` only calls `save(String)`. Both `SaveToFile` and `SaveToConsole` honor that contract:

```java
public void saveDocument() {
    documentSaver.save(renderDocument());
}
```

Substituting `SaveToConsole` for `SaveToFile` does not force changes inside `DocumentEditor`. That is LSP.
