// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class kvb {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();

    public void bj(List list) {
        String string = "env_music_settings.xml";
        this.f(list, string);
    }

    public void bk(List list) {
        String string = "env_weather_settings.xml";
        this.f(list, string);
    }

    private void f(List list, String string) {
        assert (list != null);
        jtz jtz2 = new jtz(hip.igT + "xml-files/zones/" + string);
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "AreaSettings", this.bA);
        document.appendChild(element);
        for (jwc jwc2 : list) {
            Element element2 = document.createElement("Area");
            element.appendChild(element2);
            element2.setAttribute("Name", jwc2.Name);
            element2.setAttribute("RandomEffect", Integer.toString(jwc2.jSX));
            String string2 = "";
            List list2 = jwc2.jSY;
            Iterator iterator = list2.iterator();
            while (iterator.hasNext()) {
                String string3 = (String)iterator.next();
                string2 = string2 + string3;
                if (!iterator.hasNext()) continue;
                string2 = string2 + ",";
            }
            element2.setAttribute("Tiles", string2);
            element2.appendChild(this.b(document, jwc2.UC, "Sunrise"));
            element2.appendChild(this.b(document, jwc2.UD, "Midday"));
            element2.appendChild(this.b(document, jwc2.UE, "Sunset"));
            element2.appendChild(this.b(document, jwc2.UF, "Midnight"));
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }

    private Node b(Document document, List list, String string) {
        Element element = document.createElement(string);
        for (String string2 : list) {
            Element element2 = document.createElement("Music");
            element2.setAttribute("File", string2);
            element.appendChild(element2);
        }
        return element;
    }
}

