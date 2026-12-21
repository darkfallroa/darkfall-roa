// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzg
extends dzf {
    private baa cyv = null;

    public baa kfh() {
        return this.cyv;
    }

    public void aah(baa baa2) {
        this.cyv = baa2;
    }

    @Override
    public String toString() {
        return "SFEnchantingModifierFunction:" + super.toString() + " " + String.valueOf(this.cyv);
    }

    @Override
    protected void aaa(dzj dzj2) {
        super.aaa(dzj2);
        dzg dzg2 = (dzg)dzj2;
        dzg2.aah(this.cyv.cix());
    }
}

