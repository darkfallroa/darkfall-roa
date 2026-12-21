// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class cyq {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void a(Map map2) {
        assert (map2 != null);
        assert (!map2.isEmpty());
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/resource2mesh_map.xml");
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "Resource2meshMap", this.bA);
        document.appendChild(element);
        for (String string : map2.keySet()) {
            Element element2 = document.createElement("SFResource");
            element2.setAttribute("name", string);
            element.appendChild(element2);
            Set set = (Set)map2.get(string);
            for (String string2 : set) {
                Element element3 = document.createElement("SFMesh");
                element3.setAttribute("name", string2);
                element2.appendChild(element3);
            }
        }
        dkh.c(0, this.getClass().getName(), "The Filename is: " + jtz2);
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

