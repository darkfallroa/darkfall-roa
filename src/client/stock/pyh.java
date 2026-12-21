// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class pyh {
    private nhv ajf = nhv.sgx();
    private nmk hlo = new nmk(0, 2);
    private lwk biii = new lwk();

    public void agu(List list) {
        for (lqo lqo2 : list) {
            if (!lqo2.isDirectory()) continue;
            ArrayList arrayList = ner.rzj();
            lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList, false);
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                lqo lqo3 = (lqo)iterator.next();
                if (!lqo3.isDirectory()) continue;
                iterator.remove();
            }
            if (arrayList.isEmpty()) continue;
            this.aag(arrayList, lqo2.getName());
        }
    }

    private void aag(List list, String string) {
        Object object = SFDarkfallConfig.bprh + "xml-files/worlddata/";
        Object object2 = SFDarkfallConfig.bprh + "xml-files/objectspace/";
        object = ((String)object).toLowerCase();
        object2 = ((String)object2).toLowerCase();
        lqo lqo2 = new lqo((String)object + "generated/" + string);
        Document document = this.biii.qnj();
        Element element = this.biii.aaa(document, "SFWorldData", this.hlo);
        document.appendChild(element);
        String string2 = null;
        for (lqo lqo3 : list) {
            string2 = lqo3.getPath();
            if (!(string2 = string2.toLowerCase()).startsWith((String)object2)) continue;
            string2 = string2.substring(((String)object2).length());
            element.appendChild(this.aab(document, string2, false));
        }
        lrr.aaa(document, lqo2);
    }

    public Element aab(Document document, String string, boolean bl) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectSpace");
        element2 = this.biii.aaa(document, string, "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }
}

