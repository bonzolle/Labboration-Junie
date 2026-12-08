# Laboration: Med en AI-agent i jsoup

Namn:

## Del 1: Undersök

Svara kort och ange för varje svar var i koden du kontrollerade det (`ClassName.java:rad`).

1. Vad händer när man anropar `Jsoup.parse(String)`? Vilka klasser är inblandade?
   `Jsoup.parse(String)` använder `Parser.parseInput` för att skicka HTML-texten vidare (`Jsoup.java:77`, `Parser.java:77–92`). `TreeBuilder` skapar en `CharacterReader` och en `Tokeniser`; HTML-tokenen behandlas sedan av `HtmlTreeBuilder`, som bygger och returnerar ett `Document` (`TreeBuilder.java:43–57, 81–112`; `HtmlTreeBuilder.java`; `Document.java:26`).

2. Vilka klasser ärver från `Node`? Vilka är abstrakta, och vad är `LeafNode` till för?
   Direkt ärver `Element` och `LeafNode` från `Node`. `Document` och `FormElement` ärver från `Element`; `TextNode`, `DataNode`, `Comment`, `DocumentType`, `XmlDeclaration` och `ProcessingInstruction` ärver från `LeafNode`; `CDataNode` ärver från `TextNode`. `Node` och `LeafNode` är abstrakta. `LeafNode` är en gemensam basklass för noder utan barn och hanterar deras kompakt lagrade värde (`Node.java:26`; `Element.java:50`; `LeafNode.java:12`; respektive klassdeklarationer i `Document.java:26`, `FormElement.java:22`, `TextNode.java:12`, `DataNode.java:9`, `Comment.java:13`, `CDataNode.java:8`, `DocumentType.java:13`, `XmlDeclaration.java:12`, `ProcessingInstruction.java:16`).

3. Vad är `NodeVisitor`? Ge ett exempel på en klass i jsoup som implementerar det.
   `NodeVisitor` är ett gränssnitt för djupet-först-genomgång av DOM-trädet. Det har callback-metoder för när en nod först nås (`head`) och när dess barn har behandlats (`tail`) (`NodeVisitor.java:8–13, 27`). Exempel: den inre klassen `TextAccumulator` i `Element` implementerar gränssnittet (`Element.java:1558`).

**Klassdiagram:** Diagrammet nedan är skrivet i Mermaid. Jag jämförde arvslänkarna med klassdeklarationerna i koden; de stämmer överens. `Node` och `LeafNode` är abstrakta.

```mermaid
classDiagram
    class Node {
        <<abstract>>
    }
    class LeafNode {
        <<abstract>>
    }
    class NodeVisitor {
        <<interface>>
        +head(node: Node, depth: int)
        +tail(node: Node, depth: int)
    }
    class TextAccumulator

    Node <|-- Element
    Node <|-- LeafNode
    Element <|-- Document
    Element <|-- FormElement
    LeafNode <|-- TextNode
    LeafNode <|-- DataNode
    LeafNode <|-- Comment
    LeafNode <|-- DocumentType
    LeafNode <|-- XmlDeclaration
    LeafNode <|-- ProcessingInstruction
    TextNode <|-- CDataNode
    NodeVisitor <|.. TextAccumulator
    Element ..> TextAccumulator : creates in text()

    note for TextAccumulator "Private static inner class in Element"
```

## Del 2 och 3: Bygg och granska

Besvara följande för varje uppgift (1-4) du/ni hunnit med:

Uppgift 1: AI kunde sluföra uppgiften på första försöket.
- Testfallen är korrekta.
- Den följer resten av stilen i Jsoup
- Den följer SOLID egenskaperna där det behövs.
- Ingen krånglighet

Uppgift 2:


1. **Allmänt resultat**: Kunde agenten slutföra uppgiften? Behövdes det upprepade promptningar?
2. **Korrekthet**: Är testfallen skrivna av agenten korrekta och tillräckliga?
3. **Stil**: Följer koden samma stil som det övriga projektet (Javadoc, namngivning, etc)?
4. **Inkapsling och SOLID**: Är det rätt klass som har fått ansvaret? Har agenten gjort något publikt som borde vara privat?
5. **Övrig förbättringspotential**: Finns det t.ex. upprepad kod, eller kod som är krångligare än den behöver vara?

## Reflektion

1. Var var AI:n till mest nytta, och var gjorde den mest fel?
2. Hur visste du att koden var rätt? Vad betydde testerna för det?
3. Vad skulle du behöva kunna för att arbeta så här på ett jobb, som du inte kunde före kursen?
