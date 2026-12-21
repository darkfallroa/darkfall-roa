// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class lef
extends djb {
    private boolean bal = false;
    private keb wJ = new keb();

    public lef() {
        super(5);
        this.hdM = SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT;
    }

    public lef(int n2) {
        super(n2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.CREATURE_OBJECT;
    }

    public void oB(boolean bl2) {
        this.bal = bl2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "AlternativeAttackEnabled";
            }
            case 4: {
                return "ObjectState";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        boolean bl2;
        if (cps2 instanceof awd) {
            super.a(cps2, n2);
            return;
        }
        if (!(cps2 instanceof avi)) {
            dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl3 = false;
        avi avi2 = (avi)cps2;
        if ((avi2.RV & 1) > 0) {
            if (this.bal == avi2.bal) {
                return;
            }
            this.bal = avi2.bal;
            return;
        }
        if ((avi2.RV & 2) > 0) {
            if (avi2.wJ == null) {
                dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage() ObjectState is null.");
                return;
            }
            if (this.wJ.bBF() == avi2.wJ.bBF()) {
                return;
            }
            this.wJ.GM(avi2.wJ.bBF());
            this.bg(4, n2);
            bl3 = true;
        }
        if ((avi2.RV & 4) > 0) {
            if (avi2.aGI <= 0) {
                dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage(BLOCKING_ITEM) EventType is invalid.");
                return;
            }
            bl2 = false;
            switch (avi2.aGI) {
                case 1: {
                    if (avi2.bkF instanceof hkq) {
                        bl2 = this.a((hkq)avi2.bkF, n2);
                        break;
                    }
                    bl2 = this.a((cda)avi2.bkF, n2);
                    break;
                }
                case 2: {
                    if (avi2.bkF instanceof hkq) {
                        bl2 = this.b((hkq)avi2.bkF, n2);
                        break;
                    }
                    bl2 = this.b((cda)avi2.bkF, n2);
                    break;
                }
                default: {
                    dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid EventType provided for blockingitem.");
                    dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() " + avi2.bkF);
                }
            }
            if (bl2) {
                bl3 = true;
            }
        }
        if ((avi2.RV & 8) > 0) {
            if (avi2.aGI <= 0) {
                dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage(SKILL_EXTENSION) EventType is invalid.");
                return;
            }
            bl2 = false;
            switch (avi2.aGI) {
                case 3: {
                    bl2 = this.a(avi2.bkG, n2);
                    break;
                }
                case 5: {
                    bl2 = this.b(avi2.bkG, n2);
                    break;
                }
                case 4: {
                    bl2 = this.c(avi2.bkG, n2);
                    break;
                }
                default: {
                    dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Invalid EventType provided for skillextension.");
                    dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() " + avi2.bkG);
                }
            }
            if (bl2) {
                bl3 = true;
            }
        }
        if (bl3) {
            this.baU();
        } else {
            dkh.c(5, "SFCreatureObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    public final void nb(int n2) {
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            dkh.c(5, "SFCreatureObjectStateObject", "notifyEventPropertyTimerTimedOut() Invalid PropertyID provided: " + n2);
            return;
        }
        if (fui2 instanceof kpm) {
            kpm kpm2 = (kpm)fui2;
            this.b(kpm2);
            this.e(kpm2.aWz());
        } else if (fui2 instanceof iqu) {
            iqu iqu2 = (iqu)fui2;
            this.b(iqu2);
            this.e(iqu2.aWz());
        } else {
            super.nb(n2);
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                hkz hkz2 = new hkz();
                hkz2.tj = n2;
                hkz2.dYy = this.bal;
                return hkz2;
            }
            case 4: {
                jrt jrt2 = new jrt();
                jrt2.tj = n2;
                if (this.wJ != null) {
                    jrt2.jOK = this.wJ.bXL();
                }
                return jrt2;
            }
        }
        return super.h(n2, n3);
    }

    private boolean a(hkq hkq2, int n2) {
        assert (hkq2 != null);
        icd icd2 = this.a(hkq2.SkillType, hkq2.anS, hkq2.mM, hkq2.emb);
        if (icd2 != null) {
            icd2.bI(hkq2.anS);
            icd2.bJ(hkq2.mM);
            icd2.bd(2, this.baS());
            this.a(icd2.aWz(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), icd2.aPj())) {
                this.aFA.b(this, icd2.aPj());
            } else {
                dkh.c(5, "SFCreatureObjectStateObject", "createBlockingItemGroupProperty() Could not find eventpropertytimer for blockingitem for skill '" + hkq2.getSkillName() + "'");
                assert (false);
            }
            return true;
        }
        icd2 = new icd();
        icd2.th(this.bgn());
        icd2.au(hkq2.SkillType);
        icd2.bI(hkq2.anS);
        icd2.bJ(hkq2.mM);
        icd2.BF(hkq2.emb.ordinal());
        icd2.lQ(hkq2.inN);
        icd2.bd(1, this.baS());
        this.a(icd2);
        this.a(icd2.aWz(), (Integer)n2);
        return true;
    }

    private icd a(int n2, double d2, double d3, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        assert (n2 > 0);
        assert (d2 > 0.0);
        assert (d3 > 0.0);
        assert (sFSkillConstants$BlockingGroupTypes != null);
        int n3 = sFSkillConstants$BlockingGroupTypes.ordinal();
        for (fui fui2 : this.hub.values()) {
            icd icd2;
            if (!(fui2 instanceof icd) || (icd2 = (icd)fui2).gQ() != n2 || icd2.SL() != d2 || icd2.cdX() != d3 || icd2.bBk() != n3) continue;
            return icd2;
        }
        return null;
    }

    private boolean b(hkq hkq2, int n2) {
        assert (hkq2 != null);
        icd icd2 = this.a(hkq2.SkillType, hkq2.anS, hkq2.mM, hkq2.emb);
        if (icd2 == null) {
            dkh.c(5, "SFCreatureObjectStateObject", "removeBlockingItemGroupProperty() BlockingItem for skill '" + hkq2.getSkillName() + "' was not found.");
            return false;
        }
        icd2.bd(4, this.baS());
        this.a(icd2.aWz(), (Integer)n2);
        this.aFA.c(this, icd2.aPj());
        return true;
    }

    private boolean a(cda cda2, int n2) {
        assert (cda2 != null);
        hpu hpu2 = this.cb(cda2.SkillType, cda2.dyO);
        if (hpu2 != null) {
            hpu2.bI(cda2.anS);
            hpu2.bJ(cda2.mM);
            hpu2.bd(2, this.baS());
            this.a(hpu2.aWz(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), hpu2.aPj())) {
                this.aFA.b(this, hpu2.aPj());
            } else {
                dkh.c(5, "SFCreatureObjectStateObject", "createBlockingItemSingleProperty() Could not find eventpropertytimer for blockingitem for skill '" + cda2.getSkillName() + "'");
                assert (false);
            }
            return true;
        }
        hpu2 = new hpu();
        hpu2.th(this.bgn());
        hpu2.au(cda2.SkillType);
        hpu2.bI(cda2.anS);
        hpu2.bJ(cda2.mM);
        hpu2.Ac(cda2.dyO);
        hpu2.bd(1, this.baS());
        this.a(hpu2);
        this.a(hpu2.aWz(), (Integer)n2);
        return true;
    }

    private hpu cb(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        for (fui fui2 : this.hub.values()) {
            hpu hpu2;
            if (!(fui2 instanceof hpu) || (hpu2 = (hpu)fui2).gQ() != n2 || hpu2.buc() != n3) continue;
            return hpu2;
        }
        return null;
    }

    private boolean b(cda cda2, int n2) {
        assert (cda2 != null);
        hpu hpu2 = this.cb(cda2.SkillType, cda2.dyO);
        if (hpu2 == null) {
            dkh.c(5, "SFCreatureObjectStateObject", "removeBlockingItemSingleProperty() BlockingItem for skill '" + cda2.getSkillName() + "' was not found.");
            return false;
        }
        hpu2.bd(4, this.baS());
        this.a(hpu2.aWz(), (Integer)n2);
        this.aFA.c(this, hpu2.aPj());
        return true;
    }

    private boolean a(efc efc2, int n2) {
        assert (efc2 != null);
        iqu iqu2 = this.IW(efc2.SkillType);
        if (iqu2 != null) {
            iqu2.W(efc2.aBE());
            iqu2.bd(2, this.baS());
            this.a(iqu2.aWz(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), iqu2.aPj())) {
                this.aFA.b(this, iqu2.aPj());
            } else {
                dkh.c(5, "SFCreatureObjectStateObject", "createSkillExtensionProperty() Could not find eventpropertytimer for skillextension for skill '" + efc2.getSkillName() + "'");
                assert (false);
            }
            return true;
        }
        iqu2 = new iqu();
        iqu2.th(this.bgn());
        iqu2.au(efc2.SkillType);
        iqu2.W(efc2.aBE());
        iqu2.bd(1, this.baS());
        this.a(iqu2);
        this.a(iqu2.aWz(), (Integer)n2);
        return true;
    }

    private iqu IW(int n2) {
        assert (n2 > 0);
        for (fui fui2 : this.hub.values()) {
            iqu iqu2;
            if (!(fui2 instanceof iqu) || (iqu2 = (iqu)fui2).gQ() != n2) continue;
            return iqu2;
        }
        return null;
    }

    private boolean b(efc efc2, int n2) {
        assert (efc2 != null);
        iqu iqu2 = this.IW(efc2.SkillType);
        if (iqu2 == null) {
            dkh.c(5, "SFCreatureObjectStateObject", "removeSkillExtensionProperty() SkillExtension for skill '" + efc2.getSkillName() + "' was not found.");
            return false;
        }
        iqu2.bd(4, this.baS());
        this.a(iqu2.aWz(), (Integer)n2);
        this.aFA.c(this, iqu2.aPj());
        return true;
    }

    private boolean c(efc efc2, int n2) {
        assert (efc2 != null);
        iqu iqu2 = this.IW(efc2.SkillType);
        if (iqu2 == null) {
            dkh.c(5, "SFCreatureObjectStateObject", "updateSkillExtensionProperty() SkillExtension for skill '" + efc2.getSkillName() + "' was not found.");
            return false;
        }
        iqu2.W(efc2.aBE());
        iqu2.bd(8, this.baS());
        this.a(iqu2.aWz(), (Integer)n2);
        return true;
    }
}

