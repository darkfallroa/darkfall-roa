// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rdg {
    private rdg() {
    }

    public static boolean aag(SFGUID sFGUID, long l) {
        if (l <= 0L) {
            return false;
        }
        return rdg.bth(sFGUID);
    }

    public static boolean bth(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (sFGUID.equals(SFGUID.DUMMY_GUID) || sFGUID.equals(SFGUID.RESERVED_GUID)) {
            return false;
        }
        int n = sFGUID.getNodeID();
        if (n < 300 || n > 399) {
            return false;
        }
        return sFGUID.getObjectSpaceGUID() != 0 || sFGUID.getObjectGUID() != 0;
    }

    public static String bti(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return sFGUID.getNodeID() + "." + sFGUID.getObjectSpaceGUID() + "." + sFGUID.getObjectGUID();
    }

    public static SFGUID chb(String string) {
        if (string == null) {
            return null;
        }
        String[] stringArray = string.trim().split("\\.", -1);
        if (stringArray.length != 3) {
            return null;
        }
        int[] nArray = new int[3];
        for (int i = 0; i < 3; ++i) {
            try {
                nArray[i] = Integer.parseInt(stringArray[i].trim());
            }
            catch (NumberFormatException numberFormatException) {
                return null;
            }
            if (nArray[i] >= 0) continue;
            return null;
        }
        if (!SFGUID.isGUIDComponentsCorrect(nArray[0], nArray[1], nArray[2])) {
            return null;
        }
        return new SFGUID(nArray[0], nArray[1], nArray[2]);
    }

    public static String adt(long l) {
        return Long.toString(l);
    }

    public static long chc(String string) {
        if (string == null) {
            return -1L;
        }
        try {
            return Long.parseLong(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1L;
        }
    }

    public static qaj aaa(qaj qaj2, SFGUID sFGUID, long l, String string) {
        qaj2.ccrn = "territory_credit";
        qaj2.fjk = rdg.bti(sFGUID);
        qaj2.ccsd = rdg.adt(l);
        qaj2.ahae = false;
        qaj2.alhz = string == null || string.trim().length() == 0 ? null : string.trim();
        return qaj2;
    }

    public static boolean aae(qaj qaj2) {
        return qaj2 != null && !qaj2.ahae && "territory_credit".equals(qaj2.ccrn);
    }

    public static qaj aab(qaj qaj2, SFGUID sFGUID, long l, String string) {
        qaj2.ccrn = "fortress_credit";
        qaj2.fjk = rdg.bti(sFGUID);
        qaj2.ccsd = rdg.adt(l);
        qaj2.ahae = false;
        qaj2.alhz = string == null || string.trim().length() == 0 ? null : string.trim();
        return qaj2;
    }

    public static boolean aag(qaj qaj2) {
        return qaj2 != null && !qaj2.ahae && "fortress_credit".equals(qaj2.ccrn);
    }

    public static boolean adk(SFGUID sFGUID, SFGUID sFGUID2) {
        return sFGUID != null && sFGUID2 != null && sFGUID.equals(sFGUID2);
    }

    public static boolean aer(String string, String string2) {
        if (string == null || string.trim().length() == 0) {
            return true;
        }
        if (string2 == null) {
            return false;
        }
        return string.trim().equalsIgnoreCase(string2.trim());
    }
}

