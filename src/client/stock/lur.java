// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lur {
    public static final String bicb = "SFPlayerVillage";
    public static final String bicc = "Name";
    public static final String bicd = "Type";
    public static final String bice = "ElementInfoList";
    public static final String bicf = "ElementInfo";
    public static final String bicg = "DamageBasedVulnerableWindowsFileName";
    public static final String bich = "RotationGroup";
    public static final String bici = "ResourceTypeName";
    public static final String bicj = "VillageInventoryFile";
    public static final String bick = "Filename";
    public static final nmk bicl = new nmk(0, 1);
    private int bhyv = -1;

    private SFGUID dlv(int n) {
        assert (this.bhyv != -1);
        assert (n != -1);
        return new SFGUID(0, this.bhyv, n);
    }

    public czt bin(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!lqq.bey((String)(object = "xml-files/server/playervillage/" + (String)object))) {
            nhv.aav(5, "SFPlayerVillageParser", "parsePlayerVillageInfo() This villagefile does not exist: " + (String)object);
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aaq(document, lqq.bfc((String)object));
    }

    private czt aaq(Document document, String string) {
        List list;
        Object object;
        Node node;
        Object object2;
        czt czt2 = new czt();
        Node node2 = lrq.aaa(bicb, (Node)document);
        if (node2 == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(bicl)) {
            return null;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        Node node3 = namedNodeMap.getNamedItem(bicd);
        if (node3 != null) {
            int n = Integer.parseInt(node3.getNodeValue());
            czt2.aaa(SFPlayerVillageType.getValueByOrdinal(n));
        } else assert (false);
        node3 = namedNodeMap.getNamedItem(bich);
        if (node3 != null) {
            try {
                czt2.bmm(Integer.parseInt(node3.getNodeValue().trim()));
            }
            catch (NumberFormatException numberFormatException) {
                nhv.acz("SFPlayerVillageInfoParser", "traverseDocument() Invalid RotationGroup in file " + string + ", defaulting to 0");
            }
        }
        if ((node3 = namedNodeMap.getNamedItem(bicg)) != null) {
            String string2 = node3.getNodeValue();
            object2 = "xml-files/server/playervillage/vulnerabletimewindowconfig/" + string2;
            SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig = (SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig)lri.aaa((String)object2, SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig.class, SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig.getSubclasses());
            czt2.aaa(sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig);
        }
        czt2.apm(string);
        NodeList nodeList = document.getElementsByTagName(bicj);
        object2 = ner.rzj();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node = nodeList.item(i).getAttributes().getNamedItem(bick);
            if (node == null) {
                nhv.acz("SFPlayerVillageInfoParser", "Parsing of file '" + string + "' failed. Inventory node missing Filename attribute.");
                continue;
            }
            object = node.getNodeValue();
            if (object == null) {
                nhv.acz("SFPlayerVillageInfoParser", "Parsing of file '" + string + "' failed. Inventory with invalid Filename attribute.");
                continue;
            }
            list = (List)SFGamelogicInfo.sdo().get(object);
            if (list == null) {
                nhv.acz("SFPlayerVillageInfoParser", "Parsing of file '" + string + "' failed. Found no village inventory info map for filename " + (String)object);
                continue;
            }
            object2.addAll(list);
        }
        czt2.acq((List)object2);
        node3 = namedNodeMap.getNamedItem(bicc);
        if (node3 != null) {
            String string3 = node3.getNodeValue();
            czt2.apl(string3);
        } else assert (false);
        Node node4 = lrq.aaa("ObjectSpaceGuid", node2);
        assert (node4 != null);
        this.bhyv = lrq.abd(node4);
        node = lrq.aaa("Guid", node2);
        assert (node != null);
        object = this.dlv(lrq.abd(node));
        czt2.azg((SFGUID)object);
        list = ner.rzj();
        Node node5 = lrq.aaa(bice, node2);
        assert (node5 != null);
        List list2 = lrq.aac(bicf, node5);
        for (Node node6 : list2) {
            czr czr2 = this.agh(node6);
            assert (czr2 != null);
            list.add(czr2);
        }
        czt2.acp(list);
        return czt2;
    }

    private czr agh(Node node) {
        Object object;
        czr czr2 = new czr();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bici);
        if (node2 != null) {
            object = node2.getNodeValue();
            object = ((String)object).toLowerCase();
            czr2.apk((String)object);
            czr2.bml(SFGamelogicInfo.sby().arm((String)object));
        } else assert (false);
        object = lrq.aaa("SFPosition", node);
        SFVector3 sFVector3 = lrq.abh((Node)object);
        czr2.afd(sFVector3);
        Node node3 = lrq.aaa("SFRotation", node);
        nir nir2 = lrq.abp(node3);
        czr2.abe(nir2);
        Node node4 = lrq.aaa("Guid", node);
        assert (node4 != null);
        SFGUID sFGUID = this.dlv(lrq.abd(node4));
        czr2.azf(sFGUID);
        return czr2;
    }
}

