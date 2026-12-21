// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mgx
extends mhc {
    public static final int bklk = 1;
    public static final int bkll = 2;
    private int bklm = 0;
    private SFGUID aob = null;
    private SFVector3 bkln = null;

    mgx() {
        this.clt(2057);
    }

    public int rcb() {
        return this.bklm;
    }

    public void dpd(int n) {
        this.bklm = n;
    }

    public SFGUID rbt() {
        return this.aob;
    }

    public void aak(SFGUID sFGUID) {
        this.aob = sFGUID;
    }

    public SFVector3 rcc() {
        return this.bkln;
    }

    public void aib(SFVector3 sFVector3) {
        this.bkln = sFVector3;
    }
}

