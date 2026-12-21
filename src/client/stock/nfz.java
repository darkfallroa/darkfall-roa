// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;

public final class nfz {
    public static final int btac = 5000;
    public static final String btad = "(created, not assigned)";
    public static final int clqc = 2000;
    private static final long btae = 180000L;
    public static final long btaf = 10000L;
    private static final Object btag = new Object();
    private static final Map btah = new HashMap();
    private static final Map btai = new HashMap();
    private static long btaj = 0L;
    private static final String cyje = nfz.class.getName();
    private static final String cyjf = nga.class.getName();
    private static final String cyjg = dxg.class.getName();
    private static final int cyjh = 3;

    private nfz() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void bmx(SFGUID sFGUID) {
        if (!net.bmq(sFGUID)) {
            return;
        }
        Object object = btag;
        synchronized (object) {
            if (btah.containsKey(sFGUID)) {
                return;
            }
            btah.put(sFGUID, btah.size() >= 2000 ? "(created, not assigned) " + nfz.wgy() : btad);
        }
    }

    private static String wgy() {
        StackTraceElement[] stackTraceElementArray = new Throwable().getStackTrace();
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        for (int i = 0; i < stackTraceElementArray.length && n < 3; ++i) {
            String string;
            String string2 = stackTraceElementArray[i].getClassName();
            if (n == 0 && (string2.equals(cyje) || string2.equals(cyjf) || string2.equals(cyjg))) continue;
            int n2 = string2.lastIndexOf(46);
            String string3 = string = n2 >= 0 ? string2.substring(n2 + 1) : string2;
            if (n > 0) {
                stringBuilder.append(" < ");
            }
            stringBuilder.append(string).append('.').append(stackTraceElementArray[i].getMethodName()).append(':').append(stackTraceElementArray[i].getLineNumber());
            ++n;
        }
        return n > 0 ? stringBuilder.toString() : "(caller unknown)";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(SFGUID sFGUID, SFObject sFObject) {
        if (!net.bmq(sFGUID)) {
            return;
        }
        Object object = btag;
        synchronized (object) {
            Object object2 = sFObject.getClass().getSimpleName();
            if (sFObject instanceof SFSpecialEffect) {
                object2 = (String)object2 + "(" + ((SFSpecialEffect)sFObject).getSpecialEffectName() + ")";
            }
            btah.put(sFGUID, object2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void bmy(SFGUID sFGUID) {
        if (!net.bmq(sFGUID)) {
            return;
        }
        Object object = btag;
        synchronized (object) {
            if (!btai.containsKey(sFGUID)) {
                btai.put(sFGUID, System.currentTimeMillis());
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void bmz(SFGUID sFGUID) {
        if (!net.bmq(sFGUID)) {
            return;
        }
        Object object = btag;
        synchronized (object) {
            btah.remove(sFGUID);
            btai.remove(sFGUID);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean sbf() {
        long l = System.currentTimeMillis();
        Object object = btag;
        synchronized (object) {
            if (l - btaj < 180000L) {
                return false;
            }
            btaj = l;
            return true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static List sbg() {
        Object object = btag;
        synchronized (object) {
            HashMap hashMap = new HashMap(btah);
            return new ArrayList(hashMap.entrySet());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static List sbh() {
        Object object = btag;
        synchronized (object) {
            HashMap hashMap = new HashMap(btai);
            return new ArrayList(hashMap.entrySet());
        }
    }
}

