// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class lug {
    private SFGUID pdx;
    private lri bejy;
    private SFIOManager adr;
    private nmk hlo = new nmk(0, 3);
    private lum bhwn = null;
    private nga aafr;
    private boolean biap = true;
    private lvo vji = null;

    public lug(SFGUID sFGUID) {
        this.bln(sFGUID);
    }

    public lug(SFGUID sFGUID, SFIOManager sFIOManager) {
        this.bln(sFGUID);
        this.adr = sFIOManager;
        this.bejy = this.adr.qly();
        this.bhwn.aaa(this.bejy.qma());
    }

    private void bln(SFGUID sFGUID) {
        this.vji = SFDarkfallConfig.bpli ? new lvo(false) : new lvo(true);
        this.pdx = sFGUID;
        this.qoz();
    }

    private void qoz() {
        if (SFDarkfallConfig.bpli) {
            this.biap = false;
        }
        this.bhwn = new lum(this.pdx);
        this.aafr = ngb.sbn().ajt(this.pdx.getNodeID(), this.pdx.getObjectSpaceGUID());
    }

    public ccb bic(String object) {
        object = "xml-files/server/vendor/vendors/" + (String)object;
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        ccb ccb2 = this.aah(document);
        if (ccb2 == null) {
            return null;
        }
        ccb2.aln(lqq.bfc((String)object));
        return ccb2;
    }

    private ccb aah(Document document) {
        ccb ccb2 = null;
        Node node = lrq.aaa("SFInteractionTemplate", (Node)document);
        if (node == null) {
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return null;
        }
        Node node2 = lrq.aaa("SFInteraction", node);
        if (node2 == null) {
            return null;
        }
        ccb2 = this.bhwn.aac(node2, true);
        if (ccb2 == null) assert (false) : "Nodeparser returned a NULL Interaction";
        return ccb2;
    }

    public czb aaa(ccb ccb2) {
        Object object;
        String[] stringArray;
        Object object2;
        int n;
        SFPhysicalObject sFPhysicalObject;
        block51: {
            agi agi2;
            assert (this.bejy != null) : "FileManager is null. Wrong constructor used!";
            int n2 = SFGamelogicInfo.sby().arm(ccb2.fka());
            if (n2 <= 0) {
                nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() InteractionResourceDescriptionFile is invalid: '" + ccb2.fka() + "'");
                assert (false);
                return null;
            }
            sFPhysicalObject = this.bhwn.aav(n2, ccb2.getGUID(), null);
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Resource '" + ccb2.fka() + "' could not be created for Interaction [" + ccb2.getObjectDescriptionFilename() + "]");
                assert (false);
                return null;
            }
            if (sFPhysicalObject instanceof czb) {
                ((czb)sFPhysicalObject).bme(ccb2.fkf());
            } else {
                nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Resource is not instanceof SFVendorObjectServer.");
                assert (false);
            }
            this.aab(1033, sFPhysicalObject.getGUID(), ccb2.getGUID());
            cqv cqv2 = sFPhysicalObject.gvw();
            if (cqv2 == null || cqv2.gat() == null) {
                return null;
            }
            if (this.biap) {
                this.bejy.aaq(sFPhysicalObject);
            }
            ccb2.alp(cqv2.getFileName());
            ccb2.aqh(sFPhysicalObject.getGUID());
            agi agi3 = (agi)sFPhysicalObject.gvx().acx(1328);
            if (agi3 == null) {
                agi3 = new agi();
                agi3.setType(1328);
                sFPhysicalObject.gvx().aab(agi3);
            }
            if ((agi2 = (agi)sFPhysicalObject.gvx().acx(1392)) == null) {
                agi2 = new agi();
                agi2.setType(1392);
                sFPhysicalObject.gvx().aab(agi2);
            }
            agi3.ach(ccb2.ffu());
            agi2.ach(ccb2.fjx());
            if (sFPhysicalObject.gdz() == null) {
                assert (cqv2.getGUID() != null);
                cjc cjc2 = this.aab(ccb2);
                cjc2.setGUID(cqv2.getGUID());
                if (this.biap) {
                    this.bejy.aaq(cjc2);
                }
                this.aab(1027, sFPhysicalObject.getGUID(), cjc2.getGUID());
            } else {
                sFPhysicalObject.gdz().ado(ccb2.fkb());
                sFPhysicalObject.gdz().aag(ccb2.fkc());
            }
            n = ccb2.ffy();
            object2 = new lxd();
            stringArray = null;
            object = ccb2.fjy();
            assert (object != null);
            int n3 = ((String[])object).length;
            for (int i = 0; i < n3; ++i) {
                object[i] = "xml-files/server/resourcecontainers/shop inventory/" + object[i];
            }
            Object[] objectArray = ccb2.fjw();
            int n4 = objectArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                objectArray[n3] = "xml-files/server/vendor/trainingtemplates/" + objectArray[n3];
            }
            try {
                stringArray = ((lxd)object2).aaa((String[])object, true);
                ((lxd)object2).aaa((ceg)stringArray, (String[])objectArray);
                stringArray.setObjectType(63);
                stringArray.aac(SFInventoryConstants$InventoryType.INVENTORY_VENDOR);
                stringArray.setGUID(this.bejy.azx(this.pdx));
                if (this.biap) {
                    this.bejy.aaq((SFObject)stringArray);
                }
            }
            catch (acf acf2) {
                nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Vendor inventory/services failed to parse; inventory files=" + Arrays.toString((Object[])object) + " service files=" + Arrays.toString(objectArray) + " : " + String.valueOf(acf2));
                nhv.aad("SFInteractionParser", acf2);
                if (biaq) break block51;
                throw new AssertionError();
            }
        }
        if (stringArray == null) {
            String string = "ServerInventory is null!";
            assert (false) : string;
            return null;
        }
        if (stringArray.getGUID() == null) {
            nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Vendor inventory has no GUID (parse failed above); skipping this vendor rather than sending a relation with a null endpoint. inventory files=" + Arrays.toString((Object[])object));
            return null;
        }
        this.aac((cdb)stringArray);
        this.aab(1030, ccb2.getGUID(), stringArray.getGUID());
        if ((n & 1) > 0) {
            object2 = new cbo();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 4) > 0) {
            object2 = new cbv();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            stringArray = ccb2.fjz();
            object = new lsp();
            for (int i = 0; i < stringArray.length; ++i) {
                String string = stringArray[i];
                try {
                    SFQuestDefinition sFQuestDefinition = ((lsp)object).bgs(string);
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)sFQuestDefinition;
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = SFGamelogicInfo.sec().cgc(sFComplexQuestDefinitionNew.ID);
                    if (sFComplexQuestDefinitionNew2 != null) {
                        sFComplexQuestDefinitionNew.QuestEndText = sFComplexQuestDefinitionNew2.QuestEndText;
                        sFComplexQuestDefinitionNew.QuestStartText = sFComplexQuestDefinitionNew2.QuestStartText;
                        sFComplexQuestDefinitionNew.ShortDescription = sFComplexQuestDefinitionNew2.ShortDescription;
                        sFComplexQuestDefinitionNew.Name = sFComplexQuestDefinitionNew2.Name;
                        ((cbv)object2).aaa(sFComplexQuestDefinitionNew);
                        continue;
                    }
                    nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Quest :" + sFComplexQuestDefinitionNew.Name + " has been removed from Quest Definition Manager.");
                    nhv.aav(5, "SFInteractionParser", "setupInteractionLogicComponents() Removing from Vendor :" + sFPhysicalObject.gwo());
                    continue;
                }
                catch (acf acf3) {
                    // empty catch block
                }
            }
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 2) > 0) {
            object2 = new cbx();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 8) > 0) {
            object2 = new cca();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x80) == 0 && !bzt.ckp(ccb2.fka())) {
            object2 = new cbp();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x20) > 0) {
            object2 = new cby();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x40) > 0) {
            object2 = new cbn();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x100) > 0) {
            object2 = new qwu();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x200) > 0) {
            object2 = new rkp();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x400) > 0) {
            object2 = new rko();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        if ((n & 0x80) > 0) {
            object2 = new cbq();
            ((SFObject)object2).setGUID(this.bejy.azx(this.pdx));
            if (this.biap) {
                this.bejy.aaq((SFObject)object2);
            }
            this.aab(1029, ccb2.getGUID(), ((SFObject)object2).getGUID());
        }
        return (czb)sFPhysicalObject;
    }

    public cjc aab(ccb ccb2) {
        cjb cjb2 = this.vji.aad(ccb2.fkd(), SFMeshObjectConstants$MeshTypes.MESH_FOR_VENDOR);
        if (SFDarkfallConfig.bpli) {
            assert (cjb2 instanceof dwx);
            ((dwx)cjb2).aln(ccb2.fjx());
        }
        cjb2.ado(ccb2.fkb());
        cjb2.aag(ccb2.fkc());
        return cjb2;
    }

    private void aac(cdb cdb2) {
        Iterator iterator = cdb2.fmi().fqr().values().iterator();
        cem cem2 = null;
        while (iterator.hasNext()) {
            cem2 = (cem)iterator.next();
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            if (cem2.frw().getGUID().getObjectSpaceGUID() != 0) continue;
            cem2.frw().ath(this.aafr.kbu());
        }
    }

    private void aab(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.biap) {
            gnj gnj2 = (gnj)this.adr.aac(769);
            gnj2.bfa(this.pdx);
            gnj2.aal(this.pdx);
            gnj2.RelationType = n;
            gnj2.gym = sFGUID;
            gnj2.gyn = sFGUID2;
            this.adr.aaa(gnj2);
        }
    }
}

