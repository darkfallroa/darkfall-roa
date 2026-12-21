// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ahw {
    public static final int dmg = 1;
    public static final int dmh = 2;
    public static final int dmi = 3;
    public static final int dmj = 4;
    public static final int dmk = 5;
    public static final int dml = 6;
    public static final int dmm = 7;
    private static final int dmn = 7;
    private static final String[] dmo = new String[]{"Invalid Key", "Clan", "Explicit", "Party", "Private", "Public", "Relation", "Duel"};

    public static String afr(int n) {
        if (n < 0 || n >= dmo.length) {
            nhv.aav(5, "SFKeyConstants", "SFKeyConstants() KeyType is invalid.");
            return null;
        }
        return dmo[n];
    }

    public static int acr(String string) {
        if (string == null) {
            nhv.aav(5, "SFKeyConstants", "getKeyType() KeyName is null.");
            return -1;
        }
        int n = dmo.length;
        for (int i = 1; i < n; ++i) {
            if (!dmo[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav(5, "SFKeyConstants", "getKeyType() KeyName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean afs(int n) {
        switch (n) {
            case 1: 
            case 2: 
            case 4: {
                return true;
            }
        }
        nhv.aav(5, "SFKeyConstants", "isCreateItemSubscriptions() Invalid keytype provided: " + ahw.afr(n) + "'");
        assert (false);
        return false;
    }

    public static boolean aft(int n) {
        return n > 0 && n <= 7;
    }

    public static boolean afu(int n) {
        switch (n) {
            case 1: 
            case 3: 
            case 7: {
                return true;
            }
        }
        return false;
    }

    private ahw() {
    }
}

