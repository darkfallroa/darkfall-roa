// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hxs
extends bxy {
    private kor dYB = null;

    public kor byW() {
        return this.dYB;
    }

    public void bn(kor kor2) {
        this.dYB = kor2;
    }

    @Override
    public String toString() {
        return "SFEnchantingSkillFunction:" + super.toString() + " " + this.dYB;
    }

    @Override
    protected void a(iqn iqn2) {
        super.a(iqn2);
        hxs hxs2 = (hxs)iqn2;
        hxs2.bn(this.dYB.cdv());
    }
}

