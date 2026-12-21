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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class pxd {
    private String axy = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private String cbsj = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}_water";
    private String cbsk = "water_level";
    private String cbsl = "_waterplain_coast";
    private String cbsm = "_surf";
    private String cbsn = "water_level_textured";
    private Node cbso = null;
    private lum bhwn = new lum(SFGUID.DUMMY_GUID);
    protected lwk bihc = new lwk();
    private int cbsp = 0;

    public void acf(lqo lqo2) {
        if (!lqo2.isDirectory()) {
            nhv.aav(5, this.getClass().getName(), "addCoastalPlanes() : SFFile [" + String.valueOf(lqo2) + "] is not a directory!");
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList2, true);
        for (lqo lqo3 : arrayList2) {
            if (!this.abf(lqo3)) continue;
            this.acj(lqo3);
        }
    }

    public void acg(lqo lqo2) {
        if (!lqo2.isDirectory()) {
            nhv.aav(5, this.getClass().getName(), "setSeaTerrainTileWaterMeshType() : SFFile [" + String.valueOf(lqo2) + "] is not a directory!");
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList2, true);
        for (lqo lqo3 : arrayList2) {
            if (!this.abf(lqo3)) continue;
            this.ack(lqo3);
        }
    }

    public void ach(lqo lqo2) {
        if (!lqo2.isDirectory()) {
            nhv.aav(5, this.getClass().getName(), "addCoastalPlanes() : SFFile [" + String.valueOf(lqo2) + "] is not a directory!");
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList2, true);
        for (lqo lqo3 : arrayList2) {
            if (!this.abf(lqo3)) continue;
            this.aci(lqo3);
        }
    }

    private boolean abf(lqo lqo2) {
        String string = lqq.bfj(lqo2.getName());
        return Pattern.matches(this.axy, string);
    }

    private Node aci(lqo lqo2) {
        Object object;
        Object object2;
        Object object3;
        if (lqo2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + String.valueOf(lqo2) + "]. Exception = \n" + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + String.valueOf(lqo2) + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return null;
        }
        if (!node.hasChildNodes()) {
            return null;
        }
        NodeList nodeList = node.getChildNodes();
        SFObject sFObject = null;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            if (nodeList.item(i).getNodeType() == 3 || nodeList.item(i).getNodeType() == 8) continue;
            object3 = this.bhwn.aeq(nodeList.item(i));
            if (object3 == null) {
                nhv.aav(0, this.getClass().getName(), "traverseNodes() : Returned Object is null for Node = " + String.valueOf(nodeList.item(i)));
                continue;
            }
            if (!(object3 instanceof duw)) continue;
            nhv.aav(0, this.getClass().getName(), "traverseNodes() : Got MeshObject " + String.valueOf(object3));
            object2 = ((duw)object3).getObjectDescriptionFilename();
            object2 = lqq.bfj((String)object2);
            object2 = ((String)object2).toLowerCase();
            if (Pattern.matches("terrain_" + this.axy, (CharSequence)object2)) {
                lqo lqo3;
                nhv.aav(0, this.getClass().getName(), "addNewNode() : Matched [" + (String)object2 + "]");
                object = new lqo(SFDarkfallConfig.bprh + "/xml/terrain/" + (String)object2 + "_waterplain_coast.xml");
                if (((File)object).exists()) {
                    bl = true;
                    bl3 = true;
                }
                if ((lqo3 = new lqo(SFDarkfallConfig.bprh + "/xml/terrain/" + (String)object2 + "_surf.xml")).exists()) {
                    bl2 = true;
                    bl3 = true;
                }
                sFObject = (duw)object3;
                continue;
            }
            if (((String)object2).contains(this.cbsk)) {
                bl3 = true;
                document.getDocumentElement().removeChild(nodeList.item(i));
                continue;
            }
            if (((String)object2).contains(this.cbsl)) {
                bl3 = true;
                document.getDocumentElement().removeChild(nodeList.item(i));
                continue;
            }
            if (!((String)object2).contains(this.cbsm)) continue;
            bl3 = true;
            document.getDocumentElement().removeChild(nodeList.item(i));
        }
        if (bl) {
            Object object4 = lqq.bfj(lqo2.getName());
            object4 = ((String)object4).toLowerCase();
            object4 = "terrain/terrain_" + (String)object4 + "_waterplain_coast.xml";
            nhv.aav(0, this.getClass().getName(), "addNewNode() : NewOSName = " + (String)object4);
            if (sFObject == null) {
                nhv.aav(0, "SFObjectSpaceManipulator", "addCoastalPlaneNode(): TileMesh = null");
                assert (false);
                return null;
            }
            sFObject.setObjectDescriptionFilename((String)object4);
            sFObject.setObjectType(5);
            object3 = new SFGUID(0, 0, 47);
            sFObject.setGUID((SFGUID)object3);
            object2 = this.bihc.aaa(document, (duw)sFObject, false);
            object = lrq.aaa("DescriptionFilename", (Node)object2);
            if (object == null) {
                nhv.aav(5, this.getClass().getName(), "addNewNode() : Could not create new Node!");
                assert (false);
                return null;
            }
            node.appendChild((Node)object2);
        }
        if (bl2) {
            Object object5 = lqq.bfj(lqo2.getName());
            object5 = ((String)object5).toLowerCase();
            object5 = "terrain/terrain_" + (String)object5 + "_surf.xml";
            nhv.aav(0, this.getClass().getName(), "addNewNode() : NewOSName = " + (String)object5);
            if (sFObject == null) {
                nhv.aav(0, "SFObjectSpaceManipulator", "addCoastalPlaneNode(): TileMesh = null");
                assert (false);
                return null;
            }
            sFObject.setObjectDescriptionFilename((String)object5);
            sFObject.setObjectType(5);
            object3 = new SFGUID(0, 0, 48);
            sFObject.setGUID((SFGUID)object3);
            object2 = this.bihc.aaa(document, (duw)sFObject, false);
            object = lrq.aaa("DescriptionFilename", (Node)object2);
            if (object == null) {
                nhv.aav(5, this.getClass().getName(), "addNewNode() : Could not create new Node!");
                assert (false);
                return null;
            }
            node.appendChild((Node)object2);
            nhv.aav(0, this.getClass().getSimpleName(), "addCoastalPlaneNode() Adding Surf: = " + (String)object5);
        }
        if (bl3) {
            lrr.aaa(document, lqo2);
        }
        return null;
    }

    private Node acj(lqo lqo2) {
        nhv.aav(0, this.getClass().getName(), "setTileMeshType() : here");
        if (lqo2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + String.valueOf(lqo2) + "]. Exception = \n" + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + String.valueOf(lqo2) + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return null;
        }
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            SFObject sFObject = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                if (nodeList.item(i).getNodeType() == 3 || nodeList.item(i).getNodeType() == 8) continue;
                SFObject sFObject2 = this.bhwn.aeq(nodeList.item(i));
                if (sFObject2 == null) {
                    nhv.aav(0, this.getClass().getName(), "traverseNodes() : Returned Object is null for Node = " + String.valueOf(nodeList.item(i)));
                    continue;
                }
                if (!(sFObject2 instanceof duw)) continue;
                nhv.aav(0, this.getClass().getName(), "traverseNodes() : Got MeshObject " + String.valueOf(sFObject2));
                String string = ((duw)sFObject2).getObjectDescriptionFilename();
                string = lqq.bfj(string);
                string = string.toLowerCase();
                if (!Pattern.matches("terrain_" + this.axy, string)) continue;
                nhv.aav(0, this.getClass().getName(), "addNewNode() : Matched [" + string + "]");
                sFObject = (duw)sFObject2;
                document.getDocumentElement().removeChild(nodeList.item(i));
            }
            if (sFObject == null) {
                nhv.aav(5, this.getClass().getName(), "traverseNodes() : Found no Tile for " + String.valueOf(lqo2));
                return null;
            }
            sFObject.setObjectType(24);
            Element element = this.bihc.aaa(document, (duw)sFObject, false);
            node.appendChild(element);
            lrr.aaa(document, lqo2);
            nhv.aav(0, this.getClass().getName(), "setTileMeshType() : Wrote TerrinTile Mesh Type for SFFile [" + String.valueOf(lqo2) + "]");
        }
        return null;
    }

    private Node ack(lqo lqo2) {
        nhv.aav(0, this.getClass().getName(), "setSeaTileWaterMeshType() : here");
        if (lqo2.isDirectory()) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + String.valueOf(lqo2) + "]. Exception = \n" + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + String.valueOf(lqo2) + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return null;
        }
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            SFObject sFObject = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                if (nodeList.item(i).getNodeType() == 3 || nodeList.item(i).getNodeType() == 8) continue;
                SFObject sFObject2 = this.bhwn.aeq(nodeList.item(i));
                if (sFObject2 == null) {
                    nhv.aav(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Returned Object is null for Node = " + String.valueOf(nodeList.item(i)));
                    continue;
                }
                if (!(sFObject2 instanceof duw)) continue;
                nhv.aav(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Got MeshObject " + String.valueOf(sFObject2));
                String string = ((duw)sFObject2).getObjectDescriptionFilename();
                string = lqq.bfj(string);
                string = string.toLowerCase();
                if (!string.equalsIgnoreCase(this.cbsn)) continue;
                nhv.aav(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Matched [" + string + "]");
                sFObject = (duw)sFObject2;
                document.getDocumentElement().removeChild(nodeList.item(i));
            }
            if (sFObject == null) {
                nhv.aav(5, this.getClass().getName(), "setSeaTileWaterMeshType() : Found no Tile for " + String.valueOf(lqo2));
                return null;
            }
            sFObject.setObjectType(5);
            Element element = this.bihc.aaa(document, (duw)sFObject, false);
            node.appendChild(element);
            lrr.aaa(document, lqo2);
            nhv.aav(0, this.getClass().getName(), "setSeaTileWaterMeshType() : Wrote TerrinTile Mesh Type for SFFile [" + String.valueOf(lqo2) + "]");
        }
        return null;
    }

    public void acl(lqo lqo2) {
        this.cbsp = 0;
        if (!lqo2.isDirectory()) {
            nhv.aav(5, this.getClass().getName(), "addOSTypeNodes() : SFFile [" + String.valueOf(lqo2) + "] is not a directory!");
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        lqq.aaa(lqo2, (FileFilter)new lrb("xml"), arrayList2, true);
        for (lqo lqo3 : arrayList2) {
            if (!this.abf(lqo3)) continue;
            this.acm(lqo3);
        }
        nhv.aav(0, this.getClass().getSimpleName(), "addOSTypeNodes() : Fixed [" + this.cbsp + "] files.");
    }

    public boolean acm(lqo lqo2) {
        if (lqo2.isDirectory()) {
            return false;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "isTileOS() : Could not Parse SFFile [" + String.valueOf(lqo2) + "]. Exception = \n" + String.valueOf(acn2));
            return false;
        }
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + String.valueOf(lqo2) + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return false;
        }
        lrs lrs2 = new lrs();
        Node node2 = lrq.aaa("ObjectSpaceType", node);
        if (node2 != null) {
            nhv.aav(5, this.getClass().getSimpleName(), "addOSTypeNode() : OSType Node already exists for SFFile [" + String.valueOf(lqo2) + "]. Not adding.");
            return false;
        }
        if (this.abf(lqo2)) {
            nhv.aav(0, this.getClass().getSimpleName(), "addOSTypeNode() : SFFile [" + String.valueOf(lqo2) + "] is TileOS. Setting Correct Type");
            node.appendChild(lrs2.aaa(document, 1, "ObjectSpaceType"));
        } else {
            node.appendChild(lrs2.aaa(document, 0, "ObjectSpaceType"));
        }
        ++this.cbsp;
        lrr.aaa(document, lqo2);
        return true;
    }
}

