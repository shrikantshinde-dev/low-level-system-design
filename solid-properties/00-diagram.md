# Document Editor — SOLID Architecture Diagram

This diagram shows how the Document Editor design maps to SOLID principles.

```mermaid
flowchart TB
    subgraph Client["Client"]
        Main["Main"]
    end

    subgraph EditorLayer["Document Editor"]
        DE["DocumentEditor"]
    end

    subgraph DocumentLayer["Document model — SRP"]
        Doc["Document"]
        DocElemIface["«interface» DocumentElement"]
        Text["TextElement"]
        Image["ImageElement"]
        Table["TableElement"]
        Video["VideoElement"]
        NewLine["NewLineElement"]
        Space["SpaceElement"]
    end

    subgraph Persistence["Persistence — DIP + OCP"]
        SaverIface["«interface» DocumentSaver"]
        File["SaveToFile"]
        Console["SaveToConsole"]
    end

    Main --> DE
    DE --> Doc
    DE --> SaverIface
    Doc --> DocElemIface
    Text -.->|implements| DocElemIface
    Image -.->|implements| DocElemIface
    Table -.->|implements| DocElemIface
    Video -.->|implements| DocElemIface
    NewLine -.->|implements| DocElemIface
    Space -.->|implements| DocElemIface
    File -.->|implements| SaverIface
    Console -.->|implements| SaverIface
```

## How to read this

| Layer | Responsibility |
| --- | --- |
| `Main` | Wires objects and drives the demo |
| `DocumentEditor` | Coordinates add / render / save |
| `Document` + `DocumentElement` | Holds and renders content only |
| `DocumentSaver` | Saves content (file, console, …) |

## SOLID at a glance

```mermaid
flowchart LR
    S["S — SRP<br/>Document vs Editor vs Saver"]
    O["O — OCP<br/>New elements / savers without editing core"]
    L["L — LSP<br/>Any DocumentElement / DocumentSaver works"]
    I["I — ISP<br/>Small interfaces: render() / save()"]
    D["D — DIP<br/>Editor depends on DocumentSaver abstraction"]
```

See the five principle files in this folder for how each maps to the code.
