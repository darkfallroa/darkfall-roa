// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;

public class pxt {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void abd(Map map2) {
        assert (map2 != null);
        assert (!map2.isEmpty());
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/resource2mesh_map.xml");
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "Resource2meshMap", this.abms);
        document.appendChild(element);
        for (String string : map2.keySet()) {
            Element element2 = document.createElement("SFResource");
            element2.setAttribute("name", string);
            element.appendChild(element2);
            Set set2 = (Set)map2.get(string);
            for (String string2 : set2) {
                Element element3 = document.createElement("SFMesh");
                element3.setAttribute("name", string2);
                element2.appendChild(element3);
            }
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

