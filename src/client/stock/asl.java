// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class asl
extends asq {
    public SFGUID[] glq = null;

    public asl() {
        super(20);
    }

    @Override
    public Object bzj() {
        if (this.glq != null) {
            return this.bzk();
        }
        return null;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asl asl2 = (asl)asq2;
        if (this.glq != null) {
            asl2.glq = this.bzk();
        }
    }

    private SFGUID[] bzk() {
        SFGUID[] sFGUIDArray = new SFGUID[this.glq.length];
        int n = this.glq.length;
        for (int i = 0; i < n; ++i) {
            sFGUIDArray[i] = (SFGUID)this.glq[i].clone();
        }
        return sFGUIDArray;
    }
}

