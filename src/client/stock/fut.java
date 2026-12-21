// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fut
extends fwj {
    public boolean agf = false;

    fut() {
        super(8008);
    }

    public static fut aac(ndj ndj2, SFGUID sFGUID, boolean bl) {
        fut fut2 = (fut)ndj2.atl(8007);
        fut2.bfa(sFGUID);
        fut2.agf = bl;
        return fut2;
    }
}

