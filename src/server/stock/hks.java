// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class hks {
    public String q(Document document) {
        Element element = document.getDocumentElement();
        return element.getNodeName();
    }
}

