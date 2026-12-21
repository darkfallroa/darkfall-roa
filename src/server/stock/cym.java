// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class cym {
    private hhc bA = new hhc(0, 1, 0);
    private final String ehd = hip.igT + "xml-files/gamelogicinfo/" + "attachpoints.xml";
    protected krm ehe = new krm();

    public void i(Map map2) {
        Document document = this.ehe.ajB();
        Element element = document.createElement("SFAttachpointFile");
        document.appendChild(element);
        element.appendChild(this.ehe.a(document, this.bA));
        for (Map.Entry entry : map2.entrySet()) {
            String string = (String)entry.getKey();
            Element element2 = document.createElement("SFAttachPointSet");
            element.appendChild(element2);
            Element element3 = this.ehe.a(document, string, "DescriptionFilename");
            element2.appendChild(element3);
            Map map3 = (Map)entry.getValue();
            for (Map.Entry entry2 : map3.entrySet()) {
                String string2 = (String)entry2.getKey();
                dqc dqc2 = (dqc)entry2.getValue();
                Element element4 = document.createElement("SFAttachPoint");
                element2.appendChild(element4);
                element3 = this.ehe.a(document, dqc2.getName(), "SFAttachPointName");
                element4.appendChild(element3);
                element3 = this.ehe.a(document, dqc2.oo(), "SFFrameName");
                element4.appendChild(element3);
                element3 = this.ehe.a(document, dqc2.kD(), "SFTranslation");
                element4.appendChild(element3);
                element3 = this.ehe.a(document, dqc2.getRotation(), "SFRotation");
                element4.appendChild(element3);
                element3 = this.ehe.c(document, dqc2.ou(), "SFAttachPointType");
                element4.appendChild(element3);
            }
        }
        gbw.p(document, this.ehd);
    }
}

