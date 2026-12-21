// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class wy
extends lzt {
    private int VC = 0;
    private int VD = 0;

    public final void cq(int n2) {
        this.VC = n2;
    }

    public final void cr(int n2) {
        this.VD = n2;
    }

    @Override
    protected final void a(kor kor2) {
        super.a(kor2);
        wy wy2 = (wy)kor2;
        wy2.cq(this.VC);
        wy2.cr(this.VD);
    }

    @Override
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
        kzs2.VC = this.VC;
        kzs2.kRv = this.oR();
        kzs2.VD = this.VD;
        kzs2.kRw = this.oS();
        this.MessageDelegator.y(kzs2);
    }

    private float oR() {
        if (this.SkillType == arc.aTG) {
            return 5.0f + this.NM() / 20.0f;
        }
        if (this.SkillType == arc.aTT) {
            return 5.0f + this.NM() / 20.0f;
        }
        dkh.c(5, "SFCraftingEnchantingSkillServer", "computeEnchantmentStrength1() Invalid skilltype provided: '" + Xl.getName(this.SkillType) + "'");
        assert (false);
        return 0.0f;
    }

    private float oS() {
        if (this.SkillType == arc.aTG) {
            return -5.0f - this.NM() / 20.0f;
        }
        if (this.SkillType == arc.aTT) {
            return -5.0f - this.NM() / 20.0f;
        }
        dkh.c(5, "SFCraftingEnchantingSkillServer", "computeEnchantmentStrength2() Invalid skilltype provided: '" + Xl.getName(this.SkillType) + "'");
        assert (false);
        return 0.0f;
    }
}

