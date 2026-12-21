// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class hvq {
    private cuj bB = new cuj();
    private dux Oz = hsj.bvH();

    public void e(List list, String string) {
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFObjectFunctionMappings", new hhc(0, 3, 0));
        document.appendChild(element);
        csb csb2 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            csb2 = (csb)list.get(i2);
            Element element2 = this.a(document, csb2.getObjectName(), csb2.getFunctionName(), csb2.ajl(), csb2.ajm());
            element.appendChild(element2);
        }
        gbw.p(document, string);
    }

    private Element a(Document document, String string, String string2, String string3, String string4) {
        Element element = document.createElement("SFMapping");
        element.appendChild(this.bB.a(document, string, "SFObjectName"));
        element.appendChild(this.bB.a(document, string2, "SFFunctionName"));
        element.appendChild(this.bB.a(document, string3, "SFFunctionObjectName"));
        element.appendChild(this.bB.a(document, string4, "SFReactionFunctionName"));
        return element;
    }
}

