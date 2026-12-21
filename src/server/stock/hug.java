// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class hug
extends enm {
    public SFGameTime izY = null;

    public hug() {
        super(37);
    }

    @Override
    public Object dK() {
        return this.izY;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        hug hug2 = (hug)enm2;
        hug2.izY = this.izY;
    }
}

