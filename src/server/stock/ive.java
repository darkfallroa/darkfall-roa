// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ive
extends jax {
    public int bsq = 0;

    ive() {
        super(16385);
    }

    public static ive f(sf sf2, SFGUID sFGUID, int n2) {
        ive ive2 = (ive)sf2.bR(16385);
        ive2.hD(sFGUID);
        ive2.bsq = n2;
        return ive2;
    }
}

