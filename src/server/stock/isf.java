// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class isf {
    private hhc bi = new hhc(0, 1);
    private hjh aC = null;
    private SFGUID cKV = null;
    private boolean hBl = true;
    private boolean jfx = false;
    private Map jfy = kvs.cgz();
    private final boolean bX = false;
    fro fVR;

    public isf(SFGUID sFGUID) {
        this.cKV = sFGUID;
        if (this.cKV == null) {
            dkh.c(5, this.getClass().getName(), "OSGUID is null!");
            assert (false) : "Did this get your attention?";
        }
        this.fVR = lp.hR().i(this.cKV.getNodeID(), this.cKV.getObjectSpaceGUID());
        this.aC = new hjh(this.cKV);
    }

    private SFGUID ul(int n2) {
        return this.fVR.ul(n2);
    }

    public gqn a(Node node, ffz ffz2) {
        this.b(node, ffz2);
        if (ffz2.aOE() == 3) {
            node = jqv.f("CellList", node);
        }
        this.c(node, ffz2);
        return this.b(ffz2);
    }

    public gqn a(ffz ffz2) {
        Document document = null;
        String string = "xml-files/object/collection/" + ffz2.getObjectDescriptionFilename();
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "parseCollection() : Could not parse Collection SFFile [" + string + "]. [*] Reason: \n" + kfc2);
        }
        if (document == null) {
            dkh.c(5, "spenefett.io.xml.objectdescparser.SFCollectionDescFileParser", "parseCollection() : Could not Parse Collectionfile [" + string + "]");
            return null;
        }
        Node node = jqv.f("SFObjectCollectionDescription", document.getDocumentElement());
        if (node == null) {
            node = jqv.f("SFObjectModuleCollectionDescription", document.getDocumentElement());
        }
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "Collection SFFile [" + string + "] is invalid!");
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "parseCollection() : Cannot find version!");
            return null;
        }
        if (!hhc2.b(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Collection SFFile [" + string + "], version (" + hhc2.getMajor() + "." + hhc2.getMinor() + ") not supported!");
            return null;
        }
        this.b(node, ffz2);
        if (ffz2.aOE() == 3) {
            node = jqv.f("CellList", node);
        }
        this.c(node, ffz2);
        return this.b(ffz2);
    }

    private void b(Node node, ffz ffz2) {
        Node node2 = null;
        node2 = jqv.f("SFObjectCollectionType", node);
        if (node2 != null) {
            int n2 = jqv.dO(node2);
            ffz2.tb(n2);
            if (n2 == 1 || n2 == 3) {
                // empty if block
            }
        }
        if (ffz2.aOE() == 3) {
            node2 = jqv.f("CellSize", node);
            if (node2 != null) {
                ffz2.gf(jqv.dL(node2));
            }
            if ((node2 = jqv.f("GridDimension", node)) != null) {
                ffz2.d(jqv.dT(node2));
            }
            if ((node2 = jqv.f("ShowGridLines", node)) != null) {
                ffz2.setShowGrid(jqv.dQ(node2));
            }
        }
    }

    private void c(Node node, ffz ffz2) {
        Object var3_3 = null;
        this.jfy.clear();
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                if (nodeList.item(i2).getNodeType() == 3 || nodeList.item(i2).getNodeType() == 8) continue;
                boolean bl2 = true;
                kof kof2 = this.aC.cg(nodeList.item(i2));
                if (kof2 == null) continue;
                if (kof2 instanceof hxq) {
                    n n2 = (n)this.jfy.get(kof2.getObjectDescriptionFilename());
                    if (n2 != null && this.jfx && n2.equals(((hxq)kof2).byU())) {
                        String string = "FOUND DUPLICATE CELL at Position: " + n2 + " For Collection[" + ffz2.getObjectDescriptionFilename() + "]";
                        dkh.c(5, this.getClass().getName(), string);
                        assert (false) : string;
                        continue;
                    }
                    this.jfy.put(kof2.getObjectDescriptionFilename(), ((hxq)kof2).byU());
                } else if (kof2 instanceof frs) {
                    dkh.c(5, this.getClass().getSimpleName(), "traverseCollectionNode() : LobjectObjectDesc not supported!");
                } else if (kof2 instanceof ffz) {
                    this.a(kof2, ffz2);
                    bl2 = false;
                    kof2 = this.a((ffz)kof2);
                }
                if (bl2) {
                    this.a(kof2, ffz2);
                }
                ffz2.ac(kof2);
            }
        }
    }

    private gqn b(ffz ffz2) {
        this.fVR.ho(ffz2.getGUID());
        gqn gqn2 = null;
        if (ffz2.aOE() == 1) {
            gqn2 = this.c(ffz2);
        } else if (ffz2.aOE() == 3) {
            gqn2 = this.d(ffz2);
        }
        return gqn2;
    }

    private void a(Object object, ffz ffz2) {
        if (object instanceof bnz && object instanceof kof) {
            if (ffz2.aOE() != 3) {
                bnz bnz2 = (bnz)object;
                SFVector3 sFVector3 = bnz2.getPosition();
                sFVector3.add(ffz2.getPosition());
                bnz2.setPosition(sFVector3);
            }
        } else if (object instanceof lqg && ffz2.aOE() != 3) {
            lqg lqg2 = (lqg)object;
            SFVector3 sFVector3 = lqg2.getTargetPosition();
            if (sFVector3 != null) {
                sFVector3.add(ffz2.getPosition());
                dkh.c(0, this.getClass().getName(), "Setting new Target position: " + sFVector3 + " in SpecialEffectObject: " + lqg2.getSpecialEffectName());
                lqg2.setTargetPosition(sFVector3);
            }
            if ((sFVector3 = lqg2.getSourcePosition()) != null) {
                sFVector3.add(ffz2.getPosition());
                dkh.c(0, this.getClass().getName(), "Setting new Source position: " + sFVector3 + " in SpecialEffectObject: " + lqg2.getSpecialEffectName());
                lqg2.setSourcePosition(sFVector3);
            }
        }
    }

    private void a(SFVector3 sFVector3, ffz ffz2) {
        if (ffz2.aOE() != 3) {
            sFVector3.add(ffz2.getPosition());
        }
    }

    public void b(gqn gqn2) {
        int n2;
        Map map2 = gqn2.bii();
        ArrayList arrayList = kvs.Il(gqn2.bih().size());
        kof kof22 = null;
        ArrayList arrayList2 = kvs.cgy();
        for (kof kof22 : map2.values()) {
            if (kof22 instanceof abg) {
                arrayList2.add(kof22);
                continue;
            }
            arrayList.add(kof22);
        }
        for (Object object : map2.values()) {
            if (object instanceof hxq) {
                object = ((hxq)object).byV();
            }
            if (object instanceof kof) {
                kof22 = (kof)object;
                n n3 = null;
                if (gqn2 instanceof jxm) {
                    n3 = ((jxm)gqn2).bVH().he(kof22.getGUID());
                    this.C(kof22);
                    if (n3 == null) continue;
                    ((jxm)gqn2).bVH().a(n3, kof22.getGUID());
                    continue;
                }
                this.C(kof22);
                continue;
            }
            dkh.c(5, this.getClass().getName(), "Cannot fix GUID for Obj" + object + "!");
        }
        this.v(map2);
        map2.clear();
        int n4 = arrayList.size();
        for (n2 = 0; n2 < n4; ++n2) {
            kof22 = (kof)arrayList.get(n2);
            map2.put(kof22.getGUID(), kof22);
        }
        n4 = arrayList2.size();
        for (n2 = 0; n2 < n4; ++n2) {
            kof22 = (kof)arrayList2.get(n2);
            map2.put(kof22.getGUID(), kof22);
        }
    }

    private void C(kof kof2) {
        SFGUID sFGUID = kof2.getGUID();
        if (sFGUID.getObjectSpaceGUID() == bvd.cUE.getObjectSpaceGUID()) {
            sFGUID = this.fVR.bk(this.cKV);
            kof2.setGUID(sFGUID);
        } else {
            this.fVR.ho(sFGUID);
        }
    }

    private void v(Map map2) {
        Object var2_22 = null;
        for (Object var2_22 : map2.values()) {
            abg abg2;
            if (!(var2_22 instanceof abg) || (abg2 = (abg)var2_22).getRelationType() != 1025) continue;
            SFGUID sFGUID = abg2.rG();
            SFGUID sFGUID2 = this.ul(sFGUID.getObjectGUID());
            esw esw2 = (esw)map2.get(sFGUID);
            if (esw2 == null) {
                esw2 = (esw)map2.get(sFGUID2);
            }
            SFGUID sFGUID3 = abg2.rH();
            SFGUID sFGUID4 = this.ul(sFGUID3.getObjectGUID());
            esw esw3 = (esw)map2.get(sFGUID3);
            if (esw3 == null) {
                esw3 = (esw)map2.get(sFGUID4);
            }
            if (esw2 != null && esw3 != null) {
                SFGUID sFGUID5 = abg2.getGUID();
                int n2 = abg2.getRelationType();
                abg2.reset();
                abg2.setGUID(sFGUID5);
                abg2.setRelationType(n2);
                abg2.aI(esw2.getGUID());
                abg2.aJ(esw3.getGUID());
                dkh.c(1, "SFCollectionDescFileParser.traverseObjectCollection", "Relation Type [" + abg2.getRelationType() + "], StartPoint(GU)ID:" + sFGUID + ", EndPoint(GU)ID:" + sFGUID3);
                continue;
            }
            dkh.c(5, this.getClass().getName(), "Found no Object for StartPointGUID " + sFGUID + ", or EndPointGUID " + sFGUID3);
            dkh.c(5, this.getClass().getName(), "Found no Object for StartPointGUID " + sFGUID2 + ", or EndPointGUID " + sFGUID4);
        }
    }

    private gqn c(ffz ffz2) {
        gqn gqn2 = null;
        Object var3_3 = null;
        if (ffz2.aOE() == 1) {
            gqn2 = new gqn();
            gqn2.kJ(this.hBl);
            gqn2.setGUID(ffz2.getGUID());
            gqn2.wY(ffz2.aOE());
            gqn2.setPosition(ffz2.getPosition());
            gqn2.setRotation(ffz2.getRotation());
            gqn2.setScale(ffz2.getScale());
            gqn2.kK(ffz2.getObjectDescriptionFilename());
            Map map2 = ffz2.aOD();
            kof kof22 = null;
            ArrayList arrayList = kvs.cgy();
            for (kof kof22 : map2.values()) {
                if (kof22 instanceof abg) continue;
                gqn2.a(kof22);
            }
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                gqn2.a((kof)arrayList.get(i2));
            }
        } else assert (false) : "Could not make ObjectCollection. Wrong type [" + ffz2.aOE() + "]";
        return gqn2;
    }

    private jxm d(ffz ffz2) {
        jxm jxm2 = null;
        Object var3_3 = null;
        if (ffz2.aOE() == 3) {
            jxm2 = new jxm(ffz2.aCK());
            jxm2.kJ(this.hBl);
            jxm2.setGUID(ffz2.getGUID());
            jxm2.wY(ffz2.aOE());
            jxm2.setPosition(ffz2.getPosition());
            jxm2.setRotation(ffz2.getRotation());
            jxm2.setScale(ffz2.getScale());
            jxm2.kK(ffz2.getObjectDescriptionFilename());
            jxm2.gf(ffz2.aOG());
            jxm2.setShowGrid(ffz2.aOF());
            Map map2 = ffz2.aOD();
            kof kof22 = null;
            hxq hxq2 = null;
            for (kof kof22 : map2.values()) {
                if (!(kof22 instanceof hxq)) continue;
                hxq2 = (hxq)kof22;
                if (hxq2.byV() instanceof ffz) {
                    ffz ffz3 = (ffz)hxq2.byV();
                    SFVector3 sFVector3 = jxm2.bVH().h(hxq2.byU());
                    ffz3.setPosition(sFVector3);
                    gqn gqn2 = this.a(ffz3);
                    if (gqn2 != null) {
                        dkh.c(0, ".", "Adding Nested ObjectCollection [" + gqn2.big() + "], with Pos:" + sFVector3);
                        hxq2.z(gqn2);
                        jxm2.a(hxq2);
                        continue;
                    }
                    dkh.c(5, this.getClass().getName(), "Collection Contained Within Module Collection could not be parsed! Returned NULL");
                    assert (false);
                    continue;
                }
                jxm2.a(hxq2);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot create ModuleCollection. WRONG TYPE [" + ffz2.aOE() + "]");
            assert (false);
        }
        return jxm2;
    }

    public void kJ(boolean bl2) {
        this.hBl = bl2;
    }
}

