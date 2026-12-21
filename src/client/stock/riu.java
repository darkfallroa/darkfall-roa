// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFGUID;

public final class riu {
    public static final int cnbs = 0;
    public static final int cnbt = 1;
    public static final int cnbu = 2;
    public static final int cnbv = 3;

    private riu() {
    }

    public static int aaa(boolean bl, Boolean bl2, String string) {
        if (bl && string != null) {
            return 2;
        }
        if (bl2 == null) {
            return 3;
        }
        return bl2 != false ? 1 : 0;
    }

    public static boolean aaa(boolean bl, Boolean bl2, boolean bl3) {
        return !bl && bl2 == null && !bl3;
    }

    public static boolean aaa(SFGUID sFGUID, int n, SFGUID sFGUID2, int n2, String string) {
        if (sFGUID != null) {
            return sFGUID.equals(sFGUID2);
        }
        return n == n2 && string == null;
    }

    public static afm[] aaa(afm[] afmArray, String string, String string2) {
        afm[] afmArray2 = afmArray == null ? new afm[]{} : afmArray;
        ArrayList<afm> arrayList = new ArrayList<afm>();
        boolean bl = false;
        boolean bl2 = false;
        for (afm afm2 : afmArray2) {
            if (afm2 == null) continue;
            afm afm3 = afm2.anj();
            if (afm3.getType() == 3079 && afm3 instanceof agi) {
                ((agi)afm3).ach(string);
                bl = true;
            } else if (afm3.getType() == 3082 && afm3 instanceof agi) {
                if (string2 == null) continue;
                ((agi)afm3).ach(string2);
                bl2 = true;
            }
            arrayList.add(afm3);
        }
        if (!bl) {
            arrayList.add(riu.acu(3079, string));
        }
        if (string2 != null && !bl2) {
            arrayList.add(riu.acu(3082, string2));
        }
        return arrayList.toArray(new afm[arrayList.size()]);
    }

    private static agi acu(int n, String string) {
        agi agi2 = new agi();
        agi2.setType(n);
        agi2.ach(string);
        return agi2;
    }
}

