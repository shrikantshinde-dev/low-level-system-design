# SOLID Properties — Document Editor

Low-level design example applying **SOLID** to a document editor (add elements → render → save).

## Contents

| # | File | Purpose |
| --- | --- | --- |
| 1 | [`00-diagram.md`](00-diagram.md) | Architecture diagrams |
| 2 | [`01-what-is-solid.md`](01-what-is-solid.md) | What SOLID means |
| 3 | [`Main.java`](Main.java) | Working code |
| 4 | [`S-single-responsibility.md`](S-single-responsibility.md) | How code follows **S** |
| 5 | [`O-open-closed.md`](O-open-closed.md) | How code follows **O** |
| 6 | [`L-liskov-substitution.md`](L-liskov-substitution.md) | How code follows **L** |
| 7 | [`I-interface-segregation.md`](I-interface-segregation.md) | How code follows **I** |
| 8 | [`D-dependency-inversion.md`](D-dependency-inversion.md) | How code follows **D** |

## Run

```bash
javac Main.java && java Main
```

Output is printed to the console and saved to `document.txt` in the same folder.
