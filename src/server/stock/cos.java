// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cos {
    private long dSe;
    private static final int dSf = 56;
    private static final long dSg = 0x1000000L;
    private static final long dSh = 0L;

    protected SFGUID ais() {
        ++this.dSe;
        if (this.dSe >= 0x1000000L) {
            this.dSe = 0L;
        }
        long l2 = this.dSe;
        SFGUID sFGUID = new SFGUID(l2);
        return sFGUID;
    }
}

