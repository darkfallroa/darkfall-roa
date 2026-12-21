// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bhw
extends enm {
    public jei ctt = null;

    public bhw() {
        super(30);
    }

    @Override
    public Object dK() {
        return this.ctt == null ? null : new jei(this.ctt);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        bhw bhw2 = (bhw)enm2;
        if (this.ctt != null) {
            bhw2.ctt = new jei(this.ctt);
        }
    }
}

