// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.util.SFGUID;

public class hdg
extends esw {
    private static Map hUs = kvs.cgz();
    private static int hUt = 100;
    private static Map hUu = kvs.cgz();
    private static int hUv = 100;
    private static Map hUw = kvs.cgz();
    private static int hUx = 100;
    private static final char[] hUy = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final Random cmN = new Random();
    private static final Map hUz = kvs.cgz();
    private static final List hUA = kvs.cgy();

    public static final String lx(String string) {
        return (String)hUz.get(string);
    }

    public static final String ly(String string) {
        if (hUz.containsKey(string)) {
            return (String)hUz.get(string);
        }
        String string2 = null;
        boolean bl2 = false;
        while (!bl2) {
            char[] cArray = new char[32];
            for (int i2 = 0; i2 < 32; ++i2) {
                cArray[i2] = hUy[cmN.nextInt(hUy.length)];
            }
            string2 = new String(cArray);
            if (hUA.contains(string2)) continue;
            hUz.put(string, string2);
            hUA.add(string2);
            bl2 = true;
        }
        return string2;
    }

    public static final void lz(String string) {
        if (string == null) {
            dkh.c(5, "SFWebGateIDManager", "removeChallengeKey() UserName is NULL.");
            return;
        }
        String string2 = (String)hUz.remove(string);
        if (string2 == null) {
            dkh.c(5, "SFWebGateIDManager", "removeChallengeKey() No challenge key for Customer :" + string);
        }
        if (!hUA.remove(string)) {
            dkh.c(5, "SFWebGateIDManager", "removeChallengeKey() No used challenge key for Customer :" + string);
        }
    }

    public static void iM(SFGUID sFGUID) {
        if (!hUu.containsKey(sFGUID)) {
            hUu.put(sFGUID, hUv);
            ++hUv;
        }
    }

    public static SFGUID yU(int n2) {
        if (hUu.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : hUu.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Integer n3 = (Integer)entry.getValue();
            if (n3 != n2) continue;
            return sFGUID;
        }
        return null;
    }

    public static Integer iN(SFGUID sFGUID) {
        return (Integer)hUu.get(sFGUID);
    }

    public static void iO(SFGUID sFGUID) {
        if (!hUs.containsKey(sFGUID)) {
            hUs.put(sFGUID, hUt);
            ++hUt;
        }
    }

    public static SFGUID yV(int n2) {
        if (hUs.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : hUs.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            Integer n3 = (Integer)entry.getValue();
            if (n3 != n2) continue;
            return sFGUID;
        }
        return null;
    }

    public static Integer iP(SFGUID sFGUID) {
        return (Integer)hUs.get(sFGUID);
    }

    public static void yW(int n2) {
        if (!hUw.containsKey(n2)) {
            hUw.put(n2, hUx);
            ++hUx;
        }
    }

    public static Integer yX(int n2) {
        if (hUw.isEmpty()) {
            return null;
        }
        for (Map.Entry entry : hUw.entrySet()) {
            Integer n3 = (Integer)entry.getKey();
            Integer n4 = (Integer)entry.getValue();
            if (n4 != n2) continue;
            return n3;
        }
        return null;
    }

    public static Integer yY(int n2) {
        return (Integer)hUw.get(n2);
    }
}

