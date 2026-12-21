// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class niz {
    private long btox;
    private static final int btoy = 56;
    private static final long btoz = 0x1000000L;
    private static final long btpa = 0L;

    protected SFGUID sjb() {
        ++this.btox;
        if (this.btox >= 0x1000000L) {
            this.btox = 0L;
        }
        long l = this.btox;
        SFGUID sFGUID = new SFGUID(l);
        return sFGUID;
    }
}

