// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eni
extends enf {
    public int afpz = 0;

    eni() {
        super(7426);
    }

    @Override
    public String toString() {
        return "StopStateID = " + (this.afpz & 0xFFFF) + " : " + super.toString();
    }
}

