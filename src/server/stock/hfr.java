// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class hfr {
    public static final hhc ly = new hhc(0, 1, 0);
    private cuj bB = new cuj();

    public void f(Map map2, String string) {
        if (map2 == null) {
            return;
        }
        if (string == null) {
            return;
        }
        Document document = this.bB.ajB();
        Element element = this.bB.a(document, "SFXML", ly);
        document.appendChild(element);
        Iterator<Object> iterator = map2.values().iterator();
        Object var6_6 = null;
        while (iterator.hasNext()) {
            var6_6 = iterator.next();
            if (!(var6_6 instanceof agi)) continue;
            element.appendChild(this.a(document, (agi)var6_6));
        }
        iterator = map2.entrySet().iterator();
        Map.Entry entry = null;
        String string2 = null;
        while (iterator.hasNext()) {
            entry = (Map.Entry)iterator.next();
            string2 = (String)entry.getKey();
            if (!string2.startsWith("EffectClass") && !string2.startsWith("Component") || !(entry.getValue() instanceof bqk)) continue;
            element.appendChild(this.a(document, (bqk)entry.getValue()));
        }
        gbw.c(document, new jtz(string));
    }

    private Element a(Document document, bqk bqk2) {
        Element element = document.createElement("SFClass");
        element.appendChild(this.bB.a(document, bqk2.getName(), "SFName"));
        element.appendChild(this.bB.a(document, bqk2.getPackageName(), "SFPackageName"));
        if (bqk2.Vg() == null) {
            element.appendChild(this.bB.a(document, "NULL", "SFConstantName"));
        } else {
            element.appendChild(this.bB.a(document, bqk2.Vg(), "SFConstantName"));
        }
        gor[] gorArray = bqk2.Vh();
        for (int i2 = 0; i2 < gorArray.length; ++i2) {
            element.appendChild(this.a(document, gorArray[i2]));
        }
        return element;
    }

    private Element a(Document document, gor gor2) {
        Element element = document.createElement("SFField");
        element.appendChild(this.bB.a(document, gor2.getName(), "SFName"));
        element.appendChild(this.bB.a(document, gor2.vr(), "SFValueName"));
        element.appendChild(this.bB.a(document, gor2.bhu(), "SFConstraintName"));
        return element;
    }

    private Element a(Document document, agi agi2) {
        Element element = document.createElement("SFEnumeration");
        element.appendChild(this.bB.a(document, agi2.getName(), "SFName"));
        element.appendChild(this.bB.a(document, agi2.getClassName(), "SFClassName"));
        element.appendChild(this.bB.a(document, agi2.vr(), "SFValueName"));
        lgh[] lghArray = agi2.vq();
        for (int i2 = 0; i2 < lghArray.length; ++i2) {
            element.appendChild(this.a(document, lghArray[i2]));
        }
        return element;
    }

    private Element a(Document document, lgh lgh2) {
        Element element = document.createElement("SFEnumerationItem");
        element.appendChild(this.bB.a(document, lgh2.getName(), "SFName"));
        element.appendChild(this.bB.c(document, lgh2.getValue(), "SFValue"));
        return element;
    }
}

