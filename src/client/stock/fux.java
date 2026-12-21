// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fux
extends fwj {
    public SFGUID ili = null;
    public String onu = null;

    fux() {
        super(7999);
    }

    public static fux aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, String string) {
        fux fux2 = (fux)ndj2.atl(7999);
        fux2.bfa(sFGUID);
        fux2.ili = sFGUID2;
        fux2.onu = string;
        return fux2;
    }
}

