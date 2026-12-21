// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.util.SFGamelogicInfo;

public class lwz {
    private static final nmk bijj = new nmk(0, 1, 0);

    public void bjm(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijj);
            NodeList nodeList = document.getElementsByTagName("SFCollisionSchemeInfo");
            if (nodeList.getLength() == 0) {
                // empty if block
            }
            Map map2 = SFGamelogicInfo.scx();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    ddm ddm2 = this.ahn(nodeList.item(i));
                    if (map2.containsKey(ddm2.qno)) {
                        throw new acf("SFCollisionSchemeInfo for meshfile '" + ddm2.qno + "' already exists in map.");
                    }
                    map2.put(ddm2.qno, ddm2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of SFCollisionSchemeInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void bjn(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijj);
            NodeList nodeList = document.getElementsByTagName("SFCollisionSchemeInfo");
            if (nodeList.getLength() == 0) {
                // empty if block
            }
            Map map2 = SFGamelogicInfo.scy();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    ddn ddn2 = this.aho(nodeList.item(i));
                    if (map2.containsKey(ddn2.qno)) {
                        throw new acf("SFCollisionSchemeInfoMonster for meshfile '" + ddn2.qno + "' already exists in map.");
                    }
                    map2.put(ddn2.qno, ddn2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of SFCollisionSchemeInfoMonster " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private ddm ahn(Node node) {
        Node node2 = lrq.aad("SFMeshFileName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFMeshFileName' has invalid value.");
        }
        ddm ddm2 = new ddm();
        ddm2.qno = string;
        List list = lrq.aac("SFCollisionSchemeMapping", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFCollisionSchemeMapping' nodes found for meshfile '" + string + "'");
        }
        ddo[] ddoArray = new ddo[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                ddo ddo2 = this.ahq((Node)list.get(i));
                assert (ddoArray[ddo2.grs] == null);
                ddoArray[ddo2.grs] = ddo2;
                if (!ddo2.twn) continue;
                if (ddm2.twk != null) {
                    throw new acf("CollisionSchemeInfo contains more than one default schemes.");
                }
                ddm2.twk = ddo2;
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of collisionschememapping " + i + " failed for meshfile '" + string + "'", acf2);
            }
        }
        if (ddm2.twk == null) {
            throw new acf("CollisionSchemeInfo does not contain a default scheme.");
        }
        ddm2.twh = ddoArray;
        return ddm2;
    }

    private ddn aho(Node node) {
        String string = lrq.aaa(node, "MeshFileName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'MeshFileName' has invalid value.");
        }
        ddn ddn2 = new ddn();
        ddn2.qno = string;
        List list = lrq.aac("SFCollisionSchemeMapping", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFCollisionSchemeMapping' nodes found for meshfile '" + string + "'");
        }
        ddp[] ddpArray = new ddp[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                ddpArray[i] = this.ahp((Node)list.get(i));
                if (!ddpArray[i].twn) continue;
                if (ddn2.twm != null) {
                    throw new acf("CollisionSchemeInfo contains more than one default schemes.");
                }
                ddn2.twm = ddpArray[i];
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of collisionschememappingmonster " + i + " failed for meshfile '" + string + "'", acf2);
            }
        }
        if (ddn2.twm == null) {
            throw new acf("CollisionSchemeInfoMonster does not contain a default scheme.");
        }
        ddn2.twl = ddpArray;
        return ddn2;
    }

    private ddp ahp(Node node) {
        boolean bl = lrq.aad(node, "DefaultScheme");
        Node node2 = lrq.aad("SFStaticCollisionSchemeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFStaticCollisionSchemeName' has invalid value.");
        }
        node2 = lrq.aad("SFDynamicCollisionSchemeName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFDynamicCollisionSchemeName' has invalid value.");
        }
        ddp ddp2 = new ddp();
        ddp2.twn = bl;
        ddp2.grs = ddp2.twn ? 1 : 2;
        ddp2.two = string;
        ddp2.twp = string2;
        return ddp2;
    }

    private ddo ahq(Node node) {
        int n = lrq.aab(node, "SchemeID");
        if (n < 0) {
            throw new aci("Node 'SFCollisionSchemeID' has invalid value.");
        }
        boolean bl = lrq.aad(node, "DefaultScheme");
        Node node2 = lrq.aad("SFModeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.ann(string);
        if (n2 <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFModeValueName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n3 = SFObjectStateConstants.aaj(n2, string2);
        if (n3 <= 0) {
            throw new aci("ModeValueName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFStaticCollisionSchemeName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFStaticCollisionSchemeName' has invalid value.");
        }
        node2 = lrq.aad("SFDynamicCollisionSchemeName", node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFDynamicCollisionSchemeName' has invalid value.");
        }
        ddo ddo2 = new ddo();
        ddo2.grs = n;
        ddo2.twn = bl;
        ddo2.hdp = n2;
        ddo2.hdt = n3;
        ddo2.two = string3;
        ddo2.twp = string4;
        return ddo2;
    }
}

