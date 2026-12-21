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
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lut {
    private nmk hlo = new nmk(0, 1);
    private final String bide = "Could not parse Node = ";

    public void qou() {
        Map map2;
        Map map3;
        Map map4;
        Map map5;
        if (!SFDarkfallConfig.sai()) {
            return;
        }
        String string = "";
        String string2 = "xml-files/zones/";
        String string3 = "xml-files/zones/dynamic_objects_vendors.xml";
        if (!lqq.bey(string3)) {
            string3 = "xml-files/zones/dynamic_objects_vendors.xml";
        }
        if ((map5 = this.bht(string3)) != null) {
            ahe.dgw.clear();
            ahe.dgw.putAll(map5);
        }
        if (!lqq.bey(string3 = "xml-files/zones/dynamic_objects_spawnpoints.xml")) {
            string3 = "xml-files/zones/dynamic_objects_spawnpoints.xml";
        }
        if ((map4 = this.bht(string3)) != null) {
            ahe.dgv.clear();
            ahe.dgv.putAll(map4);
        }
        if ((map3 = this.bht(string3 = "xml-files/zones/dynamic_objects_portals.xml")) != null) {
            ahe.dha.clear();
            ahe.dha.putAll(map3);
        }
        if ((map2 = this.bht(string3 = "xml-files/zones/dynamic_objects_gambling.xml")) != null) {
            ahe.dgy.clear();
            ahe.dgy.putAll(map2);
        }
    }

    private Map bht(String string) {
        Document document;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            assert (false);
            return null;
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
        Node node = lrq.aaa("SFLevelInfoFile", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFLEVEL_INFO_FILE [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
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
        String string = "SFLevelObjectSpawnPoint";
        List list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aee(node2));
        }
        string = "SFLevelObjectInteraction";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.ady(node2));
        }
        string = "SFLevelObjectPortal";
        list = lrq.aac(string, node);
        if (list == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            arrayList.add(this.aed(node2));
        }
        return arrayList;
    }

    private cfv ady(Node node) {
        cfv cfv2 = new cfv();
        String string = "DescriptionFilename";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.amd(lrq.aay(node2));
        string = "SFGUID";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = lrq.abo(node2);
        cfv2.setGUID(net.acu(sFGUID, ngb.sbn().sbr()));
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.setPosition(lrq.abh(node2));
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfv2.setRotation(lrq.abh(node2));
        return cfv2;
    }

    private cfx aed(Node node) {
        cfx cfx2 = new cfx();
        String string = "SFResourceName";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.ResourceName = lrq.aay(node2);
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.Position = lrq.abh(node2);
        string = "Rotation";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.Rotation = lrq.abh(node2);
        string = "DisplayName";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.DisplayName = lrq.aay(node2);
        string = "KeyResource";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.oup = lrq.aay(node2);
        string = "NeedsKey";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfx2.ouo = lrq.abf(node2);
        ArrayList arrayList = ner.rzj();
        string = "Targets";
        node2 = lrq.aaa(string, node);
        NodeList nodeList = node2.getChildNodes();
        Node node3 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node3 = nodeList.item(i);
            if (!node3.getNodeName().equals("Target")) continue;
            arrayList.add(lrq.abh(node3));
        }
        cfx2.oun = arrayList.toArray(new SFVector3[arrayList.size()]);
        assert (!arrayList.isEmpty()) : "Portal [" + cfx2.DisplayName + "] has no targets!";
        return cfx2;
    }

    private cfz aee(Node node) {
        cfz cfz2 = new cfz();
        String string = "DescriptionFilename";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfz2.amd(lrq.aay(node2));
        string = "SFGUID";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        SFGUID sFGUID = lrq.abo(node2);
        if (SFDarkfallConfig.sah()) {
            cfz2.setGUID(net.acu(sFGUID, 7000));
        } else if (SFDarkfallConfig.saf()) {
            cfz2.setGUID(null);
        } else {
            cfz2.setGUID(net.acu(sFGUID, ngb.sbn().sbr()));
        }
        string = "Position";
        node2 = lrq.aaa(string, node);
        if (node2 == null) {
            // empty if block
        }
        cfz2.setPosition(lrq.abh(node2));
        return cfz2;
    }
}

