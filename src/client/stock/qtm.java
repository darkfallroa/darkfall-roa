// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class qtm {
    private static final Map chyf = new HashMap();
    private static final Map chyg = new HashMap();
    private static final Map chyh = new HashMap();
    private static final Map chyi = new HashMap();
    private static SFGUID cnmq = null;
    private static SFGUID cnmr = null;

    private qtm() {
    }

    public static synchronized void ads(SFGUID sFGUID, SFGUID sFGUID2) {
        cnmq = sFGUID;
        cnmr = sFGUID2;
    }

    public static synchronized SFGUID bvj(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.equals(cnmq) ? cnmr : null;
    }

    public static synchronized void aaf(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        if (sFGUID2 == null) {
            return;
        }
        if (!chyf.containsKey(sFGUID2)) {
            chyf.put(sFGUID2, new qxo());
        }
        if (sFGUID3 != null) {
            chyg.put(sFGUID3, sFGUID2);
            chyi.put(sFGUID2, sFGUID3);
        }
        if (sFGUID != null) {
            chyh.put(sFGUID, sFGUID2);
        }
    }

    public static synchronized SFGUID bsf(SFGUID sFGUID) {
        return sFGUID == null ? null : (SFGUID)chyh.get(sFGUID);
    }

    public static synchronized void adi(SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3;
        if (sFGUID != null && (sFGUID3 = (SFGUID)chyh.remove(sFGUID)) != null) {
            chyf.remove(sFGUID3);
            chyi.remove(sFGUID3);
        }
        if (sFGUID2 != null) {
            chyg.remove(sFGUID2);
        }
    }

    public static synchronized void aad(SFGUID sFGUID, nip nip2) {
        qxo qxo2 = (qxo)chyf.get(sFGUID);
        if (qxo2 != null) {
            qxo2.aam(nip2);
        }
    }

    public static synchronized nip adf(SFGUID sFGUID, int n) {
        qxo qxo2 = (qxo)chyf.get(sFGUID);
        return qxo2 == null ? null : qxo2.ekx(n);
    }

    public static synchronized nip adg(SFGUID sFGUID, int n) {
        qxo qxo2 = (qxo)chyf.get(sFGUID);
        return qxo2 == null ? null : qxo2.eme(n);
    }

    public static synchronized int bsg(SFGUID sFGUID) {
        qxo qxo2 = (qxo)chyf.get(sFGUID);
        return qxo2 == null ? Integer.MIN_VALUE : qxo2.vvs();
    }

    public static synchronized nip bsh(SFGUID sFGUID) {
        qxo qxo2 = (qxo)chyf.get(sFGUID);
        return qxo2 == null ? null : qxo2.vvt();
    }

    public static synchronized SFGUID bsi(SFGUID sFGUID) {
        return (SFGUID)chyg.get(sFGUID);
    }

    public static synchronized SFGUID bsj(SFGUID sFGUID) {
        return sFGUID == null ? null : (SFGUID)chyi.get(sFGUID);
    }

    public static synchronized String vjf() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vessels=").append(chyf.size());
        stringBuilder.append(" engineKeys=");
        for (SFGUID sFGUID : chyg.keySet()) {
            stringBuilder.append(sFGUID).append(' ');
        }
        return stringBuilder.toString();
    }
}

