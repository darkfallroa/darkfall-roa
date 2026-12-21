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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lvb {
    private final nmk bidt = new nmk(0, 1, 0);
    private static final String cxgp = "IslandDisplayName";
    private SFIOManager beml = null;
    private Map kyi = SFGamelogicInfo.sdw();

    public void aaa(SFIOManager sFIOManager) {
        this.beml = sFIOManager;
    }

    private void qpi() {
        Object object = "xml-files/gamelogicinfo/tileinfomap.xml";
        String string = "[a-zA-Z][a-fA-F]{0,1}[0-9]{1}";
        try {
            Document document = lrq.bfw((String)object);
            lrq.aaa(document, this.bidt);
            NodeList nodeList = document.getElementsByTagName("TileInfo");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFTileInfoParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    Node node;
                    Node node2 = nodeList.item(i);
                    String string2 = lrq.aaa(node2, "Filename");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Attribute 'Filename' has invalid value.");
                    }
                    String string3 = lrq.aaa(node2, "DisplayName");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new aci("Attribute 'DisplayName' has invalid value.");
                    }
                    if (this.kyi.containsKey(string2 = string2.toLowerCase())) {
                        throw new acf("TileInfoMap already contains info about tile '" + string2 + "'");
                    }
                    if (!Pattern.matches(string, string2)) continue;
                    nhv.aav(0, this.getClass().getSimpleName(), "REPAIR() : Got a match for: " + string2);
                    NamedNodeMap namedNodeMap = node2.getAttributes();
                    Node node3 = node = namedNodeMap == null ? null : namedNodeMap.getNamedItem("Filename");
                    if (node == null) {
                        throw new aco("Node '" + node2.getNodeName() + "' does not contain attribute 'Filename'");
                    }
                    String string4 = string2.substring(string2.length() - 1);
                    String string5 = string2.substring(0, string2.length() - 1);
                    String string6 = string5 + "0" + string4;
                    nhv.aav(0, this.getClass().getSimpleName(), "REPAIR() : NewTileID = " + string6);
                    nhv.aav(0, this.getClass().getSimpleName(), "REPAIR() : NewTileID = " + string6);
                    node.setNodeValue(string6);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of tileinfo " + i + " failed.", acf2);
                }
            }
            object = (String)object + ".new";
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + (String)object);
            lrr.aaa(document, lqo2);
            nhv.aav(0, this.getClass().getSimpleName(), "REPAIR() : DONE. Wrote file = " + (String)object);
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + (String)object + "' failed.", acf3);
        }
    }

    public void biz(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bidt);
            NodeList nodeList = document.getElementsByTagName("TileInfo");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFTileInfoParser", "loadTileInfoMap() No 'TileInfo' nodes found.");
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    Node node;
                    Node node2 = nodeList.item(i);
                    String string2 = lrq.aaa(node2, "Filename");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Attribute 'Filename' has invalid value.");
                    }
                    String string3 = lrq.aaa(node2, "DisplayName");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new aci("Attribute 'DisplayName' has invalid value.");
                    }
                    if (this.kyi.containsKey(string2 = string2.toLowerCase())) {
                        throw new acf("TileInfoMap already contains info about tile '" + string2 + "'");
                    }
                    this.kyi.put(string2, string3);
                    NamedNodeMap namedNodeMap = node2.getAttributes();
                    Node node3 = node = namedNodeMap == null ? null : namedNodeMap.getNamedItem(cxgp);
                    if (node == null || node.getNodeValue() == null || node.getNodeValue().trim().equals("")) continue;
                    SFGamelogicInfo.agf(string2, node.getNodeValue());
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of tileinfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public fyg aaa(fyf fyf2) {
        String string = SFDarkfallConfig.aag(fyf2.lfp());
        String string2 = (String)this.kyi.get(string.toLowerCase());
        fyg fyg2 = (fyg)this.beml.aac(11529);
        fyg2.setDisplayName(string2);
        fyg2.avq(string);
        fyg2.aab(fyf2.lfp());
        fyg2.bfa(fyf2.aej());
        fyg2.aal(fyf2.ess());
        return fyg2;
    }

    public Map qpj() {
        Map map2 = ner.rzk();
        Document document = null;
        try {
            document = lrq.bfw("xml-files/zones/zone_spawnpositions.xml");
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return map2;
        }
        if (document == null) {
            return map2;
        }
        Node node = lrq.aaa("SFSpawnPositionsMap", (Node)document);
        if (node == null) {
            String string = "SFSpawnPositionsMap file is invalid!";
            nhv.aav(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string);
            assert (false) : string;
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!this.bidt.aab(nmk2)) {
            String string = "TileInfoMap file is wrong version. Supported version = " + String.valueOf(this.bidt) + ", FileVersion = " + String.valueOf(nmk2);
            nhv.aav(5, this.getClass().getName(), "getTilename() : " + string);
            assert (false) : string;
            return null;
        }
        List list = lrq.aac("Tile", node);
        if (list == null) {
            String string = "TileInfo nodesnot found!";
            nhv.aav(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string);
            assert (false) : string;
            return null;
        }
        Node node2 = null;
        for (Node node3 : list) {
            List list2 = this.agl(node3);
            String string = null;
            NamedNodeMap namedNodeMap = node3.getAttributes();
            node2 = namedNodeMap.getNamedItem("Filename");
            if (node2 == null) {
                String string2 = "TileInfo nodes not found!";
                nhv.aav(5, this.getClass().getName(), "getZoneSpawnPositionMap() : " + string2);
                assert (false) : string2;
                return null;
            }
            string = node2.getNodeValue();
            map2.put(string, list2);
        }
        return map2;
    }

    private List agl(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac("SFPosition", node);
        if (list == null) {
            String string = "PositionsNodes nodes not found!";
            nhv.aav(5, this.getClass().getName(), "getPositions() : " + string);
            assert (false) : string;
            return null;
        }
        for (Node node2 : list) {
            SFVector3 sFVector3 = lrq.abh(node2);
            arrayList.add(sFVector3);
        }
        return arrayList;
    }
}

