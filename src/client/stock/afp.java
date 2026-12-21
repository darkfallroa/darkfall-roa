// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class afp
extends afo {
    public afp(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
    }

    public final void anr() {
    }

    @Override
    public final boolean ano() {
        return false;
    }

    @Override
    protected final void aae(afm afm2) {
        assert (afm2.ane() != 2);
        if (this.isInitialized()) {
            this.aaa(2, afm2);
            switch (afm2.getType()) {
                case 10432: {
                    this.cau.aad((agi)afm2);
                    break;
                }
                case 4096: {
                    if (!(this.cau instanceof cuv)) break;
                    ((cuv)this.cau).hag().fgb().fme().aac((agi)afm2);
                }
            }
        }
    }

    @Override
    protected final void aaa(afs afs2, boolean bl) {
        assert (afs2.ane() == 0);
        if (this.isInitialized()) {
            this.aaa(2, afs2);
            switch (afs2.getType()) {
                case 1280: 
                case 1312: 
                case 1344: 
                case 1408: 
                case 4102: 
                case 5552: 
                case 10496: 
                case 10928: 
                case 10960: 
                case 14590: {
                    this.cau.aab(afs2, bl);
                }
            }
        }
    }

    @Override
    protected final void aaa(afu afu2, float f) {
        assert (afu2.ane() == 2);
        if (this.isInitialized()) {
            cuv cuv2;
            this.aaa(2, afu2);
            if (this.cau instanceof cuv && ((cuv)this.cau).hal() && SFAttributeTypes.aee(afu2.getType()) && (cuv2 = (cuv)this.cau).getMessageDelegator() != null) {
                float f2 = afu2.aom() - f;
            }
            if (SFAttributeTypes.aeh(afu2.getType())) {
                this.cau.aad(afu2, f);
                return;
            }
            switch (afu2.getType()) {
                case 352: 
                case 768: 
                case 1504: 
                case 1506: {
                    this.cau.aad(afu2, f);
                }
            }
        }
    }

    @Override
    protected final void aaa(afx afx2, int n) {
        assert (afx2.ane() == 3);
        if (this.isInitialized()) {
            this.aaa(2, afx2);
            switch (afx2.getType()) {
                case 1136: 
                case 1296: 
                case 1424: 
                case 2496: 
                case 4064: 
                case 4102: 
                case 9843: 
                case 10400: 
                case 10544: 
                case 10560: 
                case 10576: 
                case 10912: 
                case 11104: {
                    this.cau.aac(afx2, n);
                }
            }
        }
    }

    private final void aaa(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        SFGUID sFGUID = net.bpdb;
        ekm ekm2 = this.cau.getMessageDelegator();
        euj euj2 = (euj)ekm2.aap(2305, this.cau.getGUID(), sFGUID);
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray;
        ekm2.abd(euj2);
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23560: {
                this.aaa((fjf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fjf fjf2) {
        SFGUID sFGUID = this.cau.getGUID();
        SFGUID sFGUID2 = fjf2.ess();
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            nhv.aav(0, "SFAttributeManagerClient", "[MIL-CLIENT] ownerGUID=" + String.valueOf(sFGUID) + " toGUID=" + String.valueOf(sFGUID2) + " != self, skipping");
            return;
        }
        int n = this.cat == null ? 0 : this.cat.size();
        nhv.aav(0, "SFAttributeManagerClient", "[MIL-CLIENT] ownerGUID=" + String.valueOf(sFGUID) + " responding with " + n + " entries");
        fjg fjg2 = (fjg)this.cau.getMessageDelegator().aap(23561, sFGUID, fjf2.aej());
        fjg2.ahna = this.cat == null || this.cat.isEmpty() ? new bab[0] : this.cat.toArray(new bab[this.cat.size()]);
        this.cau.getMessageDelegator().abc(fjg2);
    }

    public final void aaa(asz asz2) {
        assert (asz2 != null);
        assert (asz2.dhv > 0);
        assert (asz2.goz > 0);
        if ((asz2.goz & 1) > 0) {
            this.aab(asz2);
        }
        if ((asz2.goz & 2) > 0 && !this.acw(asz2.dhv)) {
            this.aab(asz2);
        }
        if ((asz2.goz & 8) > 0) {
            this.aad(asz2);
        }
        if ((asz2.goz & 4) > 0) {
            this.aac(asz2);
        }
    }

    public final void aaa(atq atq2) {
        assert (atq2 != null);
        assert (atq2.dhv > 0);
        assert (atq2.goz > 0);
        if ((atq2.goz & 1) > 0) {
            if ((atq2.goz & 4) > 0) {
                return;
            }
            this.aaa(atq2.gpj);
        }
        if ((atq2.goz & 8) > 0) {
            nhv.aav(5, "SFAttributeManagerClient", "handleModifierInfoPropertyUpdate() Update of modifierinfo objects not implemented.");
            assert (false);
        }
        if ((atq2.goz & 4) > 0) {
            this.aab(atq2.gpj);
        }
    }

    private void aaa(bab bab2) {
        assert (bab2 != null);
        if (this.cat == null) {
            this.cat = ner.dwb(2);
        } else if (this.cat.contains(bab2)) {
            nhv.aav(5, "SFAttributeManagerClient", "addModifierInfo() ModifierInfo already exists: " + String.valueOf(bab2));
            return;
        }
        this.cat.add(bab2);
        if (this.isInitialized()) {
            this.cau.aae(bab2);
        }
    }

    private void aab(asz asz2) {
        switch (asz2.glt) {
            case 6: {
                afs afs2 = new afs();
                afs2.setType(asz2.dhv);
                afs2.acc(((atd)asz2).cxf);
                this.aab(afs2);
                break;
            }
            case 15: {
                ati ati2 = (ati)asz2;
                aft aft2 = new aft();
                aft2.setType(asz2.dhv);
                aft2.aeo(ati2.EnchantmentType);
                aft2.aai(ati2.cxh);
                aft2.aaa(ati2.IngredientResourceTypes);
                aft2.aep(ati2.SkillType);
                aft2.aeq(ati2.cxk);
                aft2.aah(ati2.Probability);
                this.aab(aft2);
                break;
            }
            case 17: {
                atl atl2 = (atl)asz2;
                afu afu2 = new afu();
                afu2.setType(asz2.dhv);
                afu2.aer(atl2.cxq);
                afu2.aak(atl2.cxp);
                this.aab(afu2);
                break;
            }
            case 19: {
                afw afw2 = new afw();
                afw2.setType(asz2.dhv);
                afw2.abk(((atm)asz2).cxr);
                this.aab(afw2);
                break;
            }
            case 22: {
                atn atn2 = (atn)asz2;
                afx afx2 = new afx();
                afx2.setType(asz2.dhv);
                afx2.aet(atn2.Value);
                this.aab(afx2);
                break;
            }
            case 29: {
                agg agg2 = new agg();
                agg2.setType(1488);
                this.aab(agg2);
                break;
            }
            case 35: {
                agi agi2 = new agi();
                agi2.setType(asz2.dhv);
                agi2.ach(((atx)asz2).Value);
                this.aab(agi2);
                break;
            }
            case 38: {
                agj agj2 = new agj();
                agj2.setType(asz2.dhv);
                agj2.aat(((aty)asz2).czi);
                this.aab(agj2);
                break;
            }
            case 42: {
                SFRuneBookPositions sFRuneBookPositions = new SFRuneBookPositions();
                sFRuneBookPositions.setType(asz2.dhv);
                sFRuneBookPositions.aaa(((att)asz2).cze);
                this.aab(sFRuneBookPositions);
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeManagerClient", "createAttribute() Received unhandled propertyupdate: " + asz2.getClass().getName());
                return;
            }
        }
    }

    private final void aac(asz asz2) {
        this.acy(asz2.dhv);
    }

    private void aab(bab bab2) {
        assert (bab2 != null);
        if (this.cat == null || !this.cat.contains(bab2)) {
            nhv.aav(5, "SFAttributeManagerClient", "removeModifierInfo() ModifierInfo was not found: " + String.valueOf(bab2));
            return;
        }
        this.cat.remove(bab2);
        if (this.cat.isEmpty()) {
            this.cat = null;
        }
        if (this.isInitialized()) {
            this.cau.aaf(bab2);
        }
    }

    private void aad(asz asz2) {
        afm afm2 = this.acx(asz2.dhv);
        if (afm2 == null) {
            nhv.aav(5, "SFAttributeManagerClient", "updateAttribute() Could not find attribute '" + SFAttributeTypes.adx(asz2.dhv) + "'");
            return;
        }
        switch (asz2.glt) {
            case 6: {
                atd atd2 = (atd)asz2;
                afs afs2 = (afs)afm2;
                afs2.acc(atd2.cxf);
                break;
            }
            case 15: {
                ati ati2 = (ati)asz2;
                aft aft2 = (aft)afm2;
                aft2.aeo(ati2.EnchantmentType);
                aft2.aai(ati2.cxh);
                aft2.aaa(ati2.IngredientResourceTypes);
                aft2.aep(ati2.SkillType);
                aft2.aeq(ati2.cxk);
                aft2.aah(ati2.Probability);
                break;
            }
            case 17: {
                atl atl2 = (atl)asz2;
                afu afu2 = (afu)afm2;
                afu2.aer(atl2.cxq);
                afu2.aak(atl2.cxp);
                break;
            }
            case 19: {
                atm atm2 = (atm)asz2;
                afw afw2 = (afw)afm2;
                afw2.abk(atm2.cxr);
                break;
            }
            case 22: {
                atn atn2 = (atn)asz2;
                afx afx2 = (afx)afm2;
                afx2.aet(atn2.Value);
                break;
            }
            case 35: {
                atx atx2 = (atx)asz2;
                agi agi2 = (agi)afm2;
                agi2.ach(atx2.Value);
                break;
            }
            case 38: {
                aty aty2 = (aty)asz2;
                agj agj2 = (agj)afm2;
                agj2.aat(aty2.czi);
                break;
            }
            case 42: {
                att att2 = (att)asz2;
                SFRuneBookPositions sFRuneBookPositions = (SFRuneBookPositions)afm2;
                sFRuneBookPositions.aaa(att2.cze);
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeManagerClient", "updateAttribute() Received unhandled propertyupdate: " + asz2.getClass().getName());
                return;
            }
        }
    }
}

