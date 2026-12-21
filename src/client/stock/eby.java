// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.util.SFGUID;

public class eby {
    private static final long abma = 10L;
    private static final long abmb = 10L;
    private long abmc = 0L;
    private static final char[] abmd = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private final Random abme = new Random();
    private final Map abmf = ner.rzk();
    private final Map abmg = ner.rzk();
    private final Map abmh = ner.rzk();
    private final nea abmi = ner.rzp();
    private final Map abmj = ner.rzt();
    private static long abmk = 0L;
    public static final int abml = 5;
    private final Map abmm = ner.rzk();
    private final Map abmn = ner.rzk();
    private static final long abmo = 15L;
    private static final int abmp = 3;
    private static final int abmq = 4;

    public boolean atv(String string) {
        if (!this.abmm.containsKey(string)) {
            this.abmm.put(string, new nhz(eby.klj(), 1));
            return true;
        }
        nhz nhz2 = (nhz)this.abmm.get(string);
        if ((Integer)nhz2.bszw >= 3) {
            return false;
        }
        this.abmm.put(string, new nhz(eby.klj(), (Integer)nhz2.bszw + 1));
        return true;
    }

    public boolean atw(String string) {
        if (!this.abmn.containsKey(string)) {
            this.abmn.put(string, new nhz(eby.klj(), 1));
            return true;
        }
        nhz nhz2 = (nhz)this.abmn.get(string);
        if ((Integer)nhz2.bszw >= 4) {
            return false;
        }
        this.abmn.put(string, new nhz(eby.klj(), (Integer)nhz2.bszw + 1));
        return true;
    }

    public void klh() {
        if (this.abmn.isEmpty()) {
            return;
        }
        Iterator iterator = this.abmn.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string = (String)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            Long l = (Long)nhz2.bszv;
            long l2 = eby.klj();
            if (l2 - l <= 900000000L) continue;
            iterator.remove();
        }
    }

    public void kli() {
        if (this.abmm.isEmpty()) {
            return;
        }
        Iterator iterator = this.abmm.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string = (String)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            Long l = (Long)nhz2.bszv;
            long l2 = eby.klj();
            if (l2 - l <= 900000000L) continue;
            iterator.remove();
        }
    }

    public void abc(String string, String string2) {
        nhz nhz2;
        nhz nhz3 = (nhz)this.abmm.remove(string);
        if (nhz3 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "loginSuccessfull() There is no entry for IP " + string);
            assert (false);
        }
        if ((nhz2 = (nhz)this.abmn.remove(string2)) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "loginSuccessfull() There is no entry for AccountName " + string2);
            assert (false);
        }
    }

    static long klj() {
        return System.currentTimeMillis() * 1000L;
    }

    static long klk() {
        long l = eby.klj();
        if (l <= abmk) {
            l = abmk + 1L;
        }
        abmk = l;
        return l;
    }

    private String kll() {
        char[] cArray = new char[32];
        for (int i = 0; i < 32; ++i) {
            cArray[i] = abmd[this.abme.nextInt(abmd.length)];
        }
        return new String(cArray);
    }

    public String bft(SFGUID sFGUID) {
        return (String)this.abmg.get(sFGUID);
    }

    public String bfu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.abmg.containsKey(sFGUID)) {
            assert (false);
            return null;
        }
        String string = this.kll();
        this.abmg.put(sFGUID, string);
        return string;
    }

    public void aaw(SFGUID sFGUID, String string) {
        ArrayList arrayList;
        if (this.abmf.containsKey(string)) {
            assert (false);
            return;
        }
        if (this.abmg.containsKey(sFGUID)) {
            this.abmf.remove(this.abmg.remove(sFGUID));
        }
        if ((arrayList = this.abmi.abp(sFGUID)) != null) {
            for (ebx ebx2 : arrayList) {
                if (!ebx2.klb()) continue;
                assert (false);
                return;
            }
        }
        this.abmf.put(string, sFGUID);
        this.abmg.put(sFGUID, string);
    }

    public void bfv(SFGUID sFGUID) {
        assert (sFGUID != null);
        String string = (String)this.abmg.get(sFGUID);
        if (string == null) {
            return;
        }
        assert (this.abmf.containsKey(string));
        ArrayList arrayList = this.abmi.abp(sFGUID);
        LinkedList linkedList = null;
        if (arrayList != null) {
            linkedList = ner.rzo();
            for (ebx ebx2 : arrayList) {
                if (!ebx2.klb()) continue;
                linkedList.add(ebx2);
            }
        }
        if (linkedList != null && !linkedList.isEmpty()) {
            for (ebx ebx2 : linkedList) {
                this.aab(ebx2);
            }
        }
        this.abmf.remove(string);
        this.abmg.remove(sFGUID);
    }

    public ebx atx(String string) {
        ebx ebx2 = (ebx)this.abmh.get(string);
        if (ebx2 != null) {
            ebx2.klg();
        }
        return ebx2;
    }

    public ebx abd(String string, String string2) {
        SFGUID sFGUID = (SFGUID)this.abmf.get(string);
        if (sFGUID == null) {
            return null;
        }
        ebx ebx2 = new ebx(this, sFGUID, true, this.kln(), string2);
        this.abmh.put(ebx2.klf(), ebx2);
        this.abmi.put(sFGUID, ebx2);
        return ebx2;
    }

    public ebx aty(String string) {
        SFGUID sFGUID = (SFGUID)this.abmf.get(string);
        if (sFGUID == null) {
            return null;
        }
        ArrayList arrayList = this.abmi.abp(sFGUID);
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (ebx ebx2 : arrayList) {
            if (!ebx2.klb()) continue;
            return ebx2;
        }
        return null;
    }

    public ebx aax(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return null;
        }
        if (string == null) {
            return null;
        }
        Collection collection = this.bfw(sFGUID);
        if (collection != null && collection.size() >= 5) {
            return null;
        }
        ebx ebx2 = new ebx(this, sFGUID, false, this.kln(), string);
        this.abmh.put(ebx2.klf(), ebx2);
        this.abmi.put(sFGUID, ebx2);
        return ebx2;
    }

    public Collection bfw(SFGUID sFGUID) {
        if (this.abmi.isEmpty()) {
            return null;
        }
        ArrayList arrayList = this.abmi.abp(sFGUID);
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = ner.dwb(arrayList.size());
        for (ebx ebx2 : arrayList) {
            if (ebx2.klb()) continue;
            arrayList2.add(ebx2);
        }
        return arrayList2;
    }

    public List klm() {
        Object object2;
        ArrayList arrayList = ner.rzj();
        long l = eby.klj();
        if (l - this.abmc < 10000000L) {
            return arrayList;
        }
        this.abmc = l;
        long l2 = l - 600000000L;
        List list = null;
        Iterator<Object> iterator = this.abmj.keySet().iterator();
        while (iterator.hasNext() && (Long)(object2 = (Long)iterator.next()) <= l2) {
            if (list == null) {
                list = ner.rzo();
            }
            list.add((ebx)this.abmj.get(object2));
            arrayList.add(((ebx)this.abmj.get(object2)).kle().getObjectSpaceGUID());
            iterator.remove();
        }
        if (list != null) {
            for (Object object2 : list) {
                this.aab((ebx)object2);
            }
        }
        return arrayList;
    }

    public void atz(String string) {
        assert (string != null);
        ebx ebx2 = this.atx(string);
        if (ebx2 != null) {
            this.aab(ebx2);
        }
    }

    void aaa(ebx ebx2) {
        if (ebx2 == null) {
            return;
        }
        if (ebx2.klb()) {
            return;
        }
        if (ebx2.klc() != 0L) {
            this.abmj.remove(ebx2.klc());
        }
        ebx2.ably = eby.klk();
        this.abmj.put(ebx2.ably, ebx2);
    }

    private void aab(ebx ebx2) {
        if (ebx2.kle() != null) {
            this.abmi.aag(ebx2.kle(), ebx2);
        }
        if (ebx2.klf() != null) {
            this.abmh.remove(ebx2.klf());
        }
        if (ebx2.klf() != null) {
            this.abmj.remove(ebx2.klc());
        }
    }

    private String kln() {
        String string = this.kll();
        if (this.abmh.containsKey(string)) {
            string = this.kln();
        }
        return string;
    }
}

