
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// 1. Common interface
interface DocumentElement {
    String render();
}

// 2. Document element implementations

class TextElement implements DocumentElement {
    private final String text;

    public TextElement(String text) {
        this.text = text;
    }

    @Override
    public String render() {
        return text;
    }
}

class ImageElement implements DocumentElement {
    private final String image;

    public ImageElement(String image) {
        this.image = image;
    }

    @Override
    public String render() {
        return "<image>" + image + "</image>";
    }
}

class TableElement implements DocumentElement {
    private final String table;

    public TableElement(String table) {
        this.table = table;
    }

    @Override
    public String render() {
        return "<table>" + table + "</table>";
    }
}

class VideoElement implements DocumentElement {
    private final String video;

    public VideoElement(String video) {
        this.video = video;
    }

    @Override
    public String render() {
        return "<video>" + video + "</video>";
    }
}

class NewLineElement implements DocumentElement {
    @Override
    public String render() {
        return "\n";
    }
}

class SpaceElement implements DocumentElement {
    @Override
    public String render() {
        return " ";
    }
}

// 3. Document class
class Document {
    private final List<DocumentElement> documentElements =
        new ArrayList<>();

    public void addElement(DocumentElement element) {
        documentElements.add(element);
    }

    public String render() {
        StringBuilder result = new StringBuilder();

        for (DocumentElement element : documentElements) {
            result.append(element.render());
        }

        return result.toString();
    }
}

// 4. Saving abstraction
interface DocumentSaver {
    void save(String document);
}

class SaveToFile implements DocumentSaver {
    private final String filename;

    public SaveToFile(String filename) {
        this.filename = filename;
    }

    @Override
    public void save(String document) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(document);
        } catch (IOException e) {
            System.out.println(
                "Error saving document: " + e.getMessage()
            );
        }
    }
}

class SaveToConsole implements DocumentSaver {
    @Override
    public void save(String document) {
        System.out.println(document);
    }
}

// 5. Document Editor
class DocumentEditor {
    private final Document document;
    private final DocumentSaver documentSaver;

    public DocumentEditor(
        Document document,
        DocumentSaver documentSaver
    ) {
        this.document = document;
        this.documentSaver = documentSaver;
    }

    // Generic method
    public void addElement(DocumentElement element) {
        document.addElement(element);
    }

    public String renderDocument() {
        return document.render();
    }

    public void saveDocument() {
        documentSaver.save(renderDocument());
    }
}

// 6. Main class
public class Main {
    public static void main(String[] args) {

        Document document = new Document();

        DocumentSaver saver =
            new SaveToFile("document.txt");

        // Alternatively:
        // DocumentSaver saver = new SaveToConsole();

        DocumentEditor editor =
            new DocumentEditor(document, saver);

        editor.addElement(new TextElement("Hello, World!"));
        editor.addElement(new NewLineElement());

        editor.addElement(new ImageElement("image.jpg"));
        editor.addElement(new NewLineElement());

        editor.addElement(new TableElement("table.csv"));
        editor.addElement(new NewLineElement());

        editor.addElement(new VideoElement("video.mp4"));
        editor.addElement(new NewLineElement());

        editor.addElement(new SpaceElement());

        System.out.println(editor.renderDocument());

        editor.saveDocument();
    }
}
