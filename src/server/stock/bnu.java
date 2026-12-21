// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bnu
extends fio {
    private float ake;

    @Override
    public Object getValue() {
        return new Float(this.ake);
    }

    public void setValue(float f2) {
        this.ake = f2;
    }

    public bnu TQ() {
        bnu bnu2 = new bnu();
        bnu2.ake = this.ake;
        bnu2.tj = this.tj;
        bnu2.aOr = this.aOr;
        bnu2.gdE = this.gdE;
        bnu2.aOs = this.aOs;
        bnu2.gdF = this.gdF;
        bnu2.aOu = this.aOu;
        return bnu2;
    }
}

