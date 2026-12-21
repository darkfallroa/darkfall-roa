// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fpv
extends fpy {
    public SFVector3 blw = null;

    public fpv() {
        super(38);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        fpv fpv2 = (fpv)enm2;
        fpv2.blw = this.blw;
    }
}

