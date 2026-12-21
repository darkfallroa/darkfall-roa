// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzh
extends dzf {
    private dhf xnx = null;

    public dhf iyz() {
        return this.xnx;
    }

    public void afb(dhf dhf2) {
        this.xnx = dhf2;
    }

    @Override
    public String toString() {
        return "SFEnchantingSkillFunction:" + super.toString() + " " + String.valueOf(this.xnx);
    }

    @Override
    protected void aaa(dzj dzj2) {
        super.aaa(dzj2);
        dzh dzh2 = (dzh)dzj2;
        dzh2.afb(this.xnx.ion());
    }
}

