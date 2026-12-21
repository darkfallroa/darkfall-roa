// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGUID;

public class lzt
extends gyl {
    private float aaF = 0.0f;
    private float eHJ = 0.0f;
    private float fI = 0.0f;
    private float fJ = 0.0f;
    private float fK = 0.0f;
    private aax aDd = null;
    private czr lEv = null;
    private int akl = 0;
    private SFGUID akn = null;

    public final float atr() {
        return this.aaF;
    }

    public final void aw(float f2) {
        this.aaF = f2;
    }

    public final float awl() {
        return this.eHJ;
    }

    public final void fl(float f2) {
        this.eHJ = f2;
    }

    public final float cb() {
        return this.fI;
    }

    public final void u(float f2) {
        this.fI = f2;
    }

    public final float cc() {
        return this.fJ;
    }

    public final void v(float f2) {
        this.fJ = f2;
    }

    public final float cd() {
        return this.fK;
    }

    public final void w(float f2) {
        this.fK = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 5: {
                return this.aaF;
            }
            case 6: {
                return this.eHJ;
            }
            case 20: {
                return this.fI;
            }
            case 19: {
                return this.fJ;
            }
            case 21: {
                return this.fK;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        lzt lzt2 = (lzt)kor2;
        lzt2.aw(this.aaF);
        lzt2.fl(this.eHJ);
        lzt2.u(this.fI);
        lzt2.v(this.fJ);
        lzt2.w(this.fK);
    }

    @Override
    protected final void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (this.aDd == null);
            int n2 = this.loN.dBD;
            if (n2 <= 0) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() CraftingResourceType is invalid.");
                this.jZ();
                return;
            }
            this.aDd = euj.aN(this.SkillType, n2);
            if (this.aDd == null) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() No craftingrecipe found for resource '" + ResourceTree.getName(n2) + "'");
                this.jZ();
                return;
            }
            this.lEv = this.cux();
            if (this.lEv == null) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() No ingredientconstraint found in skill '" + this.getName() + "'");
                this.jZ();
                return;
            }
            beo beo2 = (beo)this.HM.bWI();
            cgf cgf2 = (cgf)beo2.Kv().c(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (cgf2 == null) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() No crafting sessionhandler found for skill '" + this.getName() + "'");
                this.jZ();
                return;
            }
            this.akl = cgf2.adp();
            if (this.akl <= 0) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() No workstationresourcetype found for skill '" + this.getName() + "'");
                this.jZ();
                return;
            }
            this.akn = cgf2.adq();
            if (ResourceTree.isDescendant(this.akl, lft.leF) && this.akn == null) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() No workstationphysicalobjectguid found for skill '" + this.getName() + "'");
                this.jZ();
                return;
            }
            SFGUID sFGUID = this.aON();
            if (sFGUID == null) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() ToolItemGUID is null.");
                return;
            }
            boolean bl2 = this.atU().a(sFGUID, this);
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            assert (this.aDd != null);
            float f2 = euj.a(this, this.aDd);
            if (f2 <= 0.0f) {
                dkh.c(5, "SFCraftingSkillServer", "doPerform() CraftingSkillLevel is invalid.");
                this.jZ();
                return;
            }
            if (this.kr(f2)) {
                jhw[] jhwArray = this.aDd.rp();
                if (jhwArray != null) {
                    int n3 = jhwArray.length;
                    for (int i2 = 0; i2 < n3; ++i2) {
                        if (jhwArray[i2].iVx <= 0.0f) continue;
                        int n4 = jhwArray[i2].SkillType;
                        kor kor2 = this.HM.jm(n4);
                        if (kor2 == null) {
                            dkh.c(5, "SFCraftingSkillServer", "doPerform() Required skill '" + Xl.getName(n4) + "' was not found.");
                            assert (false);
                            continue;
                        }
                        this.atU().a(kor2, jhwArray[i2].iVx * 1.1f);
                    }
                }
                this.aOL();
                this.pO(true);
                this.a(this.aDd.br(), this.cdw());
                if (ResourceTree.isDescendant(this.akl, lft.leF)) {
                    assert (this.akn != null);
                    dex dex2 = (dex)this.MessageDelegator.a(13914, this.GUID, this.akn);
                    dex2.epK = this.aDd.br();
                    this.MessageDelegator.w(dex2);
                }
            } else {
                this.cnZ();
                this.pO(false);
            }
            if (this.loN.dBE > 0) {
                int n5;
                if ((n5 = --this.loN.dBE) < 0) {
                    n5 = 0;
                }
                this.cx(this.loN.dBD, n5);
            }
        }
    }

    @Override
    protected final void ce() {
        super.ce();
        this.aDd = null;
        this.lEv = null;
        this.akl = 0;
        this.akn = null;
    }

    private void a(int n2, iup iup2, gxu gxu2) {
        assert (n2 > 0);
        assert (iup2 != null);
        assert (n2 <= iup2.eo());
        assert (iup2.apb() != null);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        int n3 = gkwArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (n2 > gkwArray[i2].jW) {
                gxu2.a(gkwArray[i2].GUID, ajoArray[i2], gkwArray[i2].jW);
                n2 -= gkwArray[i2].jW;
                continue;
            }
            gxu2.a(gkwArray[i2].GUID, ajoArray[i2], n2);
            return;
        }
    }

    private czr cux() {
        if (this.dMO == null) {
            dkh.c(5, "SFCraftingSkillServer", "getCraftingIngredientConstraint() No constraints added to skill '" + this.getName() + "'");
            return null;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof czr)) continue;
            return (czr)this.dMO[i2];
        }
        return null;
    }

    private boolean kr(float f2) {
        assert (f2 > 0.0f);
        float f3 = euj.m(this, this.aDd);
        if (f3 < 0.0f || f3 > 1.0f) {
            dkh.c(5, "SFCraftingSkillServer", "performCraftingCheck() ChanceOfSuccess is invalid: " + f3);
            f3 = 0.0f;
        }
        boolean bl2 = lbh.ckg().bw(f3);
        return bl2;
    }

    private void pO(boolean bl2) {
        assert (this.aDd != null);
        assert (this.aDd.Ingredients != null);
        assert (this.aDd.Ingredients.length > 0);
        hou[] houArray = this.aDd.Ingredients;
        gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
        assert (gxu2 != null);
        iup[] iupArray = this.lEv.amG();
        assert (iupArray != null);
        lbh lbh2 = lbh.ckg();
        int n2 = houArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            if (bl2) {
                this.a(houArray[i2].jW, iupArray[i2], gxu2);
                continue;
            }
            if (houArray[i2].itE == 0.0f) continue;
            float f2 = lbh2.IL(1) * houArray[i2].itE;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            if ((n3 = (int)((float)houArray[i2].jW * f2)) == 0) continue;
            this.a(n3, iupArray[i2], gxu2);
        }
    }

    protected void a(int n2, float f2) {
        assert (n2 > 0);
        assert (f2 > 0.0f);
        kzs kzs2 = (kzs)this.MessageDelegator.a(9226, this.GUID, this.MessageDelegator.getGUID());
        kzs2.bt = this.getFunctionType();
        kzs2.SourceObjectGUID = this.HM.bWI().getGUID();
        kzs2.TargetObjectGUID = this.HM.bWI().getGUID();
        kzs2.IW = this.HM.bWI().getGUID();
        kzs2.NG = this.HM.bWI().br();
        kzs2.IY = this.SkillType;
        kzs2.ResourceType = n2;
        kzs2.kRu = f2;
        kzs2.aCl = this.HM.bWI().bu().getPosition();
        this.MessageDelegator.y(kzs2);
    }

    private void cx(int n2, int n3) {
        jaw jaw2 = (jaw)this.MessageDelegator.a(4629, this.GUID, this.atU().boz());
        jaw2.SkillType = this.SkillType;
        jaw2.dBD = n2;
        jaw2.dBE = n3;
        this.MessageDelegator.w(jaw2);
    }
}

