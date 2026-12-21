// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class luo {
    private SFIOManager beml = null;
    private final nmk bibm = new nmk(0, 1);
    private ltu bibn;
    private lum bhwn;
    private String bibo = "xml-files/objectspace/";
    private SFGUID pdx = null;
    private boolean bibp = false;
    private dep ewf = null;
    private final boolean bibq = false;
    private nga aafr = null;
    private boolean bibr = false;
    private lug bibs;
    private final String bibt = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private final String bibu = "terrain_";
    private SFGUID aagg = null;
    private final String[] bibv = new String[]{"sidewalks_human_capital", "human_castlewall_", "water_level", "waterplain", "waterplane", "moat", "pond", "lake", "capital_sidewalks_", "capital_wall", "river", "waterfall", "mahirim_capital_logs", "mahirim_capital_bridges", "mahirim_capital_formwork", "mahirim_capital_towers", "mahirim_moontower"};
    private boolean bibw;
    private boolean bibx;
    private boolean biby;
    private boolean bibz;
    private boolean bibk;

    public luo() {
        this.bibo = this.bibo.toLowerCase();
    }

    public void aab(SFIOManager sFIOManager) {
        this.beml = sFIOManager;
        if (this.beml != null) {
            this.ewf = this.beml.qma();
        }
    }

    private SFGUID ajh(int n, int n2) {
        assert (this.aafr != null) : "GUIDServer is null!";
        if (n != this.aafr.sbk().getObjectSpaceGUID()) assert (false) : "This is OS [" + this.aafr.sbk().getObjectSpaceGUID() + "], Trying to create GUID for OS [" + n + "]";
        return this.aafr.dlu(n2);
    }

    private void azw(SFGUID sFGUID) {
        assert (this.aafr != null) : "GUIDServer is null!";
        if (sFGUID.getObjectSpaceGUID() != this.aafr.sbk().getObjectSpaceGUID()) {
            // empty if block
        }
        this.aafr.azw(sFGUID);
    }

    private SFGUID azx(SFGUID sFGUID) {
        assert (this.aafr != null) : "GUIDServer is null!";
        return ngb.sbn().ajt(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).azx(sFGUID);
    }

    private final boolean blo(SFGUID sFGUID) {
        assert (this.aafr != null) : "GUIDServer is null!";
        return this.aafr.blo(sFGUID);
    }

    public void bik(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/objectspace/" + string);
        }
        catch (acn acn2) {
            return;
        }
        this.aaj(document, string);
        this.aafr = null;
        SFWorldbuilderGlobals.syh();
    }

    private void aaj(Document document, String string) {
        boolean bl;
        assert (this.beml != null) : "Cannot Load OS if IOModuleManager is null!";
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            assert (false);
            return;
        }
        Map map2 = null;
        nmk nmk2 = lrq.aab(document);
        if (!this.bibm.aab(nmk2)) assert (false);
        int n = 0;
        String string2 = "ObjectSpaceType";
        Node node2 = lrq.aaa(string2, node);
        if (node2 != null) {
            n = lrq.abd(node2);
        }
        if (n == 3 && !SFDarkfallConfig.bpli) {
            return;
        }
        node2 = lrq.aaa("ObjectSpaceGuid", node);
        if (node2 != null) {
            int bl2 = lrq.abd(node2);
            this.aafr = n == 8 && SFDarkfallConfig.sah() ? ngb.sbn().ajt(7000, bl2) : (n == 9 && SFDarkfallConfig.sah() || n == 15 && SFDarkfallConfig.sah() ? ngb.sbn().ajt(1024, bl2) : ngb.sbn().dwy(bl2));
            this.pdx = this.ajh(bl2, 0);
            if (this.blo(this.pdx) && this.dlx(n) && n != 9) {
                return;
            }
        } else assert (false);
        boolean bl3 = true;
        node2 = lrq.aaa("Active", node);
        if (node2 != null) {
            bl = lrq.abf(node2);
        }
        boolean bl4 = false;
        node2 = lrq.aaa("Locked", node);
        if (node2 != null) {
            bl4 = lrq.abf(node2);
        }
        if (this.pdx != null) {
            dxg dxg2 = new dxg();
            dxg2.setGUID(this.pdx);
            dxg2.setObjectDescriptionFilename(string);
            dxg2.setActive(bl);
            dxg2.aus(bl4);
            dxg2.cfu(n);
            if (this.aagg != null) {
                dxg2.bem(this.aagg);
            }
            this.bhwn = new lum(this.pdx);
            this.bhwn.aaa(this.beml);
            this.bhwn.aaa(this.ewf);
            this.bibn = new ltu(this.pdx);
            map2 = ner.rzk();
            this.aap(document, string);
            this.aaa(document, node, map2);
            this.aaz(map2);
            for (Object v : map2.values()) {
                if (!(v instanceof bps)) continue;
                this.bibn.aaa((bps)v);
            }
            this.aba(map2);
            if (this.dlx(n) && !this.blo(this.pdx)) {
                this.beml.aaf(dxg2);
                this.azw(this.pdx);
                gye gye2 = new gye();
                gye2.cug(3);
                gye2.setActive(dxg2.isActive());
                gye2.aus(dxg2.btd());
                gye2.bfa(dxg2.getGUID());
                gye2.aal(net.bowh);
                this.beml.aaa(gye2);
                dxg2.setActive(true);
                dxg2.aus(false);
            }
        } else {
            return;
        }
    }

    private void aaz(Map map2) {
        cgf cgf2;
        SFGUID sFGUID;
        Iterator iterator = map2.values().iterator();
        Object var3_3 = null;
        if (iterator != null) {
            while (iterator.hasNext()) {
                var3_3 = iterator.next();
                if (!(var3_3 instanceof cgf) || (sFGUID = (cgf2 = (cgf)var3_3).getGUID()).equalsObjectSpace(net.bovv)) continue;
                this.azw(sFGUID);
            }
        }
        iterator = map2.values().iterator();
        var3_3 = null;
        if (iterator != null) {
            while (iterator.hasNext()) {
                var3_3 = iterator.next();
                if (!(var3_3 instanceof cgf) || !(sFGUID = (cgf2 = (cgf)var3_3).getGUID()).equalsObjectSpace(net.bovv)) continue;
                sFGUID = this.azx(this.pdx);
                cgf2.setGUID(sFGUID);
                this.azw(sFGUID);
            }
        }
    }

    private boolean dlx(int n) {
        switch (n) {
            case 7: {
                return false;
            }
        }
        return true;
    }

    private void aba(Map map2) {
        Iterator iterator = null;
        Object var3_3 = null;
        Object var4_4 = null;
        iterator = map2.values().iterator();
        if (iterator != null) {
            while (iterator.hasNext()) {
                Object object;
                Object object2;
                SFObject sFObject;
                var4_4 = iterator.next();
                if (var4_4 instanceof cgf) {
                    sFObject = var4_4;
                    this.beml.aaq(sFObject);
                    continue;
                }
                if (!(var4_4 instanceof dyr)) continue;
                sFObject = var4_4;
                SFGUID sFGUID = ((dyr)sFObject).ccb();
                SFGUID sFGUID2 = this.ajh(this.pdx.getObjectSpaceGUID(), sFGUID.getObjectGUID());
                cgf cgf2 = (cgf)map2.get(sFGUID);
                if (cgf2 == null) {
                    object2 = (SFObject)map2.get(sFGUID2);
                    if (object2 == null) {
                        nhv.aav(0, "SFObjectSpaceParser", "traverseObjectCollection(): object collection did not contain an object for startpoint " + String.valueOf(sFGUID2));
                    } else if (object2 instanceof cgf) {
                        cgf2 = (cgf)object2;
                    } else {
                        nhv.aav(0, "SFObjectSpaceParser", "traverseObjectCollection(): Expected SFLogicObject, got " + object2.getClass().getName() + " GUID=" + String.valueOf(((SFObject)object2).getGUID()));
                    }
                }
                object2 = ((dyr)sFObject).ccc();
                SFGUID sFGUID3 = this.ajh(this.pdx.getObjectSpaceGUID(), ((SFGUID)object2).getObjectGUID());
                cgf cgf3 = (cgf)map2.get(object2);
                if (cgf3 == null) {
                    object = (SFObject)map2.get(sFGUID3);
                    if (object == null) {
                        nhv.aav(0, "SFObjectSpaceParser", "traverseObjectCollection(): object collection did not contain an object for endpoint " + String.valueOf(sFGUID3));
                    } else if (object instanceof cgf) {
                        cgf3 = (cgf)object;
                    } else {
                        nhv.aav(0, "SFObjectSpaceParser", "traverseObjectCollection(): Expected SFLogicObject, got " + object.getClass().getName() + " GUID=" + String.valueOf(((SFObject)object).getGUID()));
                    }
                }
                if (cgf2 != null && cgf3 != null) {
                    object = (gnj)this.beml.aac(769);
                    ((SFMessageBase)object).bfa(this.pdx);
                    ((SFMessageBase)object).aal(this.pdx);
                    ((gnj)object).gym = cgf2.getGUID();
                    ((gnj)object).gyn = cgf3.getGUID();
                    ((gnj)object).RelationType = ((dyr)sFObject).getRelationType();
                    this.beml.aaa((SFMessageBase)object);
                    continue;
                }
                nhv.aav(5, this.getClass().getSimpleName(), "Found no Object for StartPointGUID " + String.valueOf(sFGUID) + ", or EndPointGUID " + String.valueOf(object2));
                nhv.aav(5, this.getClass().getSimpleName(), "Found no Object for StartPointGUID " + String.valueOf(sFGUID2) + ", or EndPointGUID " + String.valueOf(sFGUID3));
            }
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "Iterator is NULL!");
        }
    }

    private void aaa(Document document, Node node, Map map2) {
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                int n2;
                int n3;
                Object object;
                Object object2;
                Object object3;
                if (nodeList.item(i).getNodeType() == 3 || nodeList.item(i).getNodeType() == 8 || (object3 = this.bhwn.aeq(nodeList.item(i))) == null) continue;
                Node node2 = lrq.aaa("Guid", nodeList.item(i));
                if (node2 != null) {
                    object2 = ((SFObject)object3).getGUID();
                    object = (Attr)node2.getAttributes().getNamedItem("GroupOS");
                    if (object != null) {
                        n3 = Integer.valueOf(object.getValue());
                        object = (Attr)node2.getAttributes().getNamedItem("GroupID");
                        if (object != null) {
                            n2 = Integer.valueOf(object.getValue());
                            SFWorldbuilderGlobals.bvyx.put(object2, new SFGUID(((SFGUID)object2).getNodeID(), n3, n2));
                        }
                    }
                    if ((object = (Attr)node2.getAttributes().getNamedItem("Category")) != null) {
                        String string = String.valueOf(object.getValue());
                        SFWorldbuilderGlobals.bvyy.put(object2, string);
                    }
                }
                if (object3 instanceof cgg) {
                    nhv.aav(5, this.getClass().getSimpleName(), "traverseNodes() : Logicobject loading not supported!");
                    continue;
                }
                if (object3 instanceof bpu && (nodeList.item(i).getNodeName().equals("SFObjectModuleCollectionDescription") || nodeList.item(i).getNodeName().equals("SFObjectCollectionDescription"))) {
                    object2 = null;
                    if (((SFObject)object3).getObjectDescriptionFilename() == null) {
                        this.bibn.aja(false);
                        object2 = this.bibn.aaa(nodeList.item(i), (bpu)object3);
                        if (object2 == null) {
                            nhv.aav(5, this.getClass().getSimpleName(), "traverseNodes() : Error!");
                            assert (false);
                            throw new acr("Collection is null!");
                        }
                        ((duw)object2).aab(new SFVector3(0.0f, 0.0f, 0.0f));
                        this.bibn.aja(true);
                        if (this.bibp) {
                            object = null;
                            List list = ((bps)object2).esm();
                            for (n2 = 0; n2 < list.size(); ++n2) {
                                object = (SFObject)list.get(n2);
                                map2.put(((SFObject)object).getGUID(), object);
                                if (!(object instanceof duw)) continue;
                            }
                        }
                    } else assert (false) : "Wrong NodeName [" + String.valueOf(nodeList.item(i)) + "] for non-inline Collection!";
                    if (object2 != null) {
                        object3 = object2;
                    } else {
                        nhv.aav(5, this.getClass().getSimpleName(), "Returned NULL SFModuleCollection");
                    }
                } else if (object3 instanceof bpu) {
                    this.aafr.azw(((SFObject)object3).getGUID());
                    object3 = this.bibn.aaa((bpu)object3);
                } else if (object3 instanceof ccb) {
                    if (!this.bibp) {
                        this.bibs = new lug(this.pdx, this.beml);
                        this.bibs.aaa((ccb)object3);
                        if (SFDarkfallConfig.bpli) {
                            object2 = this.bibs.aab((ccb)object3);
                            ((SFObject)object2).setGUID(((SFObject)object3).getGUID());
                            ((SFObject)object2).setObjectType(45);
                            object3 = object2;
                        }
                    }
                } else if (object3 instanceof njt) {
                    assert (false) : "Wrong type of parsing for specialEffect, idjits!";
                    object2 = (njt)object3;
                    object = (gsk)this.beml.aac(13057);
                    ((SFMessageBase)object).bfa(net.bpfw);
                    ((SFMessageBase)object).aal(net.boyu);
                    ((gsk)object).setDuration(-2.0);
                    ((gsk)object).adm(((njt)object2).ske());
                    n3 = 8;
                    if (((njt)object2).skc() != null) {
                        ((gsk)object).adl(((njt)object2).skc());
                        n3 |= 2;
                    }
                    ((gsk)object).ctm(n3);
                    ((gsk)object).setSpecialEffectType(SFSpecialEffectConstants.ago(((njt)object2).skd()));
                    this.beml.aaa((SFMessageBase)object);
                    object3 = null;
                }
                if (object3 instanceof duw && !this.aac((duw)object3)) {
                    nhv.aav(5, this.getClass().getSimpleName(), "traverseNodes() : Object [" + String.valueOf(object3) + "] is not within WorldBounds!!");
                    object3 = null;
                }
                if (object3 instanceof duz) {
                    if (((SFObject)object3).getGUID().getNodeID() == 1024) {
                        ((duz)object3).ams(false);
                        ((duz)object3).bdt(((SFObject)object3).getGUID());
                    } else if (SFDarkfallConfig.sag()) {
                        ((duz)object3).ams(false);
                        ((duz)object3).bdt(((SFObject)object3).getGUID());
                    }
                }
                if (object3 == null) continue;
                map2.put(((SFObject)object3).getGUID(), object3);
            }
        }
    }

    private boolean aac(duw duw2) {
        SFVector3 sFVector3 = duw2.getPosition();
        return sFVector3.isWithinYBounds();
    }

    private void aap(Document document, String string) {
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "SFFile [" + string + "] is invalid. Contains no SFObjectSpace node!");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Guid");
        int n = nodeList.getLength();
        for (int i = 0; i < n; ++i) {
            Node node2 = nodeList.item(i);
            int n2 = lrq.abd(node2);
            SFGUID sFGUID = new SFGUID(this.pdx.getNodeID(), this.pdx.getObjectSpaceGUID(), n2);
            this.azw(sFGUID);
        }
    }

    public SFGUID aba(lqo lqo2) {
        Document document;
        String string;
        block3: {
            string = "ObjectSpaceFile [" + String.valueOf(lqo2) + "] could not be parsed!";
            Object var3_3 = null;
            document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getSimpleName(), "getObjectSpaceGUID() : " + string);
                if (bica) break block3;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        return this.aar(document);
    }

    public SFGUID aar(Document document) {
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "ObjectSpace [" + document.getDocumentURI() + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!this.bibm.aab(nmk2)) {
            nhv.aav(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + nmk2.smh() + "," + nmk2.smi() + ") not supported! Could not load world data!\n######################################## LOAD ERROR ########################################\n");
            assert (false);
            return null;
        }
        int n = 0;
        Node node2 = lrq.aaa("ObjectSpaceGuid", node);
        if (node2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "getObjectSpaceGUID() : Did not find ObjectSpace GUID Node!");
            assert (false);
        }
        int n2 = lrq.abd(node2);
        this.aafr = n == 8 && SFDarkfallConfig.sah() ? ngb.sbn().ajt(7000, n2) : ngb.sbn().dwy(n2);
        this.pdx = this.ajh(n2, 0);
        return this.pdx;
    }

    public int aas(Document document) {
        Node node = lrq.aaa("SFObjectSpace", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "ObjectSpace [" + document.getDocumentURI() + "] is invalid! Doc = " + String.valueOf(document.getDocumentElement()));
            assert (false);
            return -1;
        }
        nmk nmk2 = lrq.aab(document);
        if (!this.bibm.aab(nmk2)) {
            nhv.aav(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + nmk2.smh() + "," + nmk2.smi() + ") not supported! Could not load world data!\n######################################## LOAD ERROR ########################################\n");
            assert (false);
            return -1;
        }
        int n = 0;
        String string = "ObjectSpaceType";
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            nhv.aav(0, this.getClass().getSimpleName(), "Node [" + string + "] not found");
            assert (false);
            return -1;
        }
        n = lrq.abd(node2);
        return n;
    }

    public SFVector3 abb(lqo lqo2) {
        Document document;
        SFVector3 sFVector3;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + String.valueOf(lqo2) + "] could not be parsed!";
            sFVector3 = null;
            document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (bica) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.bibr = true;
        Map map2 = this.aaa(lqo2, document, lqo2.getName(), true);
        for (SFObject sFObject : map2.values()) {
            if (!(sFObject instanceof duw) || !this.bfk(sFObject.getObjectDescriptionFilename())) continue;
            sFVector3 = ((duw)sFObject).getPosition();
        }
        return sFVector3;
    }

    public boolean abc(lqo lqo2) {
        Document document;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + String.valueOf(lqo2) + "] could not be parsed!";
            document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (bica) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.bibr = true;
        Map map2 = this.aaa(lqo2, document, lqo2.getName(), true);
        for (SFObject sFObject : map2.values()) {
            if (!(sFObject instanceof duw) || !this.bfk(sFObject.getObjectDescriptionFilename())) continue;
            return sFObject.getObjectType() == 24;
        }
        return false;
    }

    public boolean abd(lqo lqo2) {
        Document document;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + String.valueOf(lqo2) + "] could not be parsed!";
            Object var3_3 = null;
            document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                nhv.aav(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (bica) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.bibr = true;
        Map map2 = this.aaa(lqo2, document, lqo2.getName(), true);
        for (SFObject sFObject : map2.values()) {
            if (!(sFObject instanceof duw) || !this.bfk(sFObject.getObjectDescriptionFilename())) continue;
            Object object = sFObject.getObjectDescriptionFilename();
            object = SFDarkfallConfig.bprh + "/xml/" + (String)object;
            lqo lqo3 = new lqo((String)object);
            object = lqo3.getName();
            if (!lqo3.exists()) continue;
            return true;
        }
        return false;
    }

    public boolean abe(lqo lqo2) {
        int n;
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        return document != null && (n = this.aas(document)) == 1;
    }

    public Map aab(lqo lqo2, String string, boolean bl) {
        return this.aaa(lqo2, string, bl, false);
    }

    public Map aac(lqo lqo2, String string, boolean bl) {
        this.bibk = true;
        Map map2 = this.aaa(lqo2, string, bl, false);
        this.bibk = false;
        return map2;
    }

    public Map aaa(lqo lqo2, String string, boolean bl, boolean bl2) {
        this.bibw = bl2;
        this.bibx = bl2;
        this.biby = true;
        this.bibz = true;
        Document document = lrq.bfx("xml-files/objectspace/" + string);
        if (document != null) {
            return this.aaa(lqo2, document, string, bl);
        }
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (document != null) {
            return this.aaa(lqo2, document, string, bl);
        }
        nhv.aav(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    public Map aag(lqo lqo2, String string) {
        this.bibw = false;
        this.bibx = false;
        this.biby = false;
        this.bibz = false;
        Document document = lrq.bfx("xml-files/objectspace/" + string);
        if (document != null) {
            return this.aaa(lqo2, document, string, false);
        }
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (document != null) {
            return this.aaa(lqo2, document, string, false);
        }
        nhv.aav(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    public Map aac(lqo lqo2, boolean bl) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (document != null) {
            return this.aaa(lqo2, document, lqo2.getName(), bl);
        }
        nhv.aav(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    private Map aaa(lqo lqo2, Document document, String string, boolean bl) {
        String string2;
        int n;
        this.bibp = true;
        NodeList nodeList = document.getElementsByTagName("SFObjectSpace");
        Map map2 = ner.rzk();
        if (nodeList == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "ObjectSpace file [" + string + "] is invalid!");
            return map2;
        }
        Node node = nodeList.item(0);
        nmk nmk2 = lrq.aab(document);
        if (nmk2.smh() != 0 || nmk2.smi() != 1) {
            nhv.aav(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + nmk2.smh() + "," + nmk2.smi() + ") not supported! Could not load world data!\n######################################## LOAD ERROR ########################################\n");
            return map2;
        }
        int n2 = 0;
        Node node2 = lrq.aaa("ObjectSpaceType", node);
        if (node2 != null) {
            n2 = lrq.abd(node2);
        }
        nodeList = document.getElementsByTagName("ObjectSpaceGuid");
        int n3 = nodeList.getLength();
        for (int i = 0; i < n3; ++i) {
            n = lrq.abd(nodeList.item(0));
            this.aafr = ngb.sbn().dwy(n);
            this.pdx = this.ajh(n, 0);
        }
        nodeList = document.getElementsByTagName("ObjectSpaceName");
        try {
            string2 = lrq.aay(nodeList.item(0));
        }
        catch (Throwable throwable) {
            string2 = "noname";
        }
        if (this.pdx != null) {
            this.bhwn = new lum(this.pdx);
            this.bhwn.bjd(this.bibk);
            this.bhwn.aaa(this.beml);
            this.bibn = new ltu(this.pdx);
            map2 = ner.rzk();
            if (this.abf(lqo2) && bl || this.bibr) {
                this.aaa(document, node, map2, string);
            } else {
                this.aaa(document, node, map2);
                this.aaz(map2);
                boolean bl2 = false;
                n3 = 0;
                n = 0;
                boolean bl3 = false;
                boolean bl4 = false;
                for (Object v : map2.values()) {
                    String string3;
                    if (v instanceof bps) {
                        this.bibn.aaa((bps)v);
                    }
                    if (this.bibw) {
                        if (v instanceof SFSphereShapeRepresentationObject) {
                            n3 = 1;
                        } else if (v instanceof duw && (string3 = ((duw)v).getObjectDescriptionFilename()).contains("clan_cities")) {
                            bl2 = true;
                        }
                    }
                    if (this.bibx && v instanceof duw && (string3 = ((duw)v).getObjectDescriptionFilename().toLowerCase()).contains("player_housing")) {
                        n = 1;
                    }
                    if (this.biby && v instanceof duw && ((string3 = ((duw)v).getObjectDescriptionFilename().toLowerCase()).contains("sea_fortress_base_01") || string3.contains("sea_fortress_new_base_01"))) {
                        bl3 = true;
                    }
                    if (!this.bibz || !(v instanceof duw) || !(string3 = ((duw)v).getObjectDescriptionFilename().toLowerCase()).contains("trading_route_base")) continue;
                    bl4 = true;
                }
                if (bl2 && n3 != 0) {
                    nhv.aav(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a City OS! Skipping!");
                    map2.clear();
                }
                if (n != 0) {
                    nhv.aav(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a Village OS! Skipping!");
                    map2.clear();
                }
                if (bl3) {
                    nhv.aav(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a Fortress OS! Skipping!");
                    map2.clear();
                }
                if (bl4) {
                    nhv.aav(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a TradeRoute OS! Skipping!");
                    map2.clear();
                }
            }
            return map2;
        }
        nhv.aav(5, this.getClass().getSimpleName(), " COULD NOT FIND OS GUID !!");
        return map2;
    }

    private void aaa(Document document, Node node, Map map2, String string) {
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            ArrayList arrayList = ner.dwb(nodeList.getLength());
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                arrayList.add(nodeList.item(i));
            }
            string = lqq.bfj(string);
            for (Node node2 : arrayList) {
                duw duw2;
                if (!node2.getNodeName().equals("SFWorldMeshObject") || (duw2 = this.bhwn.aer(node2)) == null) continue;
                Object object = duw2.getObjectDescriptionFilename();
                object = SFDarkfallConfig.bprh + "/xml/" + (String)object;
                lqo lqo2 = new lqo((String)object);
                object = lqo2.getName();
                if (!lqo2.exists()) {
                    nhv.aav(4, this.getClass().getSimpleName(), "getTileMeshFromTileOS() : Object [" + String.valueOf(lqo2) + "] does not exist!");
                }
                object = lqq.bfj((String)object).toLowerCase();
                for (int i = 0; i < this.bibv.length; ++i) {
                    String string2 = this.bibv[i];
                    if (!((String)object).contains(string2)) continue;
                }
                map2.put(duw2.getGUID(), duw2);
            }
        }
    }

    private boolean abf(lqo lqo2) {
        String string = lqq.bfj(lqo2.getName());
        return Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", string);
    }

    private boolean bfk(String string) {
        String string2 = lqq.bfj(string);
        if (!(string2 = string2.toLowerCase()).startsWith("terrain_")) {
            return false;
        }
        return Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", string2 = string2.substring("terrain_".length()));
    }

    public final boolean qpc() {
        return this.bibr;
    }

    public final void bje(boolean bl) {
        this.bibr = bl;
    }

    public SFGUID ley() {
        return this.aagg;
    }

    public void bem(SFGUID sFGUID) {
        this.aagg = sFGUID;
    }
}

