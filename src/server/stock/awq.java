// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class awq {
    public static final int bmQ = 1;
    public static final int bmR = 2;
    public static final int bmS = 3;
    public static final int bmT = 4;
    public static final int bmU = 5;
    public static final int bmV = 6;
    private static final int bmW = 6;
    private static final String[] bmX = new String[]{"Invalid Key", "Clan", "Explicit", "Party", "Private", "Public", "Relation"};

    public static String gk(int n2) {
        if (n2 < 0 || n2 >= bmX.length) {
            dkh.c(5, "SFKeyConstants", "SFKeyConstants() KeyType is invalid.");
            return null;
        }
        return bmX[n2];
    }

    public static int cV(String string) {
        if (string == null) {
            dkh.c(5, "SFKeyConstants", "getKeyType() KeyName is null.");
            return -1;
        }
        int n2 = bmX.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            if (!bmX[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        dkh.c(5, "SFKeyConstants", "getKeyType() KeyName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean gl(int n2) {
        switch (n2) {
            case 1: 
            case 2: 
            case 4: {
                return true;
            }
        }
        dkh.c(5, "SFKeyConstants", "isCreateItemSubscriptions() Invalid keytype provided: " + awq.gk(n2) + "'");
        assert (false);
        return false;
    }

    public static boolean gm(int n2) {
        return n2 > 0 && n2 <= 6;
    }

    public static boolean gn(int n2) {
        switch (n2) {
            case 1: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    private awq() {
    }
}

