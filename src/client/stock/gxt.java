// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gxt
extends gxv {
    private SFGUID akas = null;
    private boolean ajzm = false;

    public static gxt aat(ndj ndj2, SFGUID sFGUID) {
        gxt gxt2 = (gxt)ndj2.atl(11023);
        gxt2.bfa(sFGUID);
        return gxt2;
    }

    gxt() {
        super(11023);
    }

    public SFGUID lox() {
        return this.akas;
    }

    public void bjb(SFGUID sFGUID) {
        this.akas = sFGUID;
    }

    public boolean lon() {
        return this.ajzm;
    }

    public void ayy(boolean bl) {
        this.ajzm = bl;
    }
}

