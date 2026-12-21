// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cyp
extends jax {
    public int bsq = 0;

    cyp() {
        super(16386);
    }

    public static cyp c(sf sf2, SFGUID sFGUID, int n2) {
        cyp cyp2 = (cyp)sf2.bR(16386);
        cyp2.hD(sFGUID);
        cyp2.bsq = n2;
        return cyp2;
    }
}

