// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.message.SFMessageBase;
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

    public final void aw(float f) {
        this.aaF = f;
    }

    public final float awl() {
        return this.eHJ;
    }

    public final void fl(float f) {
        this.eHJ = f;
    }

    public final float cb() {
        return this.fI;
    }

    public final void u(float f) {
        this.fI = f;
    }

    public final float cc() {
        return this.fJ;
    }

    public final void v(float f) {
        this.fJ = f;
    }

    public final float cd() {
        return this.fK;
    }

    public final void w(float f) {
        this.fK = f;
    }

    public float D(int n) {
        switch (n) {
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
        return super.D(n);
    }

    protected void a(kor kor2) {
        super.a(kor2);
        lzt lzt2 = (lzt)kor2;
        lzt2.aw(this.aaF);
        lzt2.fl(this.eHJ);
        lzt2.u(this.fI);
        lzt2.v(this.fJ);
        lzt2.w(this.fK);
    }

    protected final void a(SFDurationSkillServer.PerformingStates performingStates) {
        if (!DfPortableWorkbench.craftAllowed((kor)this)) {
            this.jZ();
            return;
        }
        if (performingStates == SFDurationSkillServer.PerformingStates.FIRST_TIME) {
            assert (this.aDd == null);
            int n = this.loN.dBD;
            if (n <= 0) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)"doPerform() CraftingResourceType is invalid.");
                this.jZ();
                return;
            }
            this.aDd = euj.aN((int)this.SkillType, (int)n);
            if (this.aDd == null) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() No craftingrecipe found for resource '" + ResourceTree.getName(n) + "'"));
                this.jZ();
                return;
            }
            this.lEv = this.cux();
            if (this.lEv == null) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() No ingredientconstraint found in skill '" + this.getName() + "'"));
                this.jZ();
                return;
            }
            beo beo2 = (beo)((Object)this.HM.bWI());
            cgf cgf2 = (cgf)beo2.Kv().c(SFSessionConstants.SessionTypes.SESSION_CRAFTING);
            if (cgf2 == null) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() No crafting sessionhandler found for skill '" + this.getName() + "'"));
                this.jZ();
                return;
            }
            this.akl = cgf2.adp();
            if (this.akl <= 0) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() No workstationresourcetype found for skill '" + this.getName() + "'"));
                this.jZ();
                return;
            }
            this.akn = cgf2.adq();
            if (ResourceTree.isDescendant(this.akl, lft.leF) && this.akn == null) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() No workstationphysicalobjectguid found for skill '" + this.getName() + "'"));
                this.jZ();
                return;
            }
            if (DfRoa64CraftingBatch.active()) {
                return;
            }
            SFGUID sFGUID = this.aON();
            if (sFGUID == null) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)"doPerform() ToolItemGUID is null.");
                return;
            }
            boolean bl = this.atU().a(sFGUID, (fgx)((Object)this));
        } else if (performingStates != SFDurationSkillServer.PerformingStates.NTH_TIME && performingStates == SFDurationSkillServer.PerformingStates.LAST_TIME) {
            assert (this.aDd != null);
            float f = euj.a((loa)((Object)this), (aax)this.aDd);
            if (f <= 0.0f) {
                dkh.c((int)5, (String)"SFCraftingSkillServer", (String)"doPerform() CraftingSkillLevel is invalid.");
                this.jZ();
                return;
            }
            if (this.kr(f)) {
                jhw[] jhwArray = this.aDd.rp();
                if (jhwArray != null) {
                    int n = jhwArray.length;
                    for (int i = 0; i < n; ++i) {
                        if (jhwArray[i].iVx <= 0.0f) continue;
                        int n2 = jhwArray[i].SkillType;
                        kor kor2 = this.HM.jm(n2);
                        if (kor2 == null) {
                            dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("doPerform() Required skill '" + Xl.getName(n2) + "' was not found."));
                            assert (false);
                            continue;
                        }
                        this.atU().a(kor2, DfRoa64CraftingBatch.xp(jhwArray[i].iVx, (kor)this) * 1.1f);
                    }
                }
                this.aOL();
                this.pO(true);
                this.a(this.aDd.br(), this.cdw());
                if (ResourceTree.isDescendant(this.akl, lft.leF)) {
                    assert (this.akn != null);
                    dex dex2 = (dex)this.MessageDelegator.a(13914, this.GUID, this.akn);
                    dex2.epK = this.aDd.br();
                    this.MessageDelegator.w((SFMessageBase)dex2);
                }
            } else {
                this.cnZ();
                this.pO(false);
            }
            if (this.loN.dBE > 0) {
                int n;
                if ((n = --this.loN.dBE) < 0) {
                    n = 0;
                }
                this.cx(this.loN.dBD, n);
            }
        }
    }

    protected final void ce() {
        super.ce();
        this.aDd = null;
        this.lEv = null;
        this.akl = 0;
        this.akn = null;
    }

    private void a(int n, iup iup2, gxu gxu2) {
        assert (n > 0);
        assert (iup2 != null);
        assert (n <= iup2.eo());
        assert (iup2.apb() != null);
        assert (iup2.bKv() != null);
        assert (iup2.apb().length == iup2.bKv().length);
        gkw[] gkwArray = iup2.apb();
        ajo[] ajoArray = iup2.bKv();
        int n2 = gkwArray.length;
        for (int i = 0; i < n2; ++i) {
            if (n > gkwArray[i].jW) {
                gxu2.a(gkwArray[i].GUID, ajoArray[i], gkwArray[i].jW);
                n -= gkwArray[i].jW;
                continue;
            }
            gxu2.a(gkwArray[i].GUID, ajoArray[i], n);
            return;
        }
    }

    private czr cux() {
        if (this.dMO == null) {
            dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("getCraftingIngredientConstraint() No constraints added to skill '" + this.getName() + "'"));
            return null;
        }
        int n = this.dMO.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.dMO[i] instanceof czr)) continue;
            return (czr)this.dMO[i];
        }
        return null;
    }

    private boolean kr(float f) {
        if (DfRoa64CraftingBatch.active()) {
            return true;
        }
        assert (f > 0.0f);
        float f2 = euj.m((kor)this, (aax)this.aDd);
        if (f2 < 0.0f || f2 > 1.0f) {
            dkh.c((int)5, (String)"SFCraftingSkillServer", (String)("performCraftingCheck() ChanceOfSuccess is invalid: " + f2));
            f2 = 0.0f;
        }
        boolean bl = lbh.ckg().bw(f2);
        return bl;
    }

    private void pO(boolean bl) {
        assert (this.aDd != null);
        assert (this.aDd.Ingredients != null);
        assert (this.aDd.Ingredients.length > 0);
        hou[] houArray = this.aDd.Ingredients;
        gxu gxu2 = (gxu)this.HM.bWI().eR().rK();
        assert (gxu2 != null);
        iup[] iupArray = this.lEv.amG();
        assert (iupArray != null);
        lbh lbh2 = lbh.ckg();
        int n = houArray.length;
        for (int i = 0; i < n; ++i) {
            int n2;
            if (bl) {
                this.a(DfRoa64CraftingBatch.units(houArray[i].jW, (kor)this), iupArray[i], gxu2);
                continue;
            }
            if (houArray[i].itE == 0.0f) continue;
            float f = lbh2.IL(1) * houArray[i].itE;
            if (f > 1.0f) {
                f = 1.0f;
            }
            if ((n2 = (int)((float)DfRoa64CraftingBatch.units(houArray[i].jW, (kor)this) * f)) == 0) continue;
            this.a(n2, iupArray[i], gxu2);
        }
    }

    protected void roaCraftOne(int n, float f) {
        assert (n > 0);
        assert (f > 0.0f);
        kzs kzs2 = (kzs)this.MessageDelegator.a(9226, this.GUID, this.MessageDelegator.getGUID());
        kzs2.bt = this.getFunctionType();
        kzs2.SourceObjectGUID = this.HM.bWI().getGUID();
        kzs2.TargetObjectGUID = this.HM.bWI().getGUID();
        kzs2.IW = this.HM.bWI().getGUID();
        kzs2.NG = this.HM.bWI().br();
        kzs2.IY = this.SkillType;
        kzs2.ResourceType = n;
        kzs2.kRu = f;
        kzs2.aCl = this.HM.bWI().bu().getPosition();
        this.MessageDelegator.y((SFMessageBase)kzs2);
    }

    private void cx(int n, int n2) {
        if (DfRoa64CraftingBatch.active()) {
            return;
        }
        jaw jaw2 = (jaw)this.MessageDelegator.a(4629, this.GUID, this.atU().boz());
        jaw2.SkillType = this.SkillType;
        jaw2.dBD = n;
        jaw2.dBE = n2;
        this.MessageDelegator.w((SFMessageBase)jaw2);
    }

    protected void a(int n, float f) {
        int n2 = DfRoa64CraftingBatch.count((kor)this);
        for (int i = 0; i < n2; ++i) {
            this.roaCraftOne(n, f);
        }
        DfRoa64CraftingBatch.completed((kor)this);
    }
}

