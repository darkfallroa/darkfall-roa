// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.io.SFIOManager;
import spenefett.util.SFGUID;

public class fcf {
    private SFGUID cKV;
    private lov fVQ;
    private SFIOManager fzY;
    private hhc bi = new hhc(0, 3);
    private hjh aC = null;
    private fro fVR;
    private boolean fVS = true;
    private avq eBu = null;

    public fcf(SFGUID sFGUID) {
        this.gG(sFGUID);
    }

    public fcf(SFGUID sFGUID, SFIOManager sFIOManager) {
        this.gG(sFGUID);
        this.fzY = sFIOManager;
        this.fVQ = this.fzY.ccg();
        this.aC.a(this.fVQ.cci());
    }

    private void gG(SFGUID sFGUID) {
        this.eBu = hip.iep ? new avq(false) : new avq(true);
        this.cKV = sFGUID;
        this.aMP();
    }

    private void aMP() {
        if (hip.iep) {
            this.fVS = false;
        }
        this.aC = new hjh(this.cKV);
        this.fVR = lp.hR().i(this.cKV.getNodeID(), this.cKV.getObjectSpaceGUID());
    }

    public inn iM(String string) {
        string = "xml-files/server/vendor/vendors/" + string;
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        inn inn2 = this.o(document);
        if (inn2 == null) {
            return null;
        }
        inn2.ma(kqo.qK(string));
        return inn2;
    }

    private inn o(Document document) {
        inn inn2 = null;
        Node node = jqv.f("SFInteractionTemplate", document);
        if (node == null) {
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            return null;
        }
        Node node2 = jqv.f("SFInteraction", node);
        if (node2 == null) {
            return null;
        }
        inn2 = this.aC.d(node2, true);
        if (inn2 == null) assert (false) : "Nodeparser returned a NULL Interaction";
        return inn2;
    }

    public jlu a(inn inn2) {
        Object object;
        String[] stringArray;
        Object object2;
        int n2;
        gcu gcu2;
        block44: {
            eme eme2;
            assert (this.fVQ != null) : "FileManager is null. Wrong constructor used!";
            int n3 = hsj.bvJ().getType(inn2.bHo());
            if (n3 <= 0) {
                dkh.c(5, "SFInteractionParser", "setupInteractionLogicComponents() InteractionResourceDescriptionFile is invalid: '" + inn2.bHo() + "'");
                assert (false);
                return null;
            }
            gcu2 = this.aC.k(n3, inn2.getGUID(), null);
            if (gcu2 == null) {
                dkh.c(5, "SFInteractionParser", "setupInteractionLogicComponents() Resource '" + inn2.bHo() + "' could not be created for Interaction [" + inn2.getObjectDescriptionFilename() + "]");
                assert (false);
                return null;
            }
            if (gcu2 instanceof jlu) {
                ((jlu)gcu2).tY(inn2.mM());
            } else {
                dkh.c(5, "SFInteractionParser", "setupInteractionLogicComponents() Resource is not instanceof SFVendorObjectServer.");
                assert (false);
            }
            this.c(1033, gcu2.getGUID(), inn2.getGUID());
            ljh ljh2 = gcu2.baX();
            if (ljh2 == null || ljh2.Jq() == null) {
                return null;
            }
            if (this.fVS) {
                this.fVQ.I(gcu2);
            }
            inn2.ob(ljh2.getFileName());
            inn2.gJ(gcu2.getGUID());
            eme eme3 = (eme)gcu2.aup().js(1328);
            if (eme3 == null) {
                eme3 = new eme();
                eme3.setType(1328);
                gcu2.aup().d(eme3);
            }
            if ((eme2 = (eme)gcu2.aup().js(1392)) == null) {
                eme2 = new eme();
                eme2.setType(1392);
                gcu2.aup().d(eme2);
            }
            eme3.ib(inn2.aOf());
            eme2.ib(inn2.btD());
            if (gcu2.bu() == null) {
                assert (ljh2.getGUID() != null);
                bdf bdf2 = this.b(inn2);
                bdf2.setGUID(ljh2.getGUID());
                if (this.fVS) {
                    this.fVQ.I(bdf2);
                }
                this.c(1027, gcu2.getGUID(), bdf2.getGUID());
            } else {
                gcu2.bu().setPosition(inn2.bHp());
                gcu2.bu().setRotation(inn2.bHq());
            }
            n2 = inn2.ced();
            object2 = new eph();
            stringArray = null;
            object = inn2.bHm();
            assert (object != null);
            int n4 = ((String[])object).length;
            for (int i2 = 0; i2 < n4; ++i2) {
                object[i2] = "xml-files/server/resourcecontainers/shop inventory/" + object[i2];
            }
            String[] stringArray2 = inn2.bHl();
            int n5 = stringArray2.length;
            for (n4 = 0; n4 < n5; ++n4) {
                stringArray2[n4] = "xml-files/server/vendor/trainingtemplates/" + stringArray2[n4];
            }
            try {
                stringArray = ((eph)object2).a((String[])object, true);
                ((eph)object2).a((hzz)stringArray, stringArray2);
                stringArray.setObjectType(63);
                stringArray.d(SFInventoryConstants$InventoryType.INVENTORY_VENDOR);
                stringArray.setGUID(this.fVQ.bk(this.cKV));
                if (this.fVS) {
                    this.fVQ.I((kof)stringArray);
                }
            }
            catch (iyg iyg2) {
                if (s) break block44;
                throw new AssertionError();
            }
        }
        if (stringArray == null) {
            String string = "ServerInventory is null!";
            assert (false) : string;
            return null;
        }
        this.b((kna)stringArray);
        this.c(1030, inn2.getGUID(), stringArray.getGUID());
        if ((n2 & 1) > 0) {
            object2 = new fxh();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 4) > 0) {
            object2 = new kqj();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            stringArray = inn2.bHn();
            object = new lin();
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                String string = stringArray[i3];
                try {
                    SFQuestDefinition sFQuestDefinition = ((lin)object).rF(string);
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)sFQuestDefinition;
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = hsj.bwE().ql(sFComplexQuestDefinitionNew.ID);
                    if (sFComplexQuestDefinitionNew2 != null) {
                        sFComplexQuestDefinitionNew.QuestEndText = sFComplexQuestDefinitionNew2.QuestEndText;
                        sFComplexQuestDefinitionNew.QuestStartText = sFComplexQuestDefinitionNew2.QuestStartText;
                        sFComplexQuestDefinitionNew.ShortDescription = sFComplexQuestDefinitionNew2.ShortDescription;
                        sFComplexQuestDefinitionNew.Name = sFComplexQuestDefinitionNew2.Name;
                        ((kqj)object2).b(sFComplexQuestDefinitionNew);
                        continue;
                    }
                    dkh.c(5, "SFInteractionParser", "setupInteractionLogicComponents() Quest :" + sFComplexQuestDefinitionNew.Name + " has been removed from Quest Definition Manager.");
                    dkh.c(5, "SFInteractionParser", "setupInteractionLogicComponents() Removing from Vendor :" + gcu2.bbj());
                    continue;
                }
                catch (iyg iyg3) {
                    // empty catch block
                }
            }
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 2) > 0) {
            object2 = new lvl();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 8) > 0) {
            object2 = new gpi();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 0x80) == 0) {
            object2 = new lbm();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 0x20) > 0) {
            object2 = new gzo();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 0x40) > 0) {
            object2 = new cad();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        if ((n2 & 0x80) > 0) {
            object2 = new ivw();
            ((kof)object2).setGUID(this.fVQ.bk(this.cKV));
            if (this.fVS) {
                this.fVQ.I((kof)object2);
            }
            this.c(1029, inn2.getGUID(), ((kof)object2).getGUID());
        }
        return (jlu)gcu2;
    }

    public bdf b(inn inn2) {
        fr fr2 = this.eBu.a(inn2.bHr(), SFMeshObjectConstants$MeshTypes.MESH_FOR_VENDOR);
        if (hip.iep) {
            assert (fr2 instanceof hnl);
            ((hnl)fr2).ma(inn2.btD());
        }
        fr2.setPosition(inn2.bHp());
        fr2.setRotation(inn2.bHq());
        return fr2;
    }

    private void b(kna kna2) {
        Iterator iterator = kna2.ccW().aoX().values().iterator();
        aji aji2 = null;
        while (iterator.hasNext()) {
            aji2 = (aji)iterator.next();
            assert (aji2.xA() != null);
            assert (aji2.xA().getGUID() != null);
            if (aji2.xA().getGUID().getObjectSpaceGUID() != 0) continue;
            aji2.xA().setGUID(this.fVR.DT());
        }
    }

    private void c(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.fVS) {
            das das2 = (das)this.fzY.g(769);
            das2.hD(this.cKV);
            das2.l(this.cKV);
            das2.RelationType = n2;
            das2.wc = sFGUID;
            das2.wd = sFGUID2;
            this.fzY.a(das2);
        }
    }
}

