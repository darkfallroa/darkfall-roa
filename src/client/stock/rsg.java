// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import spenefett.util.SFGUID;

public final class rsg {
    public static final long cqox = 30000L;

    private rsg() {
    }

    public static boolean bxv(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        int n = sFGUID.getNodeID();
        return n >= 0 && n <= 1023;
    }

    public static String aal(int[] nArray, int n) {
        if (nArray == null || n <= 0) {
            return null;
        }
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        for (int n2 : nArray) {
            if (n2 <= 0) continue;
            linkedHashSet.add(n2);
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        Object object = new StringBuilder();
        for (Integer n3 : linkedHashSet) {
            if (((StringBuilder)object).length() == 0) {
                ((StringBuilder)object).append("SELECT ").append(n3).append(" AS id");
                continue;
            }
            ((StringBuilder)object).append(" UNION ALL SELECT ").append(n3);
        }
        return "INSERT INTO darkfall.title_character (TitleID, AccountID) SELECT t.id, " + n + " FROM (" + String.valueOf(object) + ") t WHERE NOT EXISTS (SELECT 1 FROM darkfall.title_character tc WHERE tc.TitleID = t.id AND tc.AccountID = " + n + ")";
    }

    public static boolean aaj(long l, long l2) {
        return l2 - l >= 30000L;
    }
}

