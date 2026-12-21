// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lbf {
    public static final String kTK = hip.igT + "xml-files/gamelogicinfo/" + "watervesselinfolist.xml";
    public static final hhc ly = kdd.ly;
    private cuj bB = new cuj();

    public void cjQ() {
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFXML", ly);
        document.appendChild(element);
        Iterator iterator = hsj.bwA().keySet().iterator();
        ijq ijq2 = null;
        while (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            ijq2 = (ijq)hsj.bwA().get(n2);
            element.appendChild(this.a(document, ijq2));
        }
        gbw.b(document, new jtz(kTK));
    }

    private Element a(Document document, ijq ijq2) {
        assert (false) : "NOT SUPPORTED ANYMORE!";
        return null;
    }
}

