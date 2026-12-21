// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aqi
extends enm {
    public byte aOJ = 0;

    public aqi() {
        super(8);
    }

    @Override
    public Object dK() {
        return this.aOJ;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        aqi aqi2 = (aqi)enm2;
        aqi2.aOJ = this.aOJ;
    }
}

