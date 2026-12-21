// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.util.SFDarkfallConfig;

public class luk {
    public void qpa() {
        if (SFDarkfallConfig.sai()) {
            return;
        }
        String string = "xml-files/gamelogicinfo/";
        String string2 = string + "map_markers.xml";
        Map map2 = this.bif(string2);
        aia.dnb.putAll(map2);
    }

    public Map bif(String string) {
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return ner.rzk();
        }
        try {
            return this.aai(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
    }

    private Map aai(Document document, String string) {
        Map map2 = ner.rzk();
        Node node = lrq.aaa("SFMapMarkerFile", (Node)document);
        if (node == null) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        String string2 = "Level";
        List list = this.adv(node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        Node node2 = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string2 = "Guid";
            node2 = (Node)iterator.next();
            Node node3 = lrq.aaa(string2, node2);
            if (node3 == null) {
                // empty if block
            }
            Integer n = lrq.abd(node3);
            string2 = "LevelObjectList";
            if ((node2 = lrq.aaa(string2, node2)) == null) {
                // empty if block
            }
            List list2 = this.adw(node2);
            List list3 = (List)map2.get(n);
            if (list3 == null) {
                map2.put(n, list2);
                continue;
            }
            list3.addAll(list2);
        }
        return map2;
    }

    private List adv(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "Group";
        List list = lrq.aac(string, node);
        if (!list.isEmpty()) {
            for (Node node2 : list) {
                string = "Level";
                arrayList.addAll(lrq.aac(string, node2));
            }
        } else {
            string = "Level";
            arrayList.addAll(lrq.aac(string, node));
        }
        return arrayList;
    }

    private List adw(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "SFLevelMapMarker";
        List list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could not parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aeo(node2));
        }
        return arrayList;
    }

    private SFLevelMapMarker aeo(Node node) {
        SFLevelMapMarker sFLevelMapMarker = new SFLevelMapMarker();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        sFLevelMapMarker.setResourceName(lrq.aay(node2));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        sFLevelMapMarker.setPosition(lrq.abh(node2));
        string = "Guid";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        sFLevelMapMarker.setGUID(lrq.abo(node2));
        return sFLevelMapMarker;
    }
}

