// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class adn {
    public String aaa(Document document) {
        Element element = document.getDocumentElement();
        return element.getNodeName();
    }
}

