// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.util.SFDarkfallConfig;

public class lvy {
    private boolean abf = false;
    private static final String biho = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/";
    private final lwk bihp = new lwk();
    private final lrs bihq = new lrs();
    private final nmk bihr = new nmk(0, 1);

    public void abb(Map map2) {
        lqo lqo2 = new lqo(biho + "map_markers.xml").qlw();
        Document document = this.bihp.qnj();
        Element element = this.bihp.aaa(document, "SFMapMarkerFile", this.bihr);
        document.appendChild(element);
        for (Integer n : map2.keySet()) {
            Element element2 = document.createElement("Level");
            Element element3 = this.bihq.aaa(document, n, "Guid");
            element2.appendChild(element3);
            Element element4 = document.createElement("LevelObjectList");
            element2.appendChild(element4);
            this.aaa(document, element4, (List)map2.get(n));
            if (!element4.hasChildNodes()) continue;
            element.appendChild(element2);
        }
        if (this.abf) {
            // empty if block
        }
        lrr.aaa(document, lqo2);
    }

    private void aaa(Document document, Node node, List list) {
        if (list == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "createMapMarkerNodesForLevel() : Objects is null");
            return;
        }
        for (SFLevelMapMarker sFLevelMapMarker : list) {
            Element element = document.createElement("SFLevelMapMarker");
            node.appendChild(element);
            Element element2 = this.bihq.aaa(document, sFLevelMapMarker.getPosition(), "Position");
            element.appendChild(element2);
            element2 = this.bihq.aaa(document, sFLevelMapMarker.getResourceName(), "SFResourceName");
            element.appendChild(element2);
            if (sFLevelMapMarker.getGUID() == null) continue;
            element2 = this.bihq.aab(document, sFLevelMapMarker.getGUID(), "Guid");
            element.appendChild(element2);
        }
    }
}

