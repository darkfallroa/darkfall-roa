// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class aah {
    private final String aca = hip.igT + "xml-files/zones/";
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void a(Map map2) {
        jtz jtz2 = new jtz(this.aca + hip.idY);
        this.a(map2, jtz2);
    }

    private void a(Map map2, jtz jtz2) {
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFZoneFile", this.bA);
        document.appendChild(element);
        Element element2 = document.createElement("ZoneList");
        for (fzs fzs2 : map2.values()) {
            Element element3 = document.createElement("Zone");
            element3.setAttribute("Name", fzs2.aZM());
            element2.appendChild(element3);
            Element element4 = document.createElement("LevelList");
            List list = fzs2.aZL();
            for (kic kic2 : list) {
                String string = kic2.cbi();
                Element element5 = document.createElement("Level");
                element5.setAttribute("Filename", string);
                element5.setAttribute("LevelID", Integer.toString(kic2.cbj()));
                if (kic2.cbk() != null) {
                    jra jra2 = kic2.cbk();
                    element5.setAttribute("MinBBoxX", Float.toString(jra2.jOm));
                    element5.setAttribute("MinBBoxY", Float.toString(jra2.jOn));
                    element5.setAttribute("MinBBoxZ", Float.toString(jra2.jOo));
                    element5.setAttribute("MaxBBoxX", Float.toString(jra2.jOp));
                    element5.setAttribute("MaxBBoxY", Float.toString(jra2.jOq));
                    element5.setAttribute("MaxBBoxZ", Float.toString(jra2.jOr));
                }
                element4.appendChild(element5);
            }
            element3.appendChild(element4);
        }
        element.appendChild(element2);
        if (jtz2 == null) assert (false);
        gbw.b(document, jtz2);
    }
}

