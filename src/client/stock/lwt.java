// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class lwt {
    public static final nmk bijd = new nmk(0, 1, 0);
    private lrs bhqy = new lrs();

    public void aag(Map map2, String string) {
        if (map2 == null) {
            return;
        }
        if (string == null) {
            return;
        }
        Document document = this.bhqy.qnj();
        Element element = this.bhqy.aaa(document, "SFXML", bijd);
        document.appendChild(element);
        Iterator<Object> iterator = map2.values().iterator();
        Object var6_6 = null;
        while (iterator.hasNext()) {
            var6_6 = iterator.next();
            if (!(var6_6 instanceof dym)) continue;
            element.appendChild(this.aaa(document, (dym)var6_6));
        }
        iterator = map2.entrySet().iterator();
        Map.Entry entry = null;
        String string2 = null;
        while (iterator.hasNext()) {
            entry = (Map.Entry)iterator.next();
            string2 = (String)entry.getKey();
            if (!string2.startsWith("EffectClass") && !string2.startsWith("Component") || !(entry.getValue() instanceof dyl)) continue;
            element.appendChild(this.aaa(document, (dyl)entry.getValue()));
        }
        lrr.aab(document, new lqo(string));
    }

    private Element aaa(Document document, dyl dyl2) {
        Element element = document.createElement("SFClass");
        element.appendChild(this.bhqy.aaa(document, dyl2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, dyl2.kej(), "SFPackageName"));
        if (dyl2.kek() == null) {
            element.appendChild(this.bhqy.aaa(document, "NULL", "SFConstantName"));
        } else {
            element.appendChild(this.bhqy.aaa(document, dyl2.kek(), "SFConstantName"));
        }
        dyp[] dypArray = dyl2.kel();
        for (int i = 0; i < dypArray.length; ++i) {
            element.appendChild(this.aaa(document, dypArray[i]));
        }
        return element;
    }

    private Element aaa(Document document, dyp dyp2) {
        Element element = document.createElement("SFField");
        element.appendChild(this.bhqy.aaa(document, dyp2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, dyp2.keo(), "SFValueName"));
        element.appendChild(this.bhqy.aaa(document, dyp2.kes(), "SFConstraintName"));
        return element;
    }

    private Element aaa(Document document, dym dym2) {
        Element element = document.createElement("SFEnumeration");
        element.appendChild(this.bhqy.aaa(document, dym2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, dym2.acj(), "SFClassName"));
        element.appendChild(this.bhqy.aaa(document, dym2.keo(), "SFValueName"));
        dyo[] dyoArray = dym2.ken();
        for (int i = 0; i < dyoArray.length; ++i) {
            element.appendChild(this.aaa(document, dyoArray[i]));
        }
        return element;
    }

    private Element aaa(Document document, dyo dyo2) {
        Element element = document.createElement("SFEnumerationItem");
        element.appendChild(this.bhqy.aaa(document, dyo2.getName(), "SFName"));
        element.appendChild(this.bhqy.aaa(document, dyo2.getValue(), "SFValue"));
        return element;
    }
}

