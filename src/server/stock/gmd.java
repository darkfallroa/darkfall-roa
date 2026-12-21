// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;

public class gmd
extends enm {
    public SFColor hsI = null;

    public gmd() {
        super(10);
    }

    @Override
    public Object dK() {
        return new SFColor(this.hsI);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        gmd gmd2 = (gmd)enm2;
        gmd2.hsI = new SFColor(this.hsI);
    }
}

