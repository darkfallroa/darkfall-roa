// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class emz
extends ena
implements ekp {
    private int lge = -1;
    private String hna;
    private SFGUID ldr;

    emz() {
        super(30215);
    }

    @Override
    public int hqo() {
        return this.lge;
    }

    @Override
    public void blt(int n) {
        this.lge = n;
    }

    public String ckl() {
        return this.hna;
    }

    public void ajo(String string) {
        this.hna = string;
    }

    public SFGUID eeu() {
        return this.ldr;
    }

    public void akv(SFGUID sFGUID) {
        this.ldr = sFGUID;
    }
}

