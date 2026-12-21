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
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.io.SFIOManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ktd {
    private SFIOManager JM = null;
    private final hhc bi = new hhc(0, 1);
    private isf kJZ;
    private hjh aC;
    private String kKa = "xml-files/objectspace/";
    private SFGUID cKV = null;
    private boolean kKb = false;
    private hdl hqc = null;
    private final boolean bX = false;
    private fro fVR = null;
    private boolean kKc = false;
    private fcf kKd;
    private final String av = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private final String bbN = "terrain_";
    private SFGUID cWf = null;
    private final String[] kKe = new String[]{"sidewalks_human_capital", "human_castlewall_", "water_level", "waterplain", "waterplane", "moat", "pond", "lake", "capital_sidewalks_", "capital_wall", "river", "waterfall", "mahirim_capital_logs", "mahirim_capital_bridges", "mahirim_capital_formwork", "mahirim_capital_towers", "mahirim_moontower"};
    private boolean kKf;
    private boolean kKg;
    private boolean kKh;
    private boolean kKi;
    private boolean imd;

    public ktd() {
        this.kKa = this.kKa.toLowerCase();
    }

    public void b(SFIOManager sFIOManager) {
        this.JM = sFIOManager;
        if (this.JM != null) {
            this.hqc = this.JM.cci();
        }
    }

    private SFGUID bY(int n2, int n3) {
        assert (this.fVR != null) : "GUIDServer is null!";
        if (n2 != this.fVR.aVS().getObjectSpaceGUID()) assert (false) : "This is OS [" + this.fVR.aVS().getObjectSpaceGUID() + "], Trying to create GUID for OS [" + n2 + "]";
        return this.fVR.ul(n3);
    }

    private void ho(SFGUID sFGUID) {
        assert (this.fVR != null) : "GUIDServer is null!";
        if (sFGUID.getObjectSpaceGUID() != this.fVR.aVS().getObjectSpaceGUID()) {
            // empty if block
        }
        this.fVR.ho(sFGUID);
    }

    private SFGUID bk(SFGUID sFGUID) {
        assert (this.fVR != null) : "GUIDServer is null!";
        return lp.hR().i(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID()).bk(sFGUID);
    }

    private final boolean hg(SFGUID sFGUID) {
        assert (this.fVR != null) : "GUIDServer is null!";
        return this.fVR.hg(sFGUID);
    }

    public void qW(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/objectspace/" + string);
        }
        catch (kfc kfc2) {
            return;
        }
        this.q(document, string);
        this.fVR = null;
        act.sT();
    }

    private void q(Document document, String string) {
        boolean bl2;
        assert (this.JM != null) : "Cannot Load OS if IOModuleManager is null!";
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            assert (false);
            return;
        }
        Map map2 = null;
        hhc hhc2 = jqv.t(document);
        if (!this.bi.b(hhc2)) assert (false);
        int n2 = 0;
        String string2 = "ObjectSpaceType";
        Node node2 = jqv.f(string2, node);
        if (node2 != null) {
            n2 = jqv.dO(node2);
        }
        if (n2 == 3 && !hip.iep) {
            return;
        }
        node2 = jqv.f("ObjectSpaceGuid", node);
        if (node2 != null) {
            int bl22 = jqv.dO(node2);
            this.fVR = n2 == 8 && hip.bqA() ? lp.hR().i(7000, bl22) : (n2 == 9 && hip.bqA() || n2 == 15 && hip.bqA() ? lp.hR().i(1024, bl22) : lp.hR().aO(bl22));
            this.cKV = this.bY(bl22, 0);
            if (this.hg(this.cKV) && this.Ie(n2) && n2 != 9) {
                return;
            }
        } else assert (false);
        boolean bl3 = true;
        node2 = jqv.f("Active", node);
        if (node2 != null) {
            bl2 = jqv.dQ(node2);
        }
        boolean bl4 = false;
        node2 = jqv.f("Locked", node);
        if (node2 != null) {
            bl4 = jqv.dQ(node2);
        }
        if (this.cKV != null) {
            guv guv2 = new guv();
            guv2.setGUID(this.cKV);
            guv2.setObjectDescriptionFilename(string);
            guv2.setActive(bl2);
            guv2.eO(bl4);
            guv2.xF(n2);
            if (this.cWf != null) {
                guv2.ip(this.cWf);
            }
            this.aC = new hjh(this.cKV);
            this.aC.a(this.JM);
            this.aC.a(this.hqc);
            this.kJZ = new isf(this.cKV);
            map2 = kvs.cgz();
            this.w(document, string);
            this.a(document, node, map2);
            this.z(map2);
            for (Object v2 : map2.values()) {
                if (!(v2 instanceof gqn)) continue;
                this.kJZ.b((gqn)v2);
            }
            this.A(map2);
            if (this.Ie(n2) && !this.hg(this.cKV)) {
                this.JM.g(guv2);
                this.ho(this.cKV);
                crx crx2 = new crx();
                crx2.mi(3);
                crx2.setActive(guv2.isActive());
                crx2.eO(guv2.isLocked());
                crx2.hD(guv2.getGUID());
                crx2.l(bvd.cUQ);
                this.JM.a(crx2);
                guv2.setActive(true);
                guv2.eO(false);
            }
        } else {
            return;
        }
    }

    private void z(Map map2) {
        esw esw2;
        SFGUID sFGUID;
        Iterator iterator = map2.values().iterator();
        Object var3_3 = null;
        if (iterator != null) {
            while (iterator.hasNext()) {
                var3_3 = iterator.next();
                if (!(var3_3 instanceof esw) || (sFGUID = (esw2 = (esw)var3_3).getGUID()).equalsObjectSpace(bvd.cUE)) continue;
                this.ho(sFGUID);
            }
        }
        iterator = map2.values().iterator();
        var3_3 = null;
        if (iterator != null) {
            while (iterator.hasNext()) {
                var3_3 = iterator.next();
                if (!(var3_3 instanceof esw) || !(sFGUID = (esw2 = (esw)var3_3).getGUID()).equalsObjectSpace(bvd.cUE)) continue;
                sFGUID = this.bk(this.cKV);
                esw2.setGUID(sFGUID);
                this.ho(sFGUID);
            }
        }
    }

    private boolean Ie(int n2) {
        switch (n2) {
            case 7: {
                return false;
            }
        }
        return true;
    }

    private void A(Map map2) {
        Iterator iterator = null;
        Object var3_3 = null;
        Object var4_4 = null;
        iterator = map2.values().iterator();
        if (iterator != null) {
            while (iterator.hasNext()) {
                Object object;
                Object object2;
                kof kof2;
                var4_4 = iterator.next();
                if (var4_4 instanceof esw) {
                    kof2 = var4_4;
                    this.JM.I(kof2);
                    continue;
                }
                if (!(var4_4 instanceof abg)) continue;
                kof2 = var4_4;
                SFGUID sFGUID = ((abg)kof2).rG();
                SFGUID sFGUID2 = this.bY(this.cKV.getObjectSpaceGUID(), sFGUID.getObjectGUID());
                esw esw2 = (esw)map2.get(sFGUID);
                if (esw2 == null) {
                    object2 = (kof)map2.get(sFGUID2);
                    if (object2 == null) {
                        dkh.c(0, "SFObjectSpaceParser", "traverseObjectCollection(): object collection did not contain an object for startpoint " + sFGUID2);
                    } else if (object2 instanceof esw) {
                        esw2 = (esw)object2;
                    } else {
                        dkh.c(0, "SFObjectSpaceParser", "traverseObjectCollection(): Expected SFLogicObject, got " + object2.getClass().getName() + " GUID=" + ((kof)object2).getGUID());
                    }
                }
                object2 = ((abg)kof2).rH();
                SFGUID sFGUID3 = this.bY(this.cKV.getObjectSpaceGUID(), ((SFGUID)object2).getObjectGUID());
                esw esw3 = (esw)map2.get(object2);
                if (esw3 == null) {
                    object = (kof)map2.get(sFGUID3);
                    if (object == null) {
                        dkh.c(0, "SFObjectSpaceParser", "traverseObjectCollection(): object collection did not contain an object for endpoint " + sFGUID3);
                    } else if (object instanceof esw) {
                        esw3 = (esw)object;
                    } else {
                        dkh.c(0, "SFObjectSpaceParser", "traverseObjectCollection(): Expected SFLogicObject, got " + object.getClass().getName() + " GUID=" + ((kof)object).getGUID());
                    }
                }
                if (esw2 != null && esw3 != null) {
                    object = (das)this.JM.g(769);
                    ((SFMessageBase)object).hD(this.cKV);
                    ((SFMessageBase)object).l(this.cKV);
                    ((das)object).wc = esw2.getGUID();
                    ((das)object).wd = esw3.getGUID();
                    ((das)object).RelationType = ((abg)kof2).getRelationType();
                    this.JM.a((SFMessageBase)object);
                    continue;
                }
                dkh.c(5, this.getClass().getSimpleName(), "Found no Object for StartPointGUID " + sFGUID + ", or EndPointGUID " + object2);
                dkh.c(5, this.getClass().getSimpleName(), "Found no Object for StartPointGUID " + sFGUID2 + ", or EndPointGUID " + sFGUID3);
            }
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "Iterator is NULL!");
        }
    }

    private void a(Document document, Node node, Map map2) {
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3;
                int n4;
                Object object;
                Object object2;
                Object object3;
                if (nodeList.item(i2).getNodeType() == 3 || nodeList.item(i2).getNodeType() == 8 || (object3 = this.aC.cg(nodeList.item(i2))) == null) continue;
                Node node2 = jqv.f("Guid", nodeList.item(i2));
                if (node2 != null) {
                    object2 = ((kof)object3).getGUID();
                    object = (Attr)node2.getAttributes().getNamedItem("GroupOS");
                    if (object != null) {
                        n4 = Integer.valueOf(object.getValue());
                        object = (Attr)node2.getAttributes().getNamedItem("GroupID");
                        if (object != null) {
                            n3 = Integer.valueOf(object.getValue());
                            act.ahE.put(object2, new SFGUID(((SFGUID)object2).getNodeID(), n4, n3));
                        }
                    }
                    if ((object = (Attr)node2.getAttributes().getNamedItem("Category")) != null) {
                        String string = String.valueOf(object.getValue());
                        act.ahF.put(object2, string);
                    }
                }
                if (object3 instanceof frs) {
                    dkh.c(5, this.getClass().getSimpleName(), "traverseNodes() : Logicobject loading not supported!");
                    continue;
                }
                if (object3 instanceof ffz && (nodeList.item(i2).getNodeName().equals("SFObjectModuleCollectionDescription") || nodeList.item(i2).getNodeName().equals("SFObjectCollectionDescription"))) {
                    object2 = null;
                    if (((kof)object3).getObjectDescriptionFilename() == null) {
                        this.kJZ.kJ(false);
                        object2 = this.kJZ.a(nodeList.item(i2), (ffz)object3);
                        if (object2 == null) {
                            dkh.c(5, this.getClass().getSimpleName(), "traverseNodes() : Error!");
                            assert (false);
                            throw new haf("Collection is null!");
                        }
                        ((izh)object2).x(new SFVector3(0.0f, 0.0f, 0.0f));
                        this.kJZ.kJ(true);
                        if (this.kKb) {
                            object = null;
                            List list = ((gqn)object2).bih();
                            for (n3 = 0; n3 < list.size(); ++n3) {
                                object = (kof)list.get(n3);
                                map2.put(((kof)object).getGUID(), object);
                                if (!(object instanceof izh)) continue;
                            }
                        }
                    } else assert (false) : "Wrong NodeName [" + nodeList.item(i2) + "] for non-inline Collection!";
                    if (object2 != null) {
                        object3 = object2;
                    } else {
                        dkh.c(5, this.getClass().getSimpleName(), "Returned NULL SFModuleCollection");
                    }
                } else if (object3 instanceof ffz) {
                    this.fVR.ho(((kof)object3).getGUID());
                    object3 = this.kJZ.a((ffz)object3);
                } else if (object3 instanceof inn) {
                    if (!this.kKb) {
                        this.kKd = new fcf(this.cKV, this.JM);
                        this.kKd.a((inn)object3);
                        if (hip.iep) {
                            object2 = this.kKd.b((inn)object3);
                            ((kof)object2).setGUID(((kof)object3).getGUID());
                            ((kof)object2).setObjectType(45);
                            object3 = object2;
                        }
                    }
                } else if (object3 instanceof lqg) {
                    assert (false) : "Wrong type of parsing for specialEffect, idjits!";
                    object2 = (lqg)object3;
                    object = (gmp)this.JM.g(13057);
                    ((SFMessageBase)object).hD(bvd.cZb);
                    ((SFMessageBase)object).l(bvd.cVT);
                    ((gmp)object).setDuration(-2.0);
                    ((gmp)object).setTargetPosition(((lqg)object2).getTargetPosition());
                    n4 = 8;
                    if (((lqg)object2).getSourcePosition() != null) {
                        ((gmp)object).setSourcePosition(((lqg)object2).getSourcePosition());
                        n4 |= 2;
                    }
                    ((gmp)object).wC(n4);
                    ((gmp)object).setSpecialEffectType(lut.Q(((lqg)object2).getSpecialEffectName()));
                    this.JM.a((SFMessageBase)object);
                    object3 = null;
                }
                if (object3 instanceof izh && !this.e((izh)object3)) {
                    dkh.c(5, this.getClass().getSimpleName(), "traverseNodes() : Object [" + object3 + "] is not within WorldBounds!!");
                    object3 = null;
                }
                if (object3 instanceof lzg) {
                    if (((kof)object3).getGUID().getNodeID() == 1024) {
                        ((lzg)object3).setServerObject(false);
                        ((lzg)object3).fT(((kof)object3).getGUID());
                    } else if (hip.bqz()) {
                        ((lzg)object3).setServerObject(false);
                        ((lzg)object3).fT(((kof)object3).getGUID());
                    }
                }
                if (object3 == null) continue;
                map2.put(((kof)object3).getGUID(), object3);
            }
        }
    }

    private boolean e(izh izh2) {
        SFVector3 sFVector3 = izh2.getPosition();
        return sFVector3.isWithinYBounds();
    }

    private void w(Document document, String string) {
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getSimpleName(), "SFFile [" + string + "] is invalid. Contains no SFObjectSpace node!");
            return;
        }
        NodeList nodeList = document.getElementsByTagName("Guid");
        int n2 = nodeList.getLength();
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = nodeList.item(i2);
            int n3 = jqv.dO(node2);
            SFGUID sFGUID = new SFGUID(this.cKV.getNodeID(), this.cKV.getObjectSpaceGUID(), n3);
            this.ho(sFGUID);
        }
    }

    public SFGUID au(jtz jtz2) {
        Document document;
        String string;
        block3: {
            string = "ObjectSpaceFile [" + jtz2 + "] could not be parsed!";
            Object var3_3 = null;
            document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getSimpleName(), "getObjectSpaceGUID() : " + string);
                if (s) break block3;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        return this.n(document);
    }

    public SFGUID n(Document document) {
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getSimpleName(), "ObjectSpace [" + document.getDocumentURI() + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!this.bi.b(hhc2)) {
            dkh.c(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + hhc2.getMajor() + "," + hhc2.getMinor() + ") not supported! Could not load world data!" + "\n######################################## LOAD ERROR ########################################\n");
            assert (false);
            return null;
        }
        int n2 = 0;
        Node node2 = jqv.f("ObjectSpaceGuid", node);
        if (node2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "getObjectSpaceGUID() : Did not find ObjectSpace GUID Node!");
            assert (false);
        }
        int n3 = jqv.dO(node2);
        this.fVR = n2 == 8 && hip.bqA() ? lp.hR().i(7000, n3) : lp.hR().aO(n3);
        this.cKV = this.bY(n3, 0);
        return this.cKV;
    }

    public int v(Document document) {
        Node node = jqv.f("SFObjectSpace", document);
        if (node == null) {
            dkh.c(5, this.getClass().getSimpleName(), "ObjectSpace [" + document.getDocumentURI() + "] is invalid! Doc = " + document.getDocumentElement());
            assert (false);
            return -1;
        }
        hhc hhc2 = jqv.t(document);
        if (!this.bi.b(hhc2)) {
            dkh.c(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + hhc2.getMajor() + "," + hhc2.getMinor() + ") not supported! Could not load world data!" + "\n######################################## LOAD ERROR ########################################\n");
            assert (false);
            return -1;
        }
        int n2 = 0;
        String string = "ObjectSpaceType";
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            dkh.c(0, this.getClass().getSimpleName(), "Node [" + string + "] not found");
            assert (false);
            return -1;
        }
        n2 = jqv.dO(node2);
        return n2;
    }

    public SFVector3 av(jtz jtz2) {
        Document document;
        SFVector3 sFVector3;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + jtz2 + "] could not be parsed!";
            sFVector3 = null;
            document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.kKc = true;
        Map map2 = this.a(jtz2, document, jtz2.getName(), true);
        for (kof kof2 : map2.values()) {
            if (!(kof2 instanceof izh) || !this.cI(kof2.getObjectDescriptionFilename())) continue;
            sFVector3 = ((izh)kof2).getPosition();
        }
        return sFVector3;
    }

    public boolean aw(jtz jtz2) {
        Document document;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + jtz2 + "] could not be parsed!";
            document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.kKc = true;
        Map map2 = this.a(jtz2, document, jtz2.getName(), true);
        for (kof kof2 : map2.values()) {
            if (!(kof2 instanceof izh) || !this.cI(kof2.getObjectDescriptionFilename())) continue;
            return kof2.getObjectType() == 24;
        }
        return false;
    }

    public boolean ax(jtz jtz2) {
        Document document;
        String string;
        block4: {
            string = "ObjectSpaceFile [" + jtz2 + "] could not be parsed!";
            Object var3_3 = null;
            document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                dkh.c(5, this.getClass().getSimpleName(), "getTilePositionFromObjectSpace() : " + string);
                if (s) break block4;
                throw new AssertionError();
            }
        }
        if (document == null) assert (false) : string;
        this.kKc = true;
        Map map2 = this.a(jtz2, document, jtz2.getName(), true);
        for (kof kof2 : map2.values()) {
            if (!(kof2 instanceof izh) || !this.cI(kof2.getObjectDescriptionFilename())) continue;
            String string2 = kof2.getObjectDescriptionFilename();
            string2 = hip.igT + "/" + "xml/" + string2;
            jtz jtz3 = new jtz(string2);
            string2 = jtz3.getName();
            if (!jtz3.exists()) continue;
            return true;
        }
        return false;
    }

    public boolean ay(jtz jtz2) {
        int n2;
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        return document != null && (n2 = this.v(document)) == 1;
    }

    public Map c(jtz jtz2, String string, boolean bl2) {
        return this.a(jtz2, string, bl2, false);
    }

    public Map d(jtz jtz2, String string, boolean bl2) {
        this.imd = true;
        Map map2 = this.a(jtz2, string, bl2, false);
        this.imd = false;
        return map2;
    }

    public Map a(jtz jtz2, String string, boolean bl2, boolean bl3) {
        this.kKf = bl3;
        this.kKg = bl3;
        this.kKh = true;
        this.kKi = true;
        Document document = jqv.pL("xml-files/objectspace/" + string);
        if (document != null) {
            return this.a(jtz2, document, string, bl2);
        }
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (document != null) {
            return this.a(jtz2, document, string, bl2);
        }
        dkh.c(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    public Map h(jtz jtz2, String string) {
        this.kKf = false;
        this.kKg = false;
        this.kKh = false;
        this.kKi = false;
        Document document = jqv.pL("xml-files/objectspace/" + string);
        if (document != null) {
            return this.a(jtz2, document, string, false);
        }
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (document != null) {
            return this.a(jtz2, document, string, false);
        }
        dkh.c(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    public Map f(jtz jtz2, boolean bl2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (document != null) {
            return this.a(jtz2, document, jtz2.getName(), bl2);
        }
        dkh.c(5, this.getClass().getSimpleName(), "Document returned was NULL!");
        return null;
    }

    private Map a(jtz jtz2, Document document, String string, boolean bl2) {
        String string2;
        int n2;
        this.kKb = true;
        NodeList nodeList = document.getElementsByTagName("SFObjectSpace");
        Map map2 = kvs.cgz();
        if (nodeList == null) {
            dkh.c(5, this.getClass().getSimpleName(), "ObjectSpace file [" + string + "] is invalid!");
            return map2;
        }
        Node node = nodeList.item(0);
        hhc hhc2 = jqv.t(document);
        if (hhc2.getMajor() != 0 || hhc2.getMinor() != 1) {
            dkh.c(5, this.getClass().getSimpleName(), "\n######################################## LOAD ERROR ########################################\nSFWorlddataFileParser: Version (" + hhc2.getMajor() + "," + hhc2.getMinor() + ") not supported! Could not load world data!\n######################################## LOAD ERROR ########################################\n");
            return map2;
        }
        int n3 = 0;
        Node node2 = jqv.f("ObjectSpaceType", node);
        if (node2 != null) {
            n3 = jqv.dO(node2);
        }
        nodeList = document.getElementsByTagName("ObjectSpaceGuid");
        int n4 = nodeList.getLength();
        for (int i2 = 0; i2 < n4; ++i2) {
            n2 = jqv.dO(nodeList.item(0));
            this.fVR = lp.hR().aO(n2);
            this.cKV = this.bY(n2, 0);
        }
        nodeList = document.getElementsByTagName("ObjectSpaceName");
        try {
            string2 = jqv.dJ(nodeList.item(0));
        }
        catch (Throwable throwable) {
            string2 = "noname";
        }
        if (this.cKV != null) {
            this.aC = new hjh(this.cKV);
            this.aC.li(this.imd);
            this.aC.a(this.JM);
            this.kJZ = new isf(this.cKV);
            map2 = kvs.cgz();
            if (this.d(jtz2) && bl2 || this.kKc) {
                this.a(document, node, map2, string);
            } else {
                this.a(document, node, map2);
                this.z(map2);
                boolean bl3 = false;
                n4 = 0;
                n2 = 0;
                boolean bl4 = false;
                boolean bl5 = false;
                for (Object v2 : map2.values()) {
                    String string3;
                    if (v2 instanceof gqn) {
                        this.kJZ.b((gqn)v2);
                    }
                    if (this.kKf) {
                        if (v2 instanceof jrm) {
                            n4 = 1;
                        } else if (v2 instanceof izh && (string3 = ((izh)v2).getObjectDescriptionFilename()).contains("clan_cities")) {
                            bl3 = true;
                        }
                    }
                    if (this.kKg && v2 instanceof izh && (string3 = ((izh)v2).getObjectDescriptionFilename().toLowerCase()).contains("player_housing")) {
                        n2 = 1;
                    }
                    if (this.kKh && v2 instanceof izh && ((string3 = ((izh)v2).getObjectDescriptionFilename().toLowerCase()).contains("sea_fortress_base_01") || string3.contains("sea_fortress_new_base_01"))) {
                        bl4 = true;
                    }
                    if (!this.kKi || !(v2 instanceof izh) || !(string3 = ((izh)v2).getObjectDescriptionFilename().toLowerCase()).contains("trading_route_base")) continue;
                    bl5 = true;
                }
                if (bl3 && n4 != 0) {
                    dkh.c(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a City OS! Skipping!");
                    map2.clear();
                }
                if (n2 != 0) {
                    dkh.c(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a Village OS! Skipping!");
                    map2.clear();
                }
                if (bl4) {
                    dkh.c(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a Fortress OS! Skipping!");
                    map2.clear();
                }
                if (bl5) {
                    dkh.c(0, this.getClass().getSimpleName(), "getObjectsFromdocument() : ObjectSpace [" + string + "] is a TradeRoute OS! Skipping!");
                    map2.clear();
                }
            }
            return map2;
        }
        dkh.c(5, this.getClass().getSimpleName(), " COULD NOT FIND OS GUID !!");
        return map2;
    }

    private void a(Document document, Node node, Map map2, String string) {
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            ArrayList arrayList = kvs.Il(nodeList.getLength());
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                arrayList.add(nodeList.item(i2));
            }
            string = kqo.qR(string);
            for (Node node2 : arrayList) {
                izh izh2;
                if (!node2.getNodeName().equals("SFWorldMeshObject") || (izh2 = this.aC.ch(node2)) == null) continue;
                String string2 = izh2.getObjectDescriptionFilename();
                string2 = hip.igT + "/" + "xml/" + string2;
                jtz jtz2 = new jtz(string2);
                string2 = jtz2.getName();
                if (!jtz2.exists()) {
                    dkh.c(4, this.getClass().getSimpleName(), "getTileMeshFromTileOS() : Object [" + jtz2 + "] does not exist!");
                }
                string2 = kqo.qR(string2).toLowerCase();
                for (int i3 = 0; i3 < this.kKe.length; ++i3) {
                    String string3 = this.kKe[i3];
                    if (!string2.contains(string3)) continue;
                }
                map2.put(izh2.getGUID(), izh2);
            }
        }
    }

    private boolean d(jtz jtz2) {
        String string = kqo.qR(jtz2.getName());
        return Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", string);
    }

    private boolean cI(String string) {
        String string2 = kqo.qR(string);
        if (!(string2 = string2.toLowerCase()).startsWith("terrain_")) {
            return false;
        }
        return Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", string2 = string2.substring("terrain_".length()));
    }

    public final boolean cgf() {
        return this.kKc;
    }

    public final void oh(boolean bl2) {
        this.kKc = bl2;
    }

    public SFGUID bIp() {
        return this.cWf;
    }

    public void ip(SFGUID sFGUID) {
        this.cWf = sFGUID;
    }
}

