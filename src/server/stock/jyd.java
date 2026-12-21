// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jyd
extends kze {
    public iya dCo;

    public jyd() {
        super(2828);
    }

    public static jyd a(sf sf2, SFGUID sFGUID, iya iya2) {
        assert (sFGUID != null);
        assert (iya2 != null);
        jyd jyd2 = (jyd)sf2.bR(2828);
        jyd2.vj = sFGUID;
        jyd2.dCo = iya2.bLF();
        return jyd2;
    }
}

