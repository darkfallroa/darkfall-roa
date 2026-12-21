// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class enh
extends enf {
    public int pou = 0;
    public float glh = 0.0f;

    enh() {
        super(7425);
    }

    @Override
    public String toString() {
        return "StateID = " + (this.pou & 0xFFFF) + " : " + super.toString();
    }
}

