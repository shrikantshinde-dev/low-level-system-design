# O — Open/Closed Principle

## Principle

Software entities should be **open for extension** and **closed for modification**. You add behavior with new code, not by rewriting existing stable classes.

## How our code follows it

### Extending document content

All elements implement `DocumentElement`. Adding video did **not** require changing `Document` or `DocumentEditor` core logic:

```java
class VideoElement implements DocumentElement {
    @Override
    public String render() {
        return "<video>" + video + "</video>";
    }
}

// Client extends usage without changing Document internals
editor.addElement(new VideoElement("video.mp4"));
```

`Document.render()` already loops over `DocumentElement` — no `if (type == VIDEO)` switch to update.

### Extending save targets

New save destinations implement `DocumentSaver` without editing `DocumentEditor`:

```java
class SaveToConsole implements DocumentSaver {
    public void save(String document) {
        System.out.println(document);
    }
}
```

Swap in `Main`:

```java
DocumentSaver saver = new SaveToFile("document.txt");
// or
DocumentSaver saver = new SaveToConsole();
```

`DocumentEditor` stays closed; new savers / elements are open extensions.
