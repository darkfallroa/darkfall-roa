// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.io.SFIOManager;
import spenefett.util.SFVector3;

public class oi {
    private final hhc ly = new hhc(0, 1, 0);
    private SFIOManager JM = null;
    private Map JN = hsj.bwC();

    public void a(SFIOManager sFIOManager) {
        this.JM = sFIOManager;
    }

    private void lo() {
        String string = "xml-files/gamelogicinfo/tileinfomap.xml";
        String string2 = "[a-zA-Z][a-fA-F]{0,1}[0-9]{1}";
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("TileInfo");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFTileInfoParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    Node node;
                    Node node2 = nodeList.item(i2);
                    String string3 = jqv.e(node2, "Filename");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new fwd("Attribute 'Filename' has invalid value.");
                    }
                    String string4 = jqv.e(node2, "DisplayName");
                    if (string4 == null || string4.trim().equals("")) {
                        throw new fwd("Attribute 'DisplayName' has invalid value.");
                    }
                    if (this.JN.containsKey(string3 = string3.toLowerCase())) {
                        throw new iyg("TileInfoMap already contains info about tile '" + string3 + "'");
                    }
                    if (!Pattern.matches(string2, string3)) continue;
                    dkh.c(0, this.getClass().getSimpleName(), "REPAIR() : Got a match for: " + string3);
                    NamedNodeMap namedNodeMap = node2.getAttributes();
                    Node node3 = node = namedNodeMap == null ? null : namedNodeMap.getNamedItem("Filename");
                    if (node == null) {
                        throw new arb("Node '" + node2.getNodeName() + "' does not contain attribute '" + "Filename" + "'");
                    }
                    String string5 = string3.substring(string3.length() - 1);
                    String string6 = string3.substring(0, string3.length() - 1);
                    String string7 = string6 + "0" + string5;
                    dkh.c(0, this.getClass().getSimpleName(), "REPAIR() : NewTileID = " + string7);
                    dkh.c(0, this.getClass().getSimpleName(), "REPAIR() : NewTileID = " + string7);
                    node.setNodeValue(string7);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of tileinfo " + i2 + " failed.", iyg2);
                }
            }
            string = string + ".new";
            jtz jtz2 = new jtz(hip.igT + string);
            gbw.b(document, jtz2);
            dkh.c(0, this.getClass().getSimpleName(), "REPAIR() : DONE. Wrote file = " + string);
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void at(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("TileInfo");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFTileInfoParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    Node node = nodeList.item(i2);
                    String string2 = jqv.e(node, "Filename");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Attribute 'Filename' has invalid value.");
                    }
                    String string3 = jqv.e(node, "DisplayName");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new fwd("Attribute 'DisplayName' has invalid value.");
                    }
                    if (this.JN.containsKey(string2 = string2.toLowerCase())) {
                        throw new iyg("TileInfoMap already contains info about tile '" + string2 + "'");
                    }
                    this.JN.put(string2, string3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of tileinfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public lax a(klu klu2) {
        String string = hip.i(klu2.aLl());
        String string2 = (String)this.JN.get(string.toLowerCase());
        lax lax2 = (lax)this.JM.g(11529);
        lax2.setDisplayName(string2);
        lax2.ro(string);
        lax2.d(klu2.aLl());
        lax2.hD(klu2.cC());
        lax2.l(klu2.alC());
        return lax2;
    }

    public Map lp() {
        Map map2 = kvs.cgz();
        Document document = null;
        try {
            document = jqv.pK("xml-files/zones/zone_spawnpositions.xml");
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return map2;
        }
        if (document == null) {
            return map2;
        }
        Node node = jqv.f("SFSpawnPositionsMap", document);
        if (node == null) {
            String string = "SFSpawnPositionsMap file is invalid!";
            dkh.c(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string);
            assert (false) : string;
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!this.ly.b(hhc2)) {
            String string = "TileInfoMap file is wrong version. Supported version = " + this.ly + ", FileVersion = " + hhc2;
            dkh.c(5, this.getClass().getName(), "getTilename() : " + string);
            assert (false) : string;
            return null;
        }
        List list = jqv.h("Tile", node);
        if (list == null) {
            String string = "TileInfo nodesnot found!";
            dkh.c(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string);
            assert (false) : string;
            return null;
        }
        Node node2 = null;
        for (Node node3 : list) {
            List list2 = this.k(node3);
            String string = null;
            NamedNodeMap namedNodeMap = node3.getAttributes();
            node2 = namedNodeMap.getNamedItem("Filename");
            if (node2 == null) {
                String string2 = "TileInfo nodes not found!";
                dkh.c(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string2);
                assert (false) : string2;
                return null;
            }
            string = node2.getNodeValue();
            map2.put(string, list2);
        }
        return map2;
    }

    private List k(Node node) {
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h("SFPosition", node);
        if (list == null) {
            String string = "PositionsNodes nodes not found!";
            dkh.c(5, this.getClass().getName(), "getPositions() : " + string);
            assert (false) : string;
            return null;
        }
        for (Node node2 : list) {
            SFVector3 sFVector3 = jqv.dS(node2);
            arrayList.add(sFVector3);
        }
        return arrayList;
    }
}

