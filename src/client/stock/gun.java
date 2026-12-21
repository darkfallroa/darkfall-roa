// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gun
extends gup {
    public int aauz;
    public int aava;
    public SFGUID ili;

    gun() {
        super(28420);
    }

    public static gun aaa(ndj ndj2, SFGUID sFGUID, int n, int n2, SFGUID sFGUID2) {
        gun gun2 = (gun)ndj2.atl(28420);
        gun2.bfa(sFGUID);
        gun2.aauz = n;
        gun2.aava = n2;
        gun2.ili = sFGUID2;
        return gun2;
    }
}

