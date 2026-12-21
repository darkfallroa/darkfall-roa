// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class bul {
    private final String aca = hip.igT + "xml-files/worlddata/";
    private Map cRw = kvs.cgz();
    private krm cRx = new krm();
    private hrh cRy = new hrh();
    private hhc bA = new hhc(0, 2);

    public void a(String string, Map map2, boolean bl2) {
        String string2;
        this.cRy.lw(bl2);
        Document document = this.cRx.ajB();
        Element element = this.cRx.a(document, "SFWorldData", this.bA);
        document.appendChild(element);
        Collection collection = map2.values();
        Iterator iterator = collection.iterator();
        guv guv2 = null;
        while (iterator.hasNext()) {
            guv2 = (guv)iterator.next();
            if (!this.jx(guv2.bkB())) continue;
            if (guv2.getObjectDescriptionFilename() == null || guv2.getObjectDescriptionFilename().equals("n/a")) {
                string2 = "OS" + new Long(guv2.getGUID().getObjectSpaceGUID()).toString() + ".xml";
                dkh.c(3, this.getClass().getName(), "New ObjectSpace [" + guv2.getGUID() + "], has no objectName. Creating new name [" + string2 + "]");
                guv2.setObjectDescriptionFilename(string2);
            }
            if (bl2) {
                assert (false);
                string2 = guv2.getObjectDescriptionFilename();
                int n2 = string2.lastIndexOf(".");
                if (n2 > 0 && string2.substring(n2).equalsIgnoreCase(".xml")) {
                    string2 = string2.substring(0, n2);
                }
                if (!string2.startsWith("final")) {
                    string2 = "final/" + string2;
                    dkh.c(0, this.getClass().getName(), "writeWorldfile() : JALLA Filename = " + string2);
                }
                string2 = string2 + ".xml";
                guv2.setObjectDescriptionFilename(string2);
            }
            this.cRy.d(guv2);
            element.appendChild(this.cRx.a(document, guv2, false));
        }
        string2 = this.aca + string;
        jtz jtz2 = new jtz(string2);
        gbw.b(document, jtz2);
        this.cRw.clear();
    }

    public void a(String string, boolean bl2, guv ... guvArray) {
        this.cRy.lw(bl2);
        Document document = this.cRx.ajB();
        Element element = this.cRx.a(document, "SFWorldData", this.bA);
        document.appendChild(element);
        for (guv guv2 : guvArray) {
            String string2;
            if (!this.jx(guv2.bkB())) continue;
            if (guv2.getObjectDescriptionFilename() == null || guv2.getObjectDescriptionFilename().equals("n/a")) {
                string2 = "OS" + new Long(guv2.getGUID().getObjectSpaceGUID()).toString() + ".xml";
                dkh.c(3, this.getClass().getName(), "New ObjectSpace [" + guv2.getGUID() + "], has no objectName. Creating new name [" + string2 + "]");
                guv2.setObjectDescriptionFilename(string2);
            }
            if (bl2) {
                assert (false);
                string2 = guv2.getObjectDescriptionFilename();
                int n2 = string2.lastIndexOf(".");
                if (n2 > 0 && string2.substring(n2).equalsIgnoreCase(".xml")) {
                    string2 = string2.substring(0, n2);
                }
                if (!string2.startsWith("final")) {
                    string2 = "final/" + string2;
                    dkh.c(0, this.getClass().getName(), "writeWorldfile() : JALLA Filename = " + string2);
                }
                string2 = string2 + ".xml";
                guv2.setObjectDescriptionFilename(string2);
            }
            this.cRy.d(guv2);
            element.appendChild(this.cRx.a(document, guv2, false));
        }
        String string3 = this.aca + string;
        jtz jtz2 = new jtz(string3);
        gbw.b(document, jtz2);
        this.cRw.clear();
    }

    private boolean jx(int n2) {
        boolean bl2 = true;
        switch (n2) {
            case 2: 
            case 3: 
            case 4: 
            case 7: {
                bl2 = false;
                break;
            }
            default: {
                bl2 = true;
            }
        }
        return bl2;
    }
}

