# I — Interface Segregation Principle

## Principle

Clients should not be forced to depend on methods they **do not use**. Prefer small, focused interfaces over one fat interface.

## How our code follows it

We use two thin interfaces instead of one mega-API:

```java
interface DocumentElement {
    String render();
}

interface DocumentSaver {
    void save(String document);
}
```

### Why this matters here

- Content classes (`TextElement`, `ImageElement`, …) only need **render** — they should not implement save/file APIs.
- Savers only need **save** — they should not implement render or document-structure APIs.
- `DocumentEditor` depends only on what it calls: add via `Document`, render via `Document`, save via `DocumentSaver`.

### Anti-pattern we avoided

A single interface like:

```java
// BAD — fat interface
interface DocumentThing {
    String render();
    void save(String path);
    void addImage(String path);
    void print();
}
```

Then every implementor is forced to stub unused methods. Our segregated interfaces keep each implementor honest and small.
