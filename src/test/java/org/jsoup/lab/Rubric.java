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
}
