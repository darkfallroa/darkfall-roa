// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public final class qki {
    private static final Map citr = Collections.synchronizedMap(new WeakHashMap());

    private qki() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void aab(aiq aiq2, int n) {
        if (aiq2 == null || n <= 0) {
            return;
        }
        Map map2 = citr;
        synchronized (map2) {
            HashSet<Integer> hashSet = (HashSet<Integer>)citr.get(aiq2);
            if (hashSet == null) {
                hashSet = new HashSet<Integer>();
                citr.put(aiq2, hashSet);
            }
            hashSet.add(n);
        }
        if (aiq2.awu()) {
            qki.aad(aiq2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aas(aiq aiq2) {
        Integer[] integerArray;
        if (aiq2 == null) {
            return;
        }
        Map map2 = citr;
        synchronized (map2) {
            Set set2 = (Set)citr.get(aiq2);
            if (set2 == null || set2.isEmpty()) {
                return;
            }
            integerArray = set2.toArray(new Integer[set2.size()]);
        }
        for (int i = 0; i < integerArray.length; ++i) {
            qki.aad(aiq2, integerArray[i]);
        }
    }

    public static void aac(aiq aiq2, int n) {
        if (aiq2 != null && n > 0 && aiq2.awu()) {
            qki.aad(aiq2, n);
        }
    }

    private static void aad(aiq aiq2, int n) {
        try {
            qki.aae(aiq2, n);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFQuestEatStepFailsafe", "creditIfNoneCarried() " + String.valueOf(runtimeException));
        }
    }

    private static void aae(aiq aiq2, int n) {
        if (SFSkillConstants.vxx <= 0 || aiq2.ayo() == null) {
            return;
        }
        List list = aiq2.ayo().aab(SFSkillConstants.vxx, n, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        cux cux2 = aiq2.axi();
        if (cux2 == null || cux2.hag() == null) {
            return;
        }
        cdb cdb2 = cux2.hag().fgb();
        if (!(cdb2 instanceof cec) || ((cec)cdb2).eyr(n) > 0) {
            return;
        }
        aiq2.amm(SFSkillConstants.vxx, n);
    }
}

