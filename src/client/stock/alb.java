// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public final class alb {
    public static final long eqn = 250L;
    private static final long eqo = 600L;
    private static final long eqp = 5000L;
    private static final long atdb = 120000L;
    private static final float atde = 0.6f;
    private static final float atdf = 0.22f;
    private static final float atdg = 0.0015f;
    private static final float atdh = 12.0f;
    private static final long eqq = 100L;
    private static final int eqr = 3;
    private static final alb eqs = new alb();
    private final Map eqt = ner.rzk();
    private final Map equ = ner.rzk();
    private final Map eqv = ner.rzk();
    private final Map atdi = ner.rzk();
    private final Map atdj = ner.rzk();

    private alb() {
    }

    public static alb bib() {
        return eqs;
    }

    public synchronized void afz(SFGUID sFGUID) {
        this.aaj(sFGUID, null);
    }

    public synchronized void aaj(SFGUID sFGUID, String string) {
        this.aab(sFGUID, string, 0);
    }

    public synchronized void aab(SFGUID sFGUID, String string, int n) {
        if (sFGUID == null) {
            return;
        }
        if (this.afs(sFGUID)) {
            return;
        }
        if (this.afr(sFGUID)) {
            return;
        }
        long l = System.currentTimeMillis();
        this.eqt.put(sFGUID, l);
        ald ald2 = (ald)this.eqv.get(sFGUID);
        if (ald2 == null) {
            ald2 = new ald();
            this.eqv.put(sFGUID, ald2);
        }
        if (ald2.eqx == 0L || l - ald2.eqx > 100L) {
            ald2.eqw = l;
            ald2.eqy = 0;
        }
        ++ald2.eqy;
        ald2.eqx = l;
        if (n > 0) {
            this.aaa(sFGUID, n, l);
        }
        if (string != null && string.trim().length() > 0) {
            this.equ.put(sFGUID, string);
        }
        if (ald2.eqy >= 3) {
            String string2 = (String)this.equ.get(sFGUID);
            ale ale2 = (ale)this.atdj.get(sFGUID);
            if ((string2 == null || string2.length() == 0) && ale2 != null) {
                string2 = ale2.era;
            }
            if (string2 == null || string2.length() == 0) {
                string2 = "Unknown Speaker";
            }
            this.atdj.put(sFGUID, new ale(sFGUID, string2, l));
        }
    }

    public synchronized void aak(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return;
        }
        if (this.afs(sFGUID)) {
            return;
        }
        if (this.afr(sFGUID)) {
            return;
        }
        if (string == null || string.trim().length() == 0) {
            return;
        }
        this.equ.put(sFGUID, string);
    }

    public synchronized boolean aaa(SFGUID sFGUID, long l) {
        if (sFGUID == null) {
            return false;
        }
        Long l2 = (Long)this.eqt.get(sFGUID);
        if (l2 == null) {
            return false;
        }
        return l - l2 <= 250L;
    }

    public synchronized void aga(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.eqt.remove(sFGUID);
            this.equ.remove(sFGUID);
            this.eqv.remove(sFGUID);
        }
    }

    public synchronized List aab(long l, int n) {
        this.aan(l);
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.eqt.entrySet()) {
            ald ald2;
            long l2 = (Long)entry.getValue();
            if (l - l2 > 600L || (ald2 = (ald)this.eqv.get(entry.getKey())) == null || ald2.eqy < 3) continue;
            String string = (String)this.equ.get(entry.getKey());
            if (string == null || string.length() == 0) {
                string = "Unknown Speaker";
            }
            arrayList.add(new ale((SFGUID)entry.getKey(), string, l2));
        }
        Collections.sort(arrayList, new alc(this));
        if (n > 0 && arrayList.size() > n) {
            return arrayList.subList(0, n);
        }
        return arrayList;
    }

    public synchronized List aae(long l, int n) {
        this.adq(l);
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(this.atdj.values());
        Collections.sort(arrayList, new raw(this));
        if (n > 0 && arrayList.size() > n) {
            return arrayList.subList(0, n);
        }
        return arrayList;
    }

    private void adq(long l) {
        Iterator iterator = this.atdj.entrySet().iterator();
        while (iterator.hasNext()) {
            if (l - ((ale)iterator.next().getValue()).erb <= 120000L) continue;
            iterator.remove();
        }
    }

    public synchronized float aah(SFGUID sFGUID, long l) {
        if (sFGUID == null) {
            return 0.0f;
        }
        if (!this.aaa(sFGUID, l)) {
            return 0.0f;
        }
        rax rax2 = (rax)this.atdi.get(sFGUID);
        if (rax2 == null) {
            return 1.0f;
        }
        float f = rax2.atdn - rax2.atdl;
        if (f < 12.0f) {
            return 1.0f;
        }
        float f2 = (rax2.atdk - rax2.atdl) / f;
        if (f2 < 0.0f) {
            return 0.0f;
        }
        if (f2 > 1.0f) {
            return 1.0f;
        }
        return f2;
    }

    public synchronized SFGUID eur(int n) {
        for (SFGUID sFGUID : this.eqt.keySet()) {
            if (sFGUID == null || sFGUID.getObjectSpaceGUID() != n) continue;
            return sFGUID;
        }
        return null;
    }

    private void aaa(SFGUID sFGUID, int n, long l) {
        rax rax2 = (rax)this.atdi.get(sFGUID);
        if (rax2 == null) {
            rax2 = new rax();
            rax2.atdk = n;
            rax2.atdl = n;
            rax2.atdn = n;
            this.atdi.put(sFGUID, rax2);
            return;
        }
        float f = (float)n > rax2.atdk ? 0.6f : 0.22f;
        rax2.atdk += ((float)n - rax2.atdk) * f;
        if ((float)n < rax2.atdl) {
            rax2.atdl = n;
        }
        if ((float)n > rax2.atdn) {
            rax2.atdn = n;
        }
        rax2.atdl += (rax2.atdk - rax2.atdl) * 0.0015f;
        rax2.atdn += (rax2.atdk - rax2.atdn) * 0.0015f;
        if (rax2.atdn < rax2.atdl) {
            rax2.atdn = rax2.atdl;
        }
    }

    private void aan(long l) {
        Iterator iterator = this.eqt.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (l - (Long)entry.getValue() <= 5000L) continue;
            this.equ.remove(entry.getKey());
            this.eqv.remove(entry.getKey());
            this.atdi.remove(entry.getKey());
            iterator.remove();
        }
    }

    private boolean afr(SFGUID sFGUID) {
        if (sFGUID == null || net.dgh == null) {
            return false;
        }
        if (sFGUID.equals(net.dgh)) {
            return true;
        }
        return sFGUID.getObjectSpaceGUID() == net.dgh.getObjectSpaceGUID();
    }

    private boolean afs(SFGUID sFGUID) {
        return sFGUID == null || sFGUID.getObjectSpaceGUID() == 0 || sFGUID.getObjectGUID() == 0;
    }
}

