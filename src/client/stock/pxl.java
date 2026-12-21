// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class pxl {
    private luo bhya;
    private Map cbtc = ner.rzk();
    private int cbtd = 0;
    private lqo cbte;

    public pxl() {
        this.bhya = new luo();
    }

    private SFGUID eec(int n) {
        return ngb.sbn().dwy(n).sbi();
    }

    public boolean agr(List list) {
        this.cbte = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/guid_fixed/");
        nhv.aav(0, this.getClass().getName(), "Starting Resolving OS Conflicts");
        this.agt(list);
        List list2 = this.ugq();
        for (int i = 0; i < list.size(); ++i) {
            this.acp((lqo)list.get(i));
        }
        nhv.aav(0, this.getClass().getName(), "Finished Resolving OS Conflicts. Found [" + this.cbtd + "] Conflicts");
        return false;
    }

    public void ags(List list) {
        this.cbte = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/guid_fixed/");
        nhv.aav(0, this.getClass().getName(), "Starting adding used OS GUIDs to List");
        this.agt(list);
        Set set2 = ner.rzl();
        for (lqo lqo2 : list) {
            boolean bl;
            Document document;
            block4: {
                document = null;
                try {
                    document = lrq.aan(lqo2);
                }
                catch (acn acn2) {
                    nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
                    if (cbtf) break block4;
                    throw new AssertionError();
                }
            }
            if (document == null) assert (false) : "Doc is null!";
            SFGUID sFGUID = this.bhya.aar(document);
            if (sFGUID != null && (bl = set2.add(sFGUID))) continue;
        }
        nhv.aav(0, this.getClass().getName(), "Finished adding used OS GUIDs to List. Files = " + list.size() + ", OSGUIDs = " + set2.size());
        pxp pxp2 = new pxp();
        pxp2.abh(set2);
    }

    private void agt(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID;
            lqo lqo2 = (lqo)iterator.next();
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            }
            if (document == null || (sFGUID = this.bhya.aar(document)) == null) continue;
            int n = sFGUID.getObjectSpaceGUID();
            if (n >= 100 && n <= 1123) {
                int n2 = this.bhya.aas(document);
                if (n2 == 1) {
                    iterator.remove();
                    continue;
                }
                if (n2 == -1) {
                    nhv.aav(5, this.getClass().getSimpleName(), "removeReservedGUIDsFromList() : No Type found for file " + String.valueOf(lqo2));
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "removeOSGUIDsFromArray() : SFFile [" + String.valueOf(lqo2) + "] is not Tile, but has GUID in Tile GUID range!");
                continue;
            }
            if (n < 0 || n > 99) continue;
            nhv.aav(5, this.getClass().getName(), "removeOSGUIDsFromArray() : SFFile [" + String.valueOf(lqo2) + "] has an Illegal (used as Static) OS GUID = " + String.valueOf(sFGUID) + ", Removing from File-list.");
            iterator.remove();
        }
    }

    private List ugq() {
        ArrayList arrayList = ner.rzj();
        lqq.aaa(this.cbte, (FileFilter)new lrb("xml"), arrayList, true);
        for (lqo lqo2 : arrayList) {
            this.acp(lqo2);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void acp(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        if (document == null) {
            nhv.aav(5, this.getClass().getName(), "Could not parse SFFile[" + String.valueOf(lqo2) + "]. Document returned was NULL");
            return;
        }
        SFGUID sFGUID = this.bhya.aar(document);
        if (sFGUID == null) {
            nhv.aav(5, this.getClass().getName(), "Could not Find OSGUID");
            return;
        }
        int n = sFGUID.getObjectSpaceGUID();
        if (this.cbtc.containsKey(sFGUID)) {
            lqo lqo3 = (lqo)this.cbtc.get(sFGUID);
            if (lqo2.getName().equals(lqo3.getName())) {
                nhv.aav(3, this.getClass().getName(), "addFileToMapAndResolveConflicts() : OldFile [" + lqo3.getName() + "] and TheFile [" + lqo2.getName() + "] are the Same, and with same GUID. Not Touching TheFile.");
                return;
            }
        }
        if (n >= 100 && n <= 1123) {
            return;
        }
        if (n >= 0 && n <= 99) {
            return;
        }
        if (n >= 15000 && n <= 49999 && !this.cbtc.containsKey(sFGUID)) {
            this.cbtc.put(sFGUID, lqo2);
            return;
        }
        if (n >= 2000 && n <= 2999 || n >= 15000 && n <= 49999 && this.cbtc.containsKey(sFGUID)) {
            n = 15000;
            sFGUID = this.eec(n);
            if (this.cbtc.containsKey(sFGUID)) {
                ++this.cbtd;
                nhv.aav(0, this.getClass().getSimpleName(), "addFileToMapAndResolveConflicts() : Conflict for SFFile [" + String.valueOf(lqo2) + "], GUID " + String.valueOf(sFGUID));
            }
            while (true) {
                if (!this.cbtc.containsKey(sFGUID)) {
                    this.cbtc.put(sFGUID, lqo2);
                    this.aad(document, sFGUID);
                    lrr.aaa(document, lqo2);
                    return;
                }
                sFGUID = this.eec(++n);
            }
        }
        nhv.aav(5, this.getClass().getName(), "addFileToMapAndResolveConflicts() : TheFile [" + String.valueOf(lqo2) + "] has a MESSED UP GUID [" + n + "], so not writing new GUID for file");
    }

    private void aad(Document document, SFGUID sFGUID) {
        if (document != null) {
            Node node = lrq.aaa("ObjectSpaceGuid", document);
            if (node != null) {
                node = this.aau(node);
                node.setNodeValue(Integer.toString(sFGUID.getObjectSpaceGUID()));
            } else {
                nhv.aav(0, this.getClass().getName(), "No ObjectSpaceGuid node found.");
            }
        }
    }

    private Node aau(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            nhv.brk("SFXMLFileParser: Did not find SFInteger Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void acq(lqo lqo2) {
        int n;
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            // empty catch block
        }
        if (document == null) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Error");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Guid");
        int n2 = 15000;
        for (n = 0; n < nodeList.getLength(); ++n) {
            Node node = lqq.aau(nodeList.item(n));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(Integer.toString(n2));
            ++n2;
        }
        n = nodeList.getLength();
        nodeList = document.getElementsByTagName("LocalID");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = lqq.aau(nodeList.item(i));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(Integer.toString(n2));
            ++n2;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "reorganizeGuidsForObjectSpace() : Nr Of Guid Nodes = " + n + ", LocalIDs = " + nodeList.getLength());
        lrr.aaa(document, lqo2.getAbsolutePath());
    }
}

