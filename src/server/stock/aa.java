// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;

public class aa {
    private String av = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private String aw = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}_water";
    private String ax = "water_level";
    private String ay = "_waterplain_coast";
    private String az = "_surf";
    private String aA = "water_level_textured";
    private Node aB = null;
    private hjh aC = new hjh(SFGUID.DUMMY_GUID);
    protected krm aD = new krm();
    private int aE = 0;

    public void a(jtz jtz2) {
        if (!jtz2.isDirectory()) {
            dkh.c(5, this.getClass().getName(), "addCoastalPlanes() : SFFile [" + jtz2 + "] is not a directory!");
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList2, true);
        for (jtz jtz3 : arrayList2) {
            if (!this.d(jtz3)) continue;
            this.f(jtz3);
        }
    }

    public void b(jtz jtz2) {
        if (!jtz2.isDirectory()) {
            dkh.c(5, this.getClass().getName(), "setSeaTerrainTileWaterMeshType() : SFFile [" + jtz2 + "] is not a directory!");
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList2, true);
        for (jtz jtz3 : arrayList2) {
            if (!this.d(jtz3)) continue;
            this.g(jtz3);
        }
    }

    public void c(jtz jtz2) {
        if (!jtz2.isDirectory()) {
            dkh.c(5, this.getClass().getName(), "addCoastalPlanes() : SFFile [" + jtz2 + "] is not a directory!");
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList2, true);
        for (jtz jtz3 : arrayList2) {
            if (!this.d(jtz3)) continue;
            this.e(jtz3);
        }
    }

    private boolean d(jtz jtz2) {
        String string = kqo.qR(jtz2.getName());
        return Pattern.matches(this.av, string);
    }

    private Node e(jtz jtz2) {
        Object object;
        Object object2;
        Object object3;
        if (jtz2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + jtz2 + "]. Exception = \n" + kfc2);
            return null;
        }
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + jtz2 + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return null;
        }
        if (!node.hasChildNodes()) {
            return null;
        }
        NodeList nodeList = node.getChildNodes();
        kof kof2 = null;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            if (nodeList.item(i2).getNodeType() == 3 || nodeList.item(i2).getNodeType() == 8) continue;
            object3 = this.aC.cg(nodeList.item(i2));
            if (object3 == null) {
                dkh.c(0, this.getClass().getName(), "traverseNodes() : Returned Object is null for Node = " + nodeList.item(i2));
                continue;
            }
            if (!(object3 instanceof izh)) continue;
            dkh.c(0, this.getClass().getName(), "traverseNodes() : Got MeshObject " + object3);
            object2 = ((izh)object3).getObjectDescriptionFilename();
            object2 = kqo.qR((String)object2);
            object2 = ((String)object2).toLowerCase();
            if (Pattern.matches("terrain_" + this.av, (CharSequence)object2)) {
                jtz jtz3;
                dkh.c(0, this.getClass().getName(), "addNewNode() : Matched [" + (String)object2 + "]");
                object = new jtz(hip.igT + "/" + "xml/" + "terrain" + "/" + (String)object2 + "_waterplain_coast.xml");
                if (((File)object).exists()) {
                    bl2 = true;
                    bl4 = true;
                }
                if ((jtz3 = new jtz(hip.igT + "/" + "xml/" + "terrain" + "/" + (String)object2 + "_surf.xml")).exists()) {
                    bl3 = true;
                    bl4 = true;
                }
                kof2 = (izh)object3;
                continue;
            }
            if (((String)object2).contains(this.ax)) {
                bl4 = true;
                document.getDocumentElement().removeChild(nodeList.item(i2));
                continue;
            }
            if (((String)object2).contains(this.ay)) {
                bl4 = true;
                document.getDocumentElement().removeChild(nodeList.item(i2));
                continue;
            }
            if (!((String)object2).contains(this.az)) continue;
            bl4 = true;
            document.getDocumentElement().removeChild(nodeList.item(i2));
        }
        if (bl2) {
            String string = kqo.qR(jtz2.getName());
            string = string.toLowerCase();
            string = "terrain/terrain_" + string + "_waterplain_coast.xml";
            dkh.c(0, this.getClass().getName(), "addNewNode() : NewOSName = " + string);
            if (kof2 == null) {
                dkh.c(0, "SFObjectSpaceManipulator", "addCoastalPlaneNode(): TileMesh = null");
                assert (false);
                return null;
            }
            kof2.setObjectDescriptionFilename(string);
            kof2.setObjectType(5);
            object3 = new SFGUID(0, 0, 47);
            kof2.setGUID((SFGUID)object3);
            object2 = this.aD.a(document, (izh)kof2, false);
            object = jqv.f("DescriptionFilename", (Node)object2);
            if (object == null) {
                dkh.c(5, this.getClass().getName(), "addNewNode() : Could not create new Node!");
                assert (false);
                return null;
            }
            node.appendChild((Node)object2);
        }
        if (bl3) {
            String string = kqo.qR(jtz2.getName());
            string = string.toLowerCase();
            string = "terrain/terrain_" + string + "_surf.xml";
            dkh.c(0, this.getClass().getName(), "addNewNode() : NewOSName = " + string);
            if (kof2 == null) {
                dkh.c(0, "SFObjectSpaceManipulator", "addCoastalPlaneNode(): TileMesh = null");
                assert (false);
                return null;
            }
            kof2.setObjectDescriptionFilename(string);
            kof2.setObjectType(5);
            object3 = new SFGUID(0, 0, 48);
            kof2.setGUID((SFGUID)object3);
            object2 = this.aD.a(document, (izh)kof2, false);
            object = jqv.f("DescriptionFilename", (Node)object2);
            if (object == null) {
                dkh.c(5, this.getClass().getName(), "addNewNode() : Could not create new Node!");
                assert (false);
                return null;
            }
            node.appendChild((Node)object2);
            dkh.c(0, this.getClass().getSimpleName(), "addCoastalPlaneNode() Adding Surf: = " + string);
        }
        if (bl4) {
            gbw.b(document, jtz2);
        }
        return null;
    }

    private Node f(jtz jtz2) {
        dkh.c(0, this.getClass().getName(), "setTileMeshType() : here");
        if (jtz2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + jtz2 + "]. Exception = \n" + kfc2);
            return null;
        }
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + jtz2 + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return null;
        }
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            kof kof2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                if (nodeList.item(i2).getNodeType() == 3 || nodeList.item(i2).getNodeType() == 8) continue;
                kof kof3 = this.aC.cg(nodeList.item(i2));
                if (kof3 == null) {
                    dkh.c(0, this.getClass().getName(), "traverseNodes() : Returned Object is null for Node = " + nodeList.item(i2));
                    continue;
                }
                if (!(kof3 instanceof izh)) continue;
                dkh.c(0, this.getClass().getName(), "traverseNodes() : Got MeshObject " + kof3);
                String string = ((izh)kof3).getObjectDescriptionFilename();
                string = kqo.qR(string);
                string = string.toLowerCase();
                if (!Pattern.matches("terrain_" + this.av, string)) continue;
                dkh.c(0, this.getClass().getName(), "addNewNode() : Matched [" + string + "]");
                kof2 = (izh)kof3;
                document.getDocumentElement().removeChild(nodeList.item(i2));
            }
            if (kof2 == null) {
                dkh.c(5, this.getClass().getName(), "traverseNodes() : Found no Tile for " + jtz2);
                return null;
            }
            kof2.setObjectType(24);
            Element element = this.aD.a(document, (izh)kof2, false);
            node.appendChild(element);
            gbw.b(document, jtz2);
            dkh.c(0, this.getClass().getName(), "setTileMeshType() : Wrote TerrinTile Mesh Type for SFFile [" + jtz2 + "]");
        }
        return null;
    }

    private Node g(jtz jtz2) {
        dkh.c(0, this.getClass().getName(), "setSeaTileWaterMeshType() : here");
        if (jtz2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + jtz2 + "]. Exception = \n" + kfc2);
            return null;
        }
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + jtz2 + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return null;
        }
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            kof kof2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                if (nodeList.item(i2).getNodeType() == 3 || nodeList.item(i2).getNodeType() == 8) continue;
                kof kof3 = this.aC.cg(nodeList.item(i2));
                if (kof3 == null) {
                    dkh.c(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Returned Object is null for Node = " + nodeList.item(i2));
                    continue;
                }
                if (!(kof3 instanceof izh)) continue;
                dkh.c(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Got MeshObject " + kof3);
                String string = ((izh)kof3).getObjectDescriptionFilename();
                string = kqo.qR(string);
                string = string.toLowerCase();
                if (!string.equalsIgnoreCase(this.aA)) continue;
                dkh.c(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Matched [" + string + "]");
                kof2 = (izh)kof3;
                document.getDocumentElement().removeChild(nodeList.item(i2));
            }
            if (kof2 == null) {
                dkh.c(5, this.getClass().getName(), "setSeaTileWaterMeshType() : Found no Tile for " + jtz2);
                return null;
            }
            kof2.setObjectType(5);
            Element element = this.aD.a(document, (izh)kof2, false);
            node.appendChild(element);
            gbw.b(document, jtz2);
            dkh.c(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Wrote TerrinTile Mesh Type for SFFile [" + jtz2 + "]");
        }
        return null;
    }

    public void h(jtz jtz2) {
        this.aE = 0;
        if (!jtz2.isDirectory()) {
            dkh.c(5, this.getClass().getName(), "addOSTypeNodes() : SFFile [" + jtz2 + "] is not a directory!");
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        kqo.a(jtz2, (FileFilter)new fyp("xml"), arrayList2, true);
        for (jtz jtz3 : arrayList2) {
            if (!this.d(jtz3)) continue;
            this.i(jtz3);
        }
        dkh.c(0, this.getClass().getSimpleName(), "addOSTypeNodes() : Fixed [" + this.aE + "] files.");
    }

    public boolean i(jtz jtz2) {
        if (jtz2.isDirectory()) {
            return false;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + jtz2 + "]. Exception = \n" + kfc2);
            return false;
        }
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + jtz2 + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return false;
        }
        cuj cuj2 = new cuj();
        Node node2 = jqv.f("ObjectSpaceType", node);
        if (node2 != null) {
            dkh.c(5, this.getClass().getSimpleName(), "addOSTypeNode() : OSType Node already exists for SFFile [" + jtz2 + "]. Not adding.");
            return false;
        }
        if (this.d(jtz2)) {
            dkh.c(0, this.getClass().getSimpleName(), "addOSTypeNode() : SFFile [" + jtz2 + "] is TileOS. Setting Correct Type");
            node.appendChild(cuj2.c(document, 1, "ObjectSpaceType"));
        } else {
            node.appendChild(cuj2.c(document, 0, "ObjectSpaceType"));
        }
        ++this.aE;
        gbw.b(document, jtz2);
        return true;
    }
}

