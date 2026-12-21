// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lxk
extends enm {
    public SFGUID jxj = null;

    public lxk() {
        super(21);
    }

    @Override
    public Object dK() {
        if (this.jxj != null) {
            return new SFGUID(this.jxj.getGUID());
        }
        return null;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        lxk lxk2 = (lxk)enm2;
        if (this.jxj != null) {
            lxk2.jxj = new SFGUID(this.jxj.getGUID());
        }
    }
}

