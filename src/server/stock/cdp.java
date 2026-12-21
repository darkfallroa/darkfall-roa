// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cdp
extends all {
    public static final int dzC = 1;
    public static final int dzD = 2;
    public static final int dzE = 3;
    public static final int dzF = 4;
    public SFGUID GUID = null;
    public int dzG = 0;
    public float oN = 0.0f;

    public cdp() {
        super(13);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        cdp cdp2 = (cdp)enm2;
        cdp2.GUID = this.GUID;
        cdp2.dzG = this.dzG;
        cdp2.oN = this.oN;
    }
}

