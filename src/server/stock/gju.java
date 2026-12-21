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

public class gju {
    private dkh Ua = dkh.aqz();
    private hhc bi = new hhc(0, 2);
    private krm cRx = new krm();

    public void aH(List list) {
        for (jtz jtz2 : list) {
            if (!jtz2.isDirectory()) continue;
            ArrayList arrayList = kvs.cgy();
            kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList, false);
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                jtz jtz3 = (jtz)iterator.next();
                if (!jtz3.isDirectory()) continue;
                iterator.remove();
            }
            if (arrayList.isEmpty()) continue;
            this.d(arrayList, jtz2.getName());
        }
    }

    private void d(List list, String string) {
        String string2 = hip.igT + "xml-files/worlddata/";
        String string3 = hip.igT + "xml-files/objectspace/";
        string2 = string2.toLowerCase();
        string3 = string3.toLowerCase();
        jtz jtz2 = new jtz(string2 + "generated" + "/" + string);
        Document document = this.cRx.ajB();
        Element element = this.cRx.a(document, "SFWorldData", this.bi);
        document.appendChild(element);
        String string4 = null;
        for (jtz jtz3 : list) {
            string4 = jtz3.getPath();
            if (!(string4 = string4.toLowerCase()).startsWith(string3)) continue;
            string4 = string4.substring(string3.length());
            element.appendChild(this.b(document, string4, false));
        }
        gbw.b(document, jtz2);
    }

    public Element b(Document document, String string, boolean bl2) {
        Element element = null;
        Element element2 = null;
        element = document.createElement("SFObjectSpace");
        element2 = this.cRx.a(document, string, "DescriptionFilename");
        element.appendChild(element2);
        return element;
    }
}

