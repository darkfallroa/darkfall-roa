// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class kuq {
    private static final hhc hLo = new hhc(0, 1, 0);

    public void qY(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, hLo);
            NodeList nodeList = document.getElementsByTagName("SFCollisionSchemeInfo");
            if (nodeList.getLength() == 0) {
                // empty if block
            }
            Map map2 = hsj.bwj();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    gbo gbo2 = this.eI(nodeList.item(i2));
                    if (map2.containsKey(gbo2.ev)) {
                        throw new iyg("SFCollisionSchemeInfo for meshfile '" + gbo2.ev + "' already exists in map.");
                    }
                    map2.put(gbo2.ev, gbo2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of SFCollisionSchemeInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void qZ(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, hLo);
            NodeList nodeList = document.getElementsByTagName("SFCollisionSchemeInfo");
            if (nodeList.getLength() == 0) {
                // empty if block
            }
            Map map2 = hsj.bwk();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    gax gax2 = this.eJ(nodeList.item(i2));
                    if (map2.containsKey(gax2.ev)) {
                        throw new iyg("SFCollisionSchemeInfoMonster for meshfile '" + gax2.ev + "' already exists in map.");
                    }
                    map2.put(gax2.ev, gax2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of SFCollisionSchemeInfoMonster " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private gbo eI(Node node) {
        Node node2 = jqv.i("SFMeshFileName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFMeshFileName' has invalid value.");
        }
        gbo gbo2 = new gbo();
        gbo2.ev = string;
        List list = jqv.h("SFCollisionSchemeMapping", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFCollisionSchemeMapping' nodes found for meshfile '" + string + "'");
        }
        ble[] bleArray = new ble[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                ble ble2 = this.eL((Node)list.get(i2));
                assert (bleArray[ble2.cl] == null);
                bleArray[ble2.cl] = ble2;
                if (!ble2.cCJ) continue;
                if (gbo2.hcP != null) {
                    throw new iyg("CollisionSchemeInfo contains more than one default schemes.");
                }
                gbo2.hcP = ble2;
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of collisionschememapping " + i2 + " failed for meshfile '" + string + "'", iyg2);
            }
        }
        if (gbo2.hcP == null) {
            throw new iyg("CollisionSchemeInfo does not contain a default scheme.");
        }
        gbo2.hcO = bleArray;
        return gbo2;
    }

    private gax eJ(Node node) {
        String string = jqv.e(node, "MeshFileName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'MeshFileName' has invalid value.");
        }
        gax gax2 = new gax();
        gax2.ev = string;
        List list = jqv.h("SFCollisionSchemeMapping", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFCollisionSchemeMapping' nodes found for meshfile '" + string + "'");
        }
        far[] farArray = new far[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                farArray[i2] = this.eK((Node)list.get(i2));
                if (!farArray[i2].cCJ) continue;
                if (gax2.hcg != null) {
                    throw new iyg("CollisionSchemeInfo contains more than one default schemes.");
                }
                gax2.hcg = farArray[i2];
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of collisionschememappingmonster " + i2 + " failed for meshfile '" + string + "'", iyg2);
            }
        }
        if (gax2.hcg == null) {
            throw new iyg("CollisionSchemeInfoMonster does not contain a default scheme.");
        }
        gax2.hcd = farArray;
        return gax2;
    }

    private far eK(Node node) {
        boolean bl2 = jqv.h(node, "DefaultScheme");
        Node node2 = jqv.i("SFStaticCollisionSchemeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFStaticCollisionSchemeName' has invalid value.");
        }
        node2 = jqv.i("SFDynamicCollisionSchemeName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFDynamicCollisionSchemeName' has invalid value.");
        }
        far far2 = new far();
        far2.cCJ = bl2;
        far2.cl = far2.cCJ ? 1 : 2;
        far2.cCK = string;
        far2.cCL = string2;
        return far2;
    }

    private ble eL(Node node) {
        int n2 = jqv.f(node, "SchemeID");
        if (n2 < 0) {
            throw new fwd("Node 'SFCollisionSchemeID' has invalid value.");
        }
        boolean bl2 = jqv.h(node, "DefaultScheme");
        Node node2 = jqv.i("SFModeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeName' has invalid value.");
        }
        int n3 = bwm.ez(string);
        if (n3 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFModeValueName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n4 = bwm.o(n3, string2);
        if (n4 <= 0) {
            throw new fwd("ModeValueName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFStaticCollisionSchemeName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFStaticCollisionSchemeName' has invalid value.");
        }
        node2 = jqv.i("SFDynamicCollisionSchemeName", node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFDynamicCollisionSchemeName' has invalid value.");
        }
        ble ble2 = new ble();
        ble2.cl = n2;
        ble2.cCJ = bl2;
        ble2.JK = n3;
        ble2.NF = n4;
        ble2.cCK = string3;
        ble2.cCL = string4;
        return ble2;
    }
}

