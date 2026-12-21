// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bwv
extends bvy {
    private fnn nmb = null;
    private deh hcs = null;
    private cux dwz = null;
    private List nmc = ner.rzj();
    private Map nmd = ner.rzk();
    private int nme = 0;
    private int cnkb = 0;
    private boolean cnkc = false;

    public bwv() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CRAFTING;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2.kor() != 9226) {
            nhv.aav(5, "SFCraftingFO", "doFunction() Invalid message provided: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nmb = (fnn)foo2;
        this.hcs = dhc.aeb(this.nmb.hjm, this.nmb.ResourceType);
        if (this.hcs == null) {
            nhv.aav(5, "SFCraftingFO", "doFunction() No craftingrecipe found for resource '" + ResourceTree.dww(this.nmb.ResourceType) + "'");
            this.fdb();
            return;
        }
        this.dwz = (cux)this.apq(this.nmb.SourceObjectGUID);
        if (this.dwz == null) {
            nhv.aav(5, "SFCraftingFO", "doFunction() Could not find sourceobject " + String.valueOf(this.nmb.SourceObjectGUID));
            this.fdb();
            return;
        }
        if (this.dwz.bes() == null) {
            nhv.aav(5, "SFCraftingFO", "doFunction() Sourceobject " + String.valueOf(this.nmb.SourceObjectGUID) + " has no persistentsessionobject.");
            this.fdb();
            return;
        }
        if (this.dwz.bes().bas()) {
            dek[] dekArray = this.hcs.igb();
            nhv.aav(5, "SFCraftingFO", "doFunction() Skills length: " + dekArray.length);
            for (dek dek2 : dekArray) {
                nhv.aav(5, "SFCraftingFO", "doFunction() Skill: " + dek2.igg());
            }
        }
        if (bwv.eyn(this.hcs.getResourceType()) && this.dwz.hbg() == null) {
            nhv.aav(5, "SFCraftingFO", "doFunction() Sourceobject " + String.valueOf(this.nmb.SourceObjectGUID) + " SFSkillManagerServer is null.");
            this.fdb();
            return;
        }
        this.nme = bwv.aaa(this.hcs, this.dwz.hbg());
        this.nme *= this.nmb.gjm;
        this.cnkb = this.nmb.ResourceType;
        this.wvi();
    }

    private void wvi() {
        if (SFResourceConstants.buv(this.cnkb)) {
            this.aac(this.dwz.getGUID(), this.cnkb, this.nme);
        } else {
            for (int i = 0; i < this.nme; ++i) {
                this.aaa(-1, this.cnkb, this.nmb.SourceObjectGUID, 1);
            }
        }
    }

    private static boolean eyn(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.ujp) && !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ujs);
    }

    public static int aaa(deh deh2, djf djf2) {
        int n = deh2.byd();
        if (djf2 == null || !bwv.eyn(deh2.getResourceType())) {
            return n;
        }
        dhf dhf2 = djf2.bzj(SFSkillConstants.wcl);
        if (dhf2 != null) {
            n = (int)((float)n + dhf2.cce() * 0.05f);
        }
        if ((dhf2 = djf2.bzj(SFSkillConstants.wcm)) != null) {
            n = (int)((float)n + dhf2.cce() * 0.1f);
        }
        return n;
    }

    private boolean wvj() {
        if (this.cnkc || this.hcs == null || !this.hcs.xfn()) {
            return false;
        }
        int n = 0;
        for (int i = 0; i < this.nmb.gjm; ++i) {
            if (!(Math.random() < (double)this.hcs.xfm())) continue;
            ++n;
        }
        if (n <= 0) {
            return false;
        }
        this.cnkc = true;
        this.cnkb = this.hcs.xfl();
        this.nme = n;
        this.nmc.clear();
        this.nmd.clear();
        this.wvi();
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 7994: {
                this.aab((fwv)sFMessageBase);
                break;
            }
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private aft aab(int n, int n2, float f) {
        assert (n > 0);
        assert (n2 > 0);
        assert (f != 0.0f);
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n2);
        if (azm2 == null) {
            nhv.aav(5, "SFCraftingFO", "createEnchantmentAttribute() No enchantmentinfo mapped to " + n2);
            nhv.aav(5, "SFCraftingFO", "createEnchantmentAttribute() Unable to create attribute '" + SFAttributeTypes.adx(n) + "'");
            return null;
        }
        aft aft2 = new aft();
        aft2.setType(n);
        aft2.aeo(n2);
        aft2.aai(f);
        aft2.aaa((int[])null);
        return aft2;
    }

    private void aab(fwv fwv2) {
        assert (this.dwz != null);
        assert (this.dwz.bes() != null);
        if (fwv2.aikm) {
            cdi cdi2;
            if (fwv2.ili == null) {
                nhv.aav(5, "SFCraftingFO", "handleInventoryResourceAddResponse() ItemGUID is null.");
                this.fdb();
                return;
            }
            if (this.cnkc) {
                this.fdb();
                return;
            }
            if (this.nmb.lbw()) {
                this.aaa(this.nmb, true);
            }
            if ((cdi2 = this.dwz.haj().ase(fwv2.ili)) == null) {
                nhv.aav(5, "SFCraftingFO", "handleInventoryResourceAddResponse() Could not find inventoryitem " + String.valueOf(fwv2.ili));
                assert (false);
            } else {
                cej cej2 = cdi2.fnr();
                cej2.gjm = this.nme;
                this.dwz.bes().aaa(cej2, this.nmb.hjm, this.nmb.mvz);
                owi.aaq(this.dwz.bes());
            }
            if (!this.wvj()) {
                this.fdb();
            }
            return;
        }
        this.aaa(-1, this.cnkb, this.nmb.SourceObjectGUID, this.nme);
    }

    private void aaa(gny gny2) {
        assert (this.nmb != null);
        assert (this.hcs != null);
        this.nmc.add(gny2.ajmn);
        if (!SFResourceConstants.buv(this.cnkb) && this.nme > 1 && this.nmc.size() < this.nme) {
            return;
        }
        boolean bl = false;
        for (SFPhysicalObject sFPhysicalObject : this.nmc) {
            Object object;
            if (sFPhysicalObject == null) {
                nhv.aav(5, "SFCraftingFO", "handleResourceCreateResponse() ResourcList returned from resourcemanager is null.");
                if (!this.cnkc && this.nmb.lbw()) {
                    this.aaa(this.nmb, false);
                }
                this.fdb();
                return;
            }
            assert (sFPhysicalObject.gdz() == null);
            assert (sFPhysicalObject.gvw() != null);
            String string = null;
            if (!SFResourceConstants.buv(sFPhysicalObject.getResourceType())) {
                object = (agi)sFPhysicalObject.gvx().acx(1360);
                if (object == null) {
                    object = new agi();
                    ((afm)object).setType(1360);
                    sFPhysicalObject.gvx().aab((afm)object);
                }
                string = this.dwz.bes().awb();
                ((agi)object).ach(string);
            }
            if (!SFSkillConstants.bxv(this.nmb.hjm)) {
                object = (afs)sFPhysicalObject.gvx().acx(12592);
                if (object == null) {
                    object = new afs();
                    ((afm)object).setType(12592);
                    sFPhysicalObject.gvx().aab((afm)object);
                }
                ((afs)object).acc(true);
            }
            if (this.nmb.xhk > 0) {
                assert (this.nmb.ahug != 0.0f);
                object = this.aab(1440, this.nmb.xhk, this.nmb.ahug);
                if (object != null) {
                    sFPhysicalObject.gvx().aab((afm)object);
                }
            }
            if (this.nmb.xhl > 0) {
                assert (this.nmb.ahuh != 0.0f);
                object = this.aab(1456, this.nmb.xhl, this.nmb.ahuh);
                if (object != null) {
                    sFPhysicalObject.gvx().aab((afm)object);
                }
            }
            object = new bwu();
            aiq aiq2 = this.dwz.bes();
            int n = aiq2.axu();
            deo deo2 = SFResourceConstants.bqn(n);
            ((bwu)object).aaa(this.dwz, sFPhysicalObject, this.nmb.ahuf, deo2);
            cdi cdi2 = this.aag(sFPhysicalObject);
            if (cdi2 == null) {
                nhv.aav(5, "SFCraftingFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + sFPhysicalObject.gwa() + "'");
                this.fdb();
                return;
            }
            afx afx2 = (afx)sFPhysicalObject.gvx().acx(12608);
            if (afx2 == null) {
                afx2 = new afx();
                afx2.setType(12608);
                sFPhysicalObject.gvx().aab(afx2);
            }
            afx2.aet(deo2.igp());
            this.MessageDelegator.aaa(sFPhysicalObject);
            ceo ceo2 = new ceo();
            ceo2.orf = cdi2;
            dro dro2 = new dro();
            dro2.yzr = this.MessageDelegator.kbu();
            dro2.afs = this.GUID;
            dro2.yzs = this.dwz.getResourceType();
            dro2.yzt = this.dwz.getResourceType();
            dro2.odg = this.dwz.hag().fgb().getGUID();
            SFGUID sFGUID = this.fdw();
            dro2.gpb = sFGUID != null ? sFGUID : dro2.odg;
            dro2.yzv = new ceo[]{ceo2};
            this.nmd.put(dro2.yzr, sFPhysicalObject);
            this.aaa(dro2);
        }
    }

    private SFGUID fdw() {
        dfx dfx2 = (dfx)this.dwz.hgr().aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if (dfx2 != null) {
            SFGUID sFGUID = dfx2.ijc();
            cea cea2 = this.dwz.hag().fgb().fmk();
            cdi cdi2 = cea2.ata(sFGUID);
            if (cdi2 != null) {
                return cdi2.getGUID();
            }
        }
        return null;
    }

    private void aaa(hdk hdk2) {
        assert (this.dwz != null);
        assert (this.dwz.bes() != null);
        assert (!this.nmc.isEmpty());
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFCraftingFO", "handleTransactionResponse() Info is null.");
            this.fdb();
            return;
        }
        if (this.cnkc) {
            this.nmd.remove(hdk2.yzi.yzr);
            if (this.nmd.isEmpty()) {
                this.fdb();
            }
            return;
        }
        if (this.nmb.lbw()) {
            this.aaa(this.nmb, true);
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.nmd.remove(hdk2.yzi.yzr);
        cdi cdi2 = this.dwz.haj().ase(sFPhysicalObject.getGUID());
        if (cdi2 == null) {
            nhv.aav(5, "SFCraftingFO", "handleTransactionResponse() Could not find inventoryitem " + String.valueOf(sFPhysicalObject.getGUID()));
            assert (false);
        } else {
            cej cej2 = cdi2.fnr();
            this.dwz.bes().aaa(cej2, this.nmb.hjm, this.nmb.mvz);
            owi.aaq(this.dwz.bes());
        }
        if (this.nmd.isEmpty() && !this.wvj()) {
            this.fdb();
        }
    }

    private void aac(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        assert (n > 0);
        fwu fwu2 = (fwu)this.MessageDelegator.aap(7993, this.GUID, sFGUID);
        fwu2.ResourceType = n;
        fwu2.gjm = n2;
        fwu2.aikl = !SFSkillConstants.bxv(this.nmb.hjm);
        int n3 = this.dwz.bes().axu();
        fwu2.orh = SFResourceConstants.bqn(n3).igp();
        SFGUID sFGUID2 = this.fdw();
        if (sFGUID2 != null) {
            fwu2.gpb = sFGUID2;
        }
        this.MessageDelegator.abd(fwu2);
    }
}

