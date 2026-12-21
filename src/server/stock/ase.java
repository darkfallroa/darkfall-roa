// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ase
extends fhc {
    public int[] baa = null;

    ase() {
        super(12822);
    }

    public static ase a(sf sf2, SFGUID sFGUID, int[] nArray) {
        ase ase2 = (ase)sf2.bR(12822);
        ase2.hD(sFGUID);
        ase2.baa = nArray;
        return ase2;
    }
}

