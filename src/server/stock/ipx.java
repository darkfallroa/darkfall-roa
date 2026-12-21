// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class ipx {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void aT(List list) {
        this.f(list, "filtered_cities.xml");
    }

    public void aU(List list) {
        this.f(list, "cities.xml");
    }

    private void f(List list, String string) {
        assert (list != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/zones/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFCityList", this.bA);
        document.appendChild(element);
        for (String string2 : list) {
            Element element2 = document.createElement("City");
            element.appendChild(element2);
            element2.setAttribute("Filename", string2.toLowerCase());
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }

    public void of(String string) {
        jkb jkb2 = new jkb();
        string = string.toLowerCase();
        List list = jkb2.hm();
        if (list == null) {
            dkh.c(5, this.getClass().getSimpleName(), "addCity() : Cities array is null! Could not parse list of cities.");
            return;
        }
        if (!list.contains(string)) {
            list.add(string);
            this.aU(list);
        }
    }
}

