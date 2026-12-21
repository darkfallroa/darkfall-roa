// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gne
extends enm {
    public SFVector3 blw = null;

    public gne() {
        super(39);
    }

    @Override
    public Object dK() {
        return new SFVector3(this.blw);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        gne gne2 = (gne)enm2;
        gne2.blw = new SFVector3(this.blw);
    }
}

