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
import spenefett.util.SFGUID;

public class igv {
    private ktd na;
    private Map dGv = kvs.cgz();
    private int dGx = 0;
    private jtz iRY;

    public igv() {
        this.na = new ktd();
    }

    private SFGUID qB(int n2) {
        return lp.hR().aO(n2).aVQ();
    }

    public boolean aP(List list) {
        this.iRY = new jtz(hip.igT + "xml-files/objectspace/guid_fixed/");
        dkh.c(0, this.getClass().getName(), "Starting Resolving OS Conflicts");
        this.aR(list);
        List list2 = this.bED();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            this.af((jtz)list.get(i2));
        }
        dkh.c(0, this.getClass().getName(), "Finished Resolving OS Conflicts. Found [" + this.dGx + "] Conflicts");
        return false;
    }

    public void aQ(List list) {
        this.iRY = new jtz(hip.igT + "xml-files/objectspace/guid_fixed/");
        dkh.c(0, this.getClass().getName(), "Starting adding used OS GUIDs to List");
        this.aR(list);
        Set set = kvs.cgA();
        for (jtz jtz2 : list) {
            boolean bl2;
            Document document;
            block4: {
                document = null;
                try {
                    document = jqv.al(jtz2);
                }
                catch (kfc kfc2) {
                    dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
                    if (s) break block4;
                    throw new AssertionError();
                }
            }
            if (document == null) assert (false) : "Doc is null!";
            SFGUID sFGUID = this.na.n(document);
            if (sFGUID != null && (bl2 = set.add(sFGUID))) continue;
        }
        dkh.c(0, this.getClass().getName(), "Finished adding used OS GUIDs to List. Files = " + list.size() + ", OSGUIDs = " + set.size());
        bgk bgk2 = new bgk();
        bgk2.i(set);
    }

    private void aR(List list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID;
            jtz jtz2 = (jtz)iterator.next();
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            }
            if (document == null || (sFGUID = this.na.n(document)) == null) continue;
            int n2 = sFGUID.getObjectSpaceGUID();
            if (n2 >= 100 && n2 <= 1123) {
                int n3 = this.na.v(document);
                if (n3 == 1) {
                    iterator.remove();
                    continue;
                }
                if (n3 == -1) {
                    dkh.c(5, this.getClass().getSimpleName(), "removeReservedGUIDsFromList() : No Type found for file " + jtz2);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "removeOSGUIDsFromArray() : SFFile [" + jtz2 + "] is not Tile, but has GUID in Tile GUID range!");
                continue;
            }
            if (n2 < 0 || n2 > 99) continue;
            dkh.c(5, this.getClass().getName(), "removeOSGUIDsFromArray() : SFFile [" + jtz2 + "] has an Illegal (used as Static) OS GUID = " + sFGUID + ", Removing from File-list.");
            iterator.remove();
        }
    }

    private List bED() {
        ArrayList arrayList = kvs.cgy();
        kqo.a(this.iRY, (FileFilter)new fyp("xml"), arrayList, true);
        for (jtz jtz2 : arrayList) {
            this.af(jtz2);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void af(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        if (document == null) {
            dkh.c(5, this.getClass().getName(), "Could not parse SFFile[" + jtz2 + "]. Document returned was NULL");
            return;
        }
        SFGUID sFGUID = this.na.n(document);
        if (sFGUID == null) {
            dkh.c(5, this.getClass().getName(), "Could not Find OSGUID");
            return;
        }
        int n2 = sFGUID.getObjectSpaceGUID();
        if (this.dGv.containsKey(sFGUID)) {
            jtz jtz3 = (jtz)this.dGv.get(sFGUID);
            if (jtz2.getName().equals(jtz3.getName())) {
                dkh.c(3, this.getClass().getName(), "addFileToMapAndResolveConflicts() : OldFile [" + jtz3.getName() + "] and TheFile [" + jtz2.getName() + "] are the Same, and with same GUID. Not Touching TheFile.");
                return;
            }
        }
        if (n2 >= 100 && n2 <= 1123) {
            return;
        }
        if (n2 >= 0 && n2 <= 99) {
            return;
        }
        if (n2 >= 15000 && n2 <= 49999 && !this.dGv.containsKey(sFGUID)) {
            this.dGv.put(sFGUID, jtz2);
            return;
        }
        if (n2 >= 2000 && n2 <= 2999 || n2 >= 15000 && n2 <= 49999 && this.dGv.containsKey(sFGUID)) {
            n2 = 15000;
            sFGUID = this.qB(n2);
            if (this.dGv.containsKey(sFGUID)) {
                ++this.dGx;
                dkh.c(0, this.getClass().getSimpleName(), "addFileToMapAndResolveConflicts() : Conflict for SFFile [" + jtz2 + "], GUID " + sFGUID);
            }
            while (true) {
                if (!this.dGv.containsKey(sFGUID)) {
                    this.dGv.put(sFGUID, jtz2);
                    this.d(document, sFGUID);
                    gbw.b(document, jtz2);
                    return;
                }
                sFGUID = this.qB(++n2);
            }
        }
        dkh.c(5, this.getClass().getName(), "addFileToMapAndResolveConflicts() : TheFile [" + jtz2 + "] has a MESSED UP GUID [" + n2 + "], so not writing new GUID for file");
    }

    private void d(Document document, SFGUID sFGUID) {
        if (document != null) {
            Node node = jqv.c("ObjectSpaceGuid", document);
            if (node != null) {
                node = this.bm(node);
                node.setNodeValue(Integer.toString(sFGUID.getObjectSpaceGUID()));
            } else {
                dkh.c(0, this.getClass().getName(), "No ObjectSpaceGuid node found.");
            }
        }
    }

    private Node bm(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            dkh.print("SFXMLFileParser: Did not find SFInteger Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    public void ag(jtz jtz2) {
        int n2;
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        if (document == null) {
            dkh.c(5, this.getClass().getName(), "Document Parse Error");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Guid");
        int n3 = 15000;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            Node node = kqo.bm(nodeList.item(n2));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(Integer.toString(n3));
            ++n3;
        }
        n2 = nodeList.getLength();
        nodeList = document.getElementsByTagName("LocalID");
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = kqo.bm(nodeList.item(i2));
            if (node == null) {
                assert (false);
                return;
            }
            node.setNodeValue(Integer.toString(n3));
            ++n3;
        }
        dkh.c(0, this.getClass().getSimpleName(), "reorganizeGuidsForObjectSpace() : Nr Of Guid Nodes = " + n2 + ", LocalIDs = " + nodeList.getLength());
        gbw.p(document, jtz2.getAbsolutePath());
    }
}

