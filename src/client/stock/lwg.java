// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class lwg {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void abc(Map map2) {
        assert (map2 != null) : "LevelManager is null!";
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/zones/zone_spawnpositions.xml");
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFSpawnPositionsMap", this.abms);
        document.appendChild(element);
        for (Map.Entry entry : map2.entrySet()) {
            Element element2 = document.createElement("Tile");
            element2.setAttribute("Filename", (String)entry.getKey());
            List list = (List)entry.getValue();
            for (SFVector3 sFVector3 : list) {
                element2.appendChild(this.bhqy.aaa(document, sFVector3, "SFPosition"));
            }
            element.appendChild(element2);
        }
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

