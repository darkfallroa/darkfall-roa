// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import java.util.TreeSet;

public final class ruj {
    private static final Set crmx = new TreeSet();
    static nrt crmy;
    public static final nfo crmz;
    private static final ndk crna;

    private ruj() {
    }

    public static void aac(nrt nrt2) {
        if (crmy != null) {
            crmy.sqw().aaa(false, crna);
        }
        crmy = nrt2;
        ruj.coh(nrt2.suf());
        nrt2.sqw().aaa(true, crna);
        crmz.say();
    }

    public static boolean flg(int n) {
        return crmx.contains(n);
    }

    public static void ada(int n, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = bl ? crmx.add(n) : crmx.remove(n);
        if (!bl2) {
            return;
        }
        if (crmy != null) {
            crmy.buc(ruj.xuu());
        }
        crmz.say();
    }

    static String xuu() {
        StringBuilder stringBuilder = new StringBuilder();
        for (Integer n : crmx) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(n);
        }
        return stringBuilder.toString();
    }

    static void coh(String string) {
        crmx.clear();
        if (string != null) {
            for (String string2 : string.split(",")) {
                try {
                    if (string2.trim().length() <= 0) continue;
                    crmx.add(Integer.valueOf(string2.trim()));
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
    }

    static {
        crmz = new nfo();
        crna = new ruk();
    }
}

