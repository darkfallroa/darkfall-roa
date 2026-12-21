// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class lwj {
    private final String biig = SFDarkfallConfig.bprh + "xml-files/worlddata/";
    private Map biih = ner.rzk();
    private lwk biii = new lwk();
    private lwb biij = new lwb();
    private nmk abms = new nmk(0, 2);

    public void aaa(String string, Map map2, boolean bl) {
        Object object;
        this.biij.bjg(bl);
        Document document = this.biii.qnj();
        Element element = this.biii.aaa(document, "SFWorldData", this.abms);
        document.appendChild(element);
        Collection collection = map2.values();
        Iterator iterator = collection.iterator();
        dxg dxg2 = null;
        while (iterator.hasNext()) {
            dxg2 = (dxg)iterator.next();
            if (!this.dly(dxg2.kca())) continue;
            if (dxg2.getObjectDescriptionFilename() == null || dxg2.getObjectDescriptionFilename().equals("n/a")) {
                object = "OS" + new Long(dxg2.getGUID().getObjectSpaceGUID()).toString() + ".xml";
                nhv.aav(3, this.getClass().getName(), "New ObjectSpace [" + String.valueOf(dxg2.getGUID()) + "], has no objectName. Creating new name [" + (String)object + "]");
                dxg2.setObjectDescriptionFilename((String)object);
            }
            if (bl) {
                assert (false);
                object = dxg2.getObjectDescriptionFilename();
                int n = ((String)object).lastIndexOf(".");
                if (n > 0 && ((String)object).substring(n).equalsIgnoreCase(".xml")) {
                    object = ((String)object).substring(0, n);
                }
                if (!((String)object).startsWith("final")) {
                    object = "final/" + (String)object;
                    nhv.aav(0, this.getClass().getName(), "writeWorldfile() : JALLA Filename = " + (String)object);
                }
                object = (String)object + ".xml";
                dxg2.setObjectDescriptionFilename((String)object);
            }
            this.biij.aag(dxg2);
            element.appendChild(this.biii.aaa(document, dxg2, false));
        }
        object = this.biig + string;
        lqo lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
        this.biih.clear();
    }

    public void aaa(String string, boolean bl, dxg ... dxgArray) {
        this.biij.bjg(bl);
        Document document = this.biii.qnj();
        Element element = this.biii.aaa(document, "SFWorldData", this.abms);
        document.appendChild(element);
        for (dxg dxg2 : dxgArray) {
            Object object;
            if (!this.dly(dxg2.kca())) continue;
            if (dxg2.getObjectDescriptionFilename() == null || dxg2.getObjectDescriptionFilename().equals("n/a")) {
                object = "OS" + new Long(dxg2.getGUID().getObjectSpaceGUID()).toString() + ".xml";
                nhv.aav(3, this.getClass().getName(), "New ObjectSpace [" + String.valueOf(dxg2.getGUID()) + "], has no objectName. Creating new name [" + (String)object + "]");
                dxg2.setObjectDescriptionFilename((String)object);
            }
            if (bl) {
                assert (false);
                object = dxg2.getObjectDescriptionFilename();
                int n = ((String)object).lastIndexOf(".");
                if (n > 0 && ((String)object).substring(n).equalsIgnoreCase(".xml")) {
                    object = ((String)object).substring(0, n);
                }
                if (!((String)object).startsWith("final")) {
                    object = "final/" + (String)object;
                    nhv.aav(0, this.getClass().getName(), "writeWorldfile() : JALLA Filename = " + (String)object);
                }
                object = (String)object + ".xml";
                dxg2.setObjectDescriptionFilename((String)object);
            }
            this.biij.aag(dxg2);
            element.appendChild(this.biii.aaa(document, dxg2, false));
        }
        String string2 = this.biig + string;
        lqo lqo2 = new lqo(string2);
        lrr.aaa(document, lqo2);
        this.biih.clear();
    }

    private boolean dly(int n) {
        boolean bl = true;
        switch (n) {
            case 2: 
            case 3: 
            case 4: 
            case 7: {
                bl = false;
                break;
            }
            default: {
                bl = true;
            }
        }
        return bl;
    }
}

