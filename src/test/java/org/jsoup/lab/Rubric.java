package org.jsoup.lab;
import org.jsoup.Jsoup;
import org.jsoup.integration.ParseTest;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Rubric {

    @Test
    void returnCorrectHeadingLevel() {
        assertEquals(1, new Element("h1").headingLevel());
        assertEquals(2, new Element("h2").headingLevel());
        assertEquals(3, new Element("h3").headingLevel());
        assertEquals(4, new Element("h4").headingLevel());
        assertEquals(5, new Element("h5").headingLevel());
        assertEquals(6, new Element("h6").headingLevel());
        assertEquals(0, new Element("p").headingLevel());
    }

    @Test
    void returnDocumentOutline() {
        Document doc = Jsoup.parse("<h1>Title</h1><p>Not a heading</p><h2>Section</h2><h3>Subsection</h3>" +
            "<h4>Deep</h4><h5>Deeper</h5><h6>Deepest</h6><h2>Next section</h2><h1>Second title</h1>");

        assertEquals("Title\n  Section\n    Subsection\n      Deep\n        Deeper\n          Deepest\n  Next section\nSecond title", doc.outline());
        assertEquals("", Jsoup.parse("<p>No headings</p>").outline());
        assertEquals("Title with spaces\n  Section text", Jsoup.parse("<h1>  Title <em> with   spaces </em> </h1>" +
            "<h2>  Section <b> text </b> </h2>").outline());
    }
}
