// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ltu {
    private nmk hlo = new nmk(0, 1);
    private lum bhwn = null;
    private SFGUID pdx = null;
    private boolean mcz = true;
    private boolean bhwo = false;
    private Map bhwp = ner.rzk();
    private final boolean bhwq = false;
    nga aafr;

    public ltu(SFGUID sFGUID) {
        this.pdx = sFGUID;
        if (this.pdx == null) {
            nhv.aav(5, this.getClass().getName(), "OSGUID is null!");
            assert (false) : "Did this get your attention?";
        }
        this.aafr = ngb.sbn().ajt(this.pdx.getNodeID(), this.pdx.getObjectSpaceGUID());
        this.bhwn = new lum(this.pdx);
    }

    private SFGUID dlu(int n) {
        return this.aafr.dlu(n);
    }

    public bps aaa(Node node, bpu bpu2) {
        this.aab(node, bpu2);
        if (bpu2.esw() == 3) {
            node = lrq.aaa("CellList", node);
        }
        this.aac(node, bpu2);
        return this.aab(bpu2);
    }

    public bps aaa(bpu bpu2) {
        Document document = null;
        String string = "xml-files/object/collection/" + bpu2.getObjectDescriptionFilename();
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "parseCollection() : Could not parse Collection SFFile [" + string + "]. [*] Reason: \n" + String.valueOf(acn2));
        }
        if (document == null) {
            nhv.aav(5, "spenefett.io.xml.objectdescparser.SFCollectionDescFileParser", "parseCollection() : Could not Parse Collectionfile [" + string + "]");
            return null;
        }
        Node node = lrq.aaa("SFObjectCollectionDescription", document.getDocumentElement());
        if (node == null) {
            node = lrq.aaa("SFObjectModuleCollectionDescription", document.getDocumentElement());
        }
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "Collection SFFile [" + string + "] is invalid!");
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "parseCollection() : Cannot find version!");
            return null;
        }
        if (!nmk2.aab(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Collection SFFile [" + string + "], version (" + nmk2.smh() + "." + nmk2.smi() + ") not supported!");
            return null;
        }
        this.aab(node, bpu2);
        if (bpu2.esw() == 3) {
            node = lrq.aaa("CellList", node);
        }
        this.aac(node, bpu2);
        return this.aab(bpu2);
    }

    private void aab(Node node, bpu bpu2) {
        Node node2 = null;
        node2 = lrq.aaa("SFObjectCollectionType", node);
        if (node2 != null) {
            int n = lrq.abd(node2);
            bpu2.axb(n);
            if (n == 1 || n == 3) {
                // empty if block
            }
        }
        if (bpu2.esw() == 3) {
            node2 = lrq.aaa("CellSize", node);
            if (node2 != null) {
                bpu2.aga(lrq.aba(node2));
            }
            if ((node2 = lrq.aaa("GridDimension", node)) != null) {
                bpu2.aac(lrq.abi(node2));
            }
            if ((node2 = lrq.aaa("ShowGridLines", node)) != null) {
                bpu2.ajc(lrq.abf(node2));
            }
        }
    }

    private void aac(Node node, bpu bpu2) {
        Object var3_3 = null;
        this.bhwp.clear();
        if (node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                if (nodeList.item(i).getNodeType() == 3 || nodeList.item(i).getNodeType() == 8) continue;
                boolean bl = true;
                SFObject sFObject = this.bhwn.aeq(nodeList.item(i));
                if (sFObject == null) continue;
                if (sFObject instanceof duy) {
                    ngl ngl2 = (ngl)this.bhwp.get(sFObject.getObjectDescriptionFilename());
                    if (ngl2 != null && this.bhwo && ngl2.equals(((duy)sFObject).jsr())) {
                        String string = "FOUND DUPLICATE CELL at Position: " + String.valueOf(ngl2) + " For Collection[" + bpu2.getObjectDescriptionFilename() + "]";
                        nhv.aav(5, this.getClass().getName(), string);
                        assert (false) : string;
                        continue;
                    }
                    this.bhwp.put(sFObject.getObjectDescriptionFilename(), ((duy)sFObject).jsr());
                } else if (sFObject instanceof cgg) {
                    nhv.aav(5, this.getClass().getSimpleName(), "traverseCollectionNode() : LobjectObjectDesc not supported!");
                } else if (sFObject instanceof bpu) {
                    this.aaa(sFObject, bpu2);
                    bl = false;
                    sFObject = this.aaa((bpu)sFObject);
                }
                if (bl) {
                    this.aaa(sFObject, bpu2);
                }
                bpu2.aak(sFObject);
            }
        }
    }

    private bps aab(bpu bpu2) {
        this.aafr.azw(bpu2.getGUID());
        bps bps2 = null;
        if (bpu2.esw() == 1) {
            bps2 = this.aac(bpu2);
        } else if (bpu2.esw() == 3) {
            bps2 = this.aad(bpu2);
        }
        return bps2;
    }

    private void aaa(Object object, bpu bpu2) {
        if (object instanceof bbj && object instanceof SFObject) {
            if (bpu2.esw() != 3) {
                bbj bbj2 = (bbj)object;
                SFVector3 sFVector3 = bbj2.getPosition();
                sFVector3.add(bpu2.getPosition());
                bbj2.setPosition(sFVector3);
            }
        } else if (object instanceof njt && bpu2.esw() != 3) {
            njt njt2 = (njt)object;
            SFVector3 sFVector3 = njt2.ske();
            if (sFVector3 != null) {
                sFVector3.add(bpu2.getPosition());
                nhv.aav(0, this.getClass().getName(), "Setting new Target position: " + String.valueOf(sFVector3) + " in SpecialEffectObject: " + njt2.skd());
                njt2.akf(sFVector3);
            }
            if ((sFVector3 = njt2.skc()) != null) {
                sFVector3.add(bpu2.getPosition());
                nhv.aav(0, this.getClass().getName(), "Setting new Source position: " + String.valueOf(sFVector3) + " in SpecialEffectObject: " + njt2.skd());
                njt2.ake(sFVector3);
            }
        }
    }

    private void aaa(SFVector3 sFVector3, bpu bpu2) {
        if (bpu2.esw() != 3) {
            sFVector3.add(bpu2.getPosition());
        }
    }

    public void aaa(bps bps2) {
        int n;
        Map map2 = bps2.esn();
        ArrayList arrayList = ner.dwb(bps2.esm().size());
        SFObject sFObject2 = null;
        ArrayList arrayList2 = ner.rzj();
        for (SFObject sFObject2 : map2.values()) {
            if (sFObject2 instanceof dyr) {
                arrayList2.add(sFObject2);
                continue;
            }
            arrayList.add(sFObject2);
        }
        for (Object object : map2.values()) {
            if (object instanceof duy) {
                object = ((duy)object).jss();
            }
            if (object instanceof SFObject) {
                sFObject2 = (SFObject)object;
                ngl ngl2 = null;
                if (bps2 instanceof bpv) {
                    ngl2 = ((bpv)bps2).eta().bne(sFObject2.getGUID());
                    this.aas(sFObject2);
                    if (ngl2 == null) continue;
                    ((bpv)bps2).eta().aaa(ngl2, sFObject2.getGUID());
                    continue;
                }
                this.aas(sFObject2);
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "Cannot fix GUID for Obj" + String.valueOf(object) + "!");
        }
        this.aay(map2);
        map2.clear();
        int n2 = arrayList.size();
        for (n = 0; n < n2; ++n) {
            sFObject2 = (SFObject)arrayList.get(n);
            map2.put(sFObject2.getGUID(), sFObject2);
        }
        n2 = arrayList2.size();
        for (n = 0; n < n2; ++n) {
            sFObject2 = (SFObject)arrayList2.get(n);
            map2.put(sFObject2.getGUID(), sFObject2);
        }
    }

    private void aas(SFObject sFObject) {
        SFGUID sFGUID = sFObject.getGUID();
        if (sFGUID.getObjectSpaceGUID() == net.bovv.getObjectSpaceGUID()) {
            sFGUID = this.aafr.azx(this.pdx);
            sFObject.setGUID(sFGUID);
        } else {
            this.aafr.azw(sFGUID);
        }
    }

    private void aay(Map map2) {
        Object var2_22 = null;
        for (Object var2_22 : map2.values()) {
            dyr dyr2;
            if (!(var2_22 instanceof dyr) || (dyr2 = (dyr)var2_22).getRelationType() != 1025) continue;
            SFGUID sFGUID = dyr2.ccb();
            SFGUID sFGUID2 = this.dlu(sFGUID.getObjectGUID());
            cgf cgf2 = (cgf)map2.get(sFGUID);
            if (cgf2 == null) {
                cgf2 = (cgf)map2.get(sFGUID2);
            }
            SFGUID sFGUID3 = dyr2.ccc();
            SFGUID sFGUID4 = this.dlu(sFGUID3.getObjectGUID());
            cgf cgf3 = (cgf)map2.get(sFGUID3);
            if (cgf3 == null) {
                cgf3 = (cgf)map2.get(sFGUID4);
            }
            if (cgf2 != null && cgf3 != null) {
                SFGUID sFGUID5 = dyr2.getGUID();
                int n = dyr2.getRelationType();
                dyr2.reset();
                dyr2.setGUID(sFGUID5);
                dyr2.setRelationType(n);
                dyr2.aiq(cgf2.getGUID());
                dyr2.air(cgf3.getGUID());
                nhv.aav(1, "SFCollectionDescFileParser.traverseObjectCollection", "Relation Type [" + dyr2.getRelationType() + "], StartPoint(GU)ID:" + String.valueOf(sFGUID) + ", EndPoint(GU)ID:" + String.valueOf(sFGUID3));
                continue;
            }
            nhv.aav(5, this.getClass().getName(), "Found no Object for StartPointGUID " + String.valueOf(sFGUID) + ", or EndPointGUID " + String.valueOf(sFGUID3));
            nhv.aav(5, this.getClass().getName(), "Found no Object for StartPointGUID " + String.valueOf(sFGUID2) + ", or EndPointGUID " + String.valueOf(sFGUID4));
        }
    }

    private bps aac(bpu bpu2) {
        bps bps2 = null;
        Object var3_3 = null;
        if (bpu2.esw() == 1) {
            bps2 = new bps();
            bps2.aja(this.mcz);
            bps2.setGUID(bpu2.getGUID());
            bps2.awz(bpu2.esw());
            bps2.setPosition(bpu2.getPosition());
            bps2.setRotation(bpu2.getRotation());
            bps2.setScale(bpu2.getScale());
            bps2.akg(bpu2.getObjectDescriptionFilename());
            Map map2 = bpu2.esv();
            SFObject sFObject2 = null;
            ArrayList arrayList = ner.rzj();
            for (SFObject sFObject2 : map2.values()) {
                if (sFObject2 instanceof dyr) continue;
                bps2.aaa(sFObject2);
            }
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                bps2.aaa((SFObject)arrayList.get(i));
            }
        } else assert (false) : "Could not make ObjectCollection. Wrong type [" + bpu2.esw() + "]";
        return bps2;
    }

    private bpv aad(bpu bpu2) {
        bpv bpv2 = null;
        Object var3_3 = null;
        if (bpu2.esw() == 3) {
            bpv2 = new bpv(bpu2.esx());
            bpv2.aja(this.mcz);
            bpv2.setGUID(bpu2.getGUID());
            bpv2.awz(bpu2.esw());
            bpv2.setPosition(bpu2.getPosition());
            bpv2.setRotation(bpu2.getRotation());
            bpv2.setScale(bpu2.getScale());
            bpv2.akg(bpu2.getObjectDescriptionFilename());
            bpv2.aga(bpu2.esz());
            bpv2.ajc(bpu2.esy());
            Map map2 = bpu2.esv();
            SFObject sFObject2 = null;
            duy duy2 = null;
            for (SFObject sFObject2 : map2.values()) {
                if (!(sFObject2 instanceof duy)) continue;
                duy2 = (duy)sFObject2;
                if (duy2.jss() instanceof bpu) {
                    bpu bpu3 = (bpu)duy2.jss();
                    SFVector3 sFVector3 = bpv2.eta().aaj(duy2.jsr());
                    bpu3.setPosition(sFVector3);
                    bps bps2 = this.aaa(bpu3);
                    if (bps2 != null) {
                        nhv.aav(0, ".", "Adding Nested ObjectCollection [" + bps2.esl() + "], with Pos:" + String.valueOf(sFVector3));
                        duy2.aak(bps2);
                        bpv2.aaa(duy2);
                        continue;
                    }
                    nhv.aav(5, this.getClass().getName(), "Collection Contained Within Module Collection could not be parsed! Returned NULL");
                    assert (false);
                    continue;
                }
                bpv2.aaa(duy2);
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot create ModuleCollection. WRONG TYPE [" + bpu2.esw() + "]");
            assert (false);
        }
        return bpv2;
    }

    public void aja(boolean bl) {
        this.mcz = bl;
    }
}

