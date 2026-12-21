// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class rsz
extends gup {
    public static final double cqyq = 60.0;
    public SFGUID ili;
    public String aai;
    public boolean cqyr;

    rsz() {
        super(28428);
    }

    public static String cnx(String string) {
        if (string == null) {
            return null;
        }
        String[] stringArray = string.trim().split("\\s+");
        if (stringArray.length != 2 || !stringArray[0].matches("[A-Za-z0-9]{1,32}") || !stringArray[1].matches("[A-Za-z0-9]{1,32}")) {
            return null;
        }
        return stringArray[0] + " " + stringArray[1];
    }

    public static rsz aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, String string, boolean bl) {
        rsz rsz2 = (rsz)ndj2.atl(28428);
        rsz2.bfa(sFGUID);
        rsz2.ili = sFGUID2;
        rsz2.aai = string;
        rsz2.cqyr = bl;
        return rsz2;
    }
}

