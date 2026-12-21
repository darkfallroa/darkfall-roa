// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFVector3;

public class jpj {
    private hhc bA = new hhc(0, 1);
    private krm aD = new krm();
    private cuj bB = new cuj();

    public void x(Map map2) {
        assert (map2 != null) : "LevelManager is null!";
        jtz jtz2 = new jtz(hip.igT + "xml-files/zones/zone_spawnpositions.xml");
        Document document = this.aD.ajB();
        Element element = this.aD.a(document, "SFSpawnPositionsMap", this.bA);
        document.appendChild(element);
        for (Map.Entry entry : map2.entrySet()) {
            Element element2 = document.createElement("Tile");
            element2.setAttribute("Filename", (String)entry.getKey());
            List list = (List)entry.getValue();
            for (SFVector3 sFVector3 : list) {
                element2.appendChild(this.bB.a(document, sFVector3, "SFPosition"));
            }
            element.appendChild(element2);
        }
        Object object = null;
        object = jtz2.getAbsolutePath();
        jtz2 = new jtz((String)object);
        gbw.b(document, jtz2);
    }
}

