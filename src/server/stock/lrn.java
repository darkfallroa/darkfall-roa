// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFColor;

public class lrn {
    private dkh Ua = dkh.aqz();
    private final String aca = hip.igT + "xml-files/object/spawnpoint/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void a(gal gal2, jtz jtz2) {
        Object var3_3 = null;
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFScatterConfig", this.bA);
        document.appendChild(element);
        Element element2 = null;
        element2 = this.aD.a(document, gal2.getDescription(), "ScatterDescription");
        element.appendChild(element2);
        element2 = this.aD.c(document, gal2.aZV(), "NumberOfObjects");
        element.appendChild(element2);
        element2 = this.aD.a(document, gal2.aZW(), "ScatterImageFilename");
        element.appendChild(element2);
        element2 = this.aD.a(document, gal2.aZX(), "AreaSize");
        element.appendChild(element2);
        Element element3 = document.createElement("ScatterObjectList");
        element.appendChild(element3);
        List list = gal2.aZY();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            element2 = this.a((cpp)list.get(i2), document);
            element3.appendChild(element2);
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        if (jtz2 != null) {
            gbw.b(document, jtz2);
        } else {
            dkh.c(0, "spenefett.worldbuilder.io.xml.SFScatterConfigWriter", "WriteScatterConfig() : The Filename is null! Cannot save ScatterConfig");
        }
    }

    private Element a(cpp cpp2, Document document) {
        Element element = document.createElement("SFScatterObject");
        Element element2 = null;
        element2 = this.aD.a(document, cpp2.aiE(), "MinDistanceToNextObject");
        element.appendChild(element2);
        element2 = this.aD.c(document, cpp2.aiG(), "WeightingPercent");
        element.appendChild(element2);
        element2 = this.aD.a(document, cpp2.aiD(), "DescriptionFilename");
        element.appendChild(element2);
        element2 = this.aD.a(document, new SFColor(cpp2.aiF()), "TypeColor");
        element.appendChild(element2);
        return element;
    }
}

