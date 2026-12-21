// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class esw
extends erv {
    public int afza = 0;
    public String afzb;
    public int afzc;

    esw() {
        super(12841);
    }

    public static esw aaa(ndj ndj2, SFGUID sFGUID, int n, String string) {
        esw esw2 = (esw)ndj2.atl(12841);
        esw2.bfa(sFGUID);
        esw2.afza = n;
        esw2.afzb = string;
        return esw2;
    }
}

