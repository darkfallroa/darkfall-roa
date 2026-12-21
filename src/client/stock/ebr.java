// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.util.SFGUID;

public class ebr
extends cgf {
    private static Map abjy = ner.rzk();
    private static int abjz = 100;
    private static Map abka = ner.rzk();
    private static int abkb = 100;
    private static Map abkc = ner.rzk();
    private static int abkd = 100;
    private static final char[] abke = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final Random abkf = new Random();
    private static final Map abkg = ner.rzk();
    private static final List abkh = ner.rzj();

    public static final String atn(String string) {
        return (String)abkg.get(string);
    }

    public static final String ato(String string) {
        if (abkg.containsKey(string)) {
            return (String)abkg.get(string);
        }
        String string2 = null;
        boolean bl = false;
        while (!bl) {
            char[] cArray = new char[32];
            for (int i = 0; i < 32; ++i) {
                cArray[i] = abke[abkf.nextInt(abke.length)];
            }
            string2 = new String(cArray);
            if (abkh.contains(string2)) continue;
            abkg.put(string, string2);
            abkh.add(string2);
            bl = true;
        }
        return string2;
    }

    public static final void atp(String string) {
        if (string == null) {
            nhv.aav(5, "SFWebGateIDManager", "removeChallengeKey() UserName is NULL.");
            return;
        }
        String string2 = (String)abkg.remove(string);
        if (string2 == null) {
            nhv.aav(5, "SFWebGateIDManager", "removeChallengeKey() No challenge key for Customer :" + string);
        }
        if (!abkh.remove(string)) {
            nhv.aav(5, "SFWebGateIDManager", "removeChallengeKey() No used challenge key for Customer :" + string);
        }
    }

    public static void bfp(SFGUID sFGUID) {
        if (!abka.containsKey(sFGUID)) {
            abka.put(sFGUID, abkb);
            ++abkb;
        }
    }

    public static SFGUID chk(int n) {
        if (abka.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : abka.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Integer n2 = (Integer)entry.getValue();
            if (n2 != n) continue;
            return sFGUID;
        }
        return null;
    }

    public static Integer bfq(SFGUID sFGUID) {
        return (Integer)abka.get(sFGUID);
    }

    public static void bfr(SFGUID sFGUID) {
        if (!abjy.containsKey(sFGUID)) {
            abjy.put(sFGUID, abjz);
            ++abjz;
        }
    }

    public static SFGUID chl(int n) {
        if (abjy.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : abjy.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Integer n2 = (Integer)entry.getValue();
            if (n2 != n) continue;
            return sFGUID;
        }
        return null;
    }

    public static Integer bfs(SFGUID sFGUID) {
        return (Integer)abjy.get(sFGUID);
    }

    public static void chm(int n) {
        if (!abkc.containsKey(n)) {
            abkc.put(n, abkd);
            ++abkd;
        }
    }

    public static Integer chn(int n) {
        if (abkc.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : abkc.entrySet()) {
            Integer n2 = (Integer)entry.getKey();
            Integer n3 = (Integer)entry.getValue();
            if (n3 != n) continue;
            return n2;
        }
        return null;
    }

    public static Integer cho(int n) {
        return (Integer)abkc.get(n);
    }
}

