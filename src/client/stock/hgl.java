// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgl
extends hge {
    public static final int akqv = 1;
    public static final int akqw = 2;
    private int akqx = 0;
    private SFGUID akqy = null;

    hgl() {
        super(4111);
    }

    public int lss() {
        return this.akqx;
    }

    public void cvq(int n) {
        this.akqx = n;
    }

    public SFGUID lst() {
        return this.akqy;
    }

    public void bjt(SFGUID sFGUID) {
        this.akqy = sFGUID;
    }
}

