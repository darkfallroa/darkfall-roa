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
import org.apache.commons.collections.MultiMap;
import spenefett.util.SFGUID;

public class jbz {
    private static final long juF = 10L;
    private static final long juG = 10L;
    private long juH = 0L;
    private static final char[] hUy = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private final Random cmN = new Random();
    private final Map juI = kvs.cgz();
    private final Map juJ = kvs.cgz();
    private final Map juK = kvs.cgz();
    private final MultiMap juL = kvs.cgE();
    private final Map juM = kvs.cgJ();
    private static long juN = 0L;
    public static final int juO = 5;
    private final Map juP = kvs.cgz();
    private final Map juQ = kvs.cgz();
    private static final long juR = 15L;
    private static final int juS = 3;
    private static final int juT = 4;

    public boolean pe(String string) {
        if (!this.juP.containsKey(string)) {
            this.juP.put(string, new gms(jbz.bOn(), 1));
            return true;
        }
        gms gms2 = (gms)this.juP.get(string);
        if ((Integer)gms2.fGJ >= 3) {
            return false;
        }
        this.juP.put(string, new gms(jbz.bOn(), (Integer)gms2.fGJ + 1));
        return true;
    }

    public boolean pf(String string) {
        if (!this.juQ.containsKey(string)) {
            this.juQ.put(string, new gms(jbz.bOn(), 1));
            return true;
        }
        gms gms2 = (gms)this.juQ.get(string);
        if ((Integer)gms2.fGJ >= 4) {
            return false;
        }
        this.juQ.put(string, new gms(jbz.bOn(), (Integer)gms2.fGJ + 1));
        return true;
    }

    public void bOl() {
        if (this.juQ.isEmpty()) {
            return;
        }
        Iterator iterator = this.juQ.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string = (String)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            Long l2 = (Long)gms2.fGI;
            long l3 = jbz.bOn();
            if (l3 - l2 <= 900000000L) continue;
            iterator.remove();
        }
    }

    public void bOm() {
        if (this.juP.isEmpty()) {
            return;
        }
        Iterator iterator = this.juP.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            String string = (String)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            Long l2 = (Long)gms2.fGI;
            long l3 = jbz.bOn();
            if (l3 - l2 <= 900000000L) continue;
            iterator.remove();
        }
    }

    public void W(String string, String string2) {
        gms gms2;
        gms gms3 = (gms)this.juP.remove(string);
        if (gms3 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "loginSuccessfull() There is no entry for IP " + string);
            assert (false);
        }
        if ((gms2 = (gms)this.juQ.remove(string2)) == null) {
            dkh.c(5, this.getClass().getSimpleName(), "loginSuccessfull() There is no entry for AccountName " + string2);
            assert (false);
        }
    }

    static long bOn() {
        return System.currentTimeMillis() * 1000L;
    }

    static long getTimeStamp() {
        long l2 = jbz.bOn();
        if (l2 <= juN) {
            l2 = juN + 1L;
        }
        juN = l2;
        return l2;
    }

    private String bOo() {
        char[] cArray = new char[32];
        for (int i2 = 0; i2 < 32; ++i2) {
            cArray[i2] = hUy[this.cmN.nextInt(hUy.length)];
        }
        return new String(cArray);
    }

    public String kw(SFGUID sFGUID) {
        return (String)this.juJ.get(sFGUID);
    }

    public String kx(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.juJ.containsKey(sFGUID)) {
            assert (false);
            return null;
        }
        String string = this.bOo();
        this.juJ.put(sFGUID, string);
        return string;
    }

    public void j(SFGUID sFGUID, String string) {
        Collection collection;
        if (this.juI.containsKey(string)) {
            assert (false);
            return;
        }
        if (this.juJ.containsKey(sFGUID)) {
            this.juI.remove(this.juJ.remove(sFGUID));
        }
        if ((collection = (Collection)this.juL.get(sFGUID)) != null) {
            for (hee hee2 : collection) {
                if (!hee2.bpg()) continue;
                assert (false);
                return;
            }
        }
        this.juI.put(string, sFGUID);
        this.juJ.put(sFGUID, string);
    }

    public void ky(SFGUID sFGUID) {
        assert (sFGUID != null);
        String string = (String)this.juJ.get(sFGUID);
        if (string == null) {
            return;
        }
        assert (this.juI.containsKey(string));
        Collection collection = (Collection)this.juL.get(sFGUID);
        LinkedList linkedList = null;
        if (collection != null) {
            linkedList = kvs.cgD();
            for (hee hee2 : collection) {
                if (!hee2.bpg()) continue;
                linkedList.add(hee2);
            }
        }
        if (linkedList != null && !linkedList.isEmpty()) {
            for (hee hee2 : linkedList) {
                this.b(hee2);
            }
        }
        this.juI.remove(string);
        this.juJ.remove(sFGUID);
    }

    public hee pg(String string) {
        hee hee2 = (hee)this.juK.get(string);
        if (hee2 != null) {
            hee2.bpj();
        }
        return hee2;
    }

    public hee X(String string, String string2) {
        SFGUID sFGUID = (SFGUID)this.juI.get(string);
        if (sFGUID == null) {
            return null;
        }
        hee hee2 = new hee(this, sFGUID, true, this.bOq(), string2);
        this.juK.put(hee2.amk(), hee2);
        this.juL.put(sFGUID, hee2);
        return hee2;
    }

    public hee ph(String string) {
        SFGUID sFGUID = (SFGUID)this.juI.get(string);
        if (sFGUID == null) {
            return null;
        }
        Collection collection = (Collection)this.juL.get(sFGUID);
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        for (hee hee2 : collection) {
            if (!hee2.bpg()) continue;
            return hee2;
        }
        return null;
    }

    public hee k(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return null;
        }
        if (string == null) {
            return null;
        }
        Collection collection = this.kz(sFGUID);
        if (collection != null && collection.size() >= 5) {
            return null;
        }
        hee hee2 = new hee(this, sFGUID, false, this.bOq(), string);
        this.juK.put(hee2.amk(), hee2);
        this.juL.put(sFGUID, hee2);
        return hee2;
    }

    public Collection kz(SFGUID sFGUID) {
        if (this.juL.isEmpty()) {
            return null;
        }
        Collection collection = (Collection)this.juL.get(sFGUID);
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.Il(collection.size());
        for (hee hee2 : collection) {
            if (hee2.bpg()) continue;
            arrayList.add(hee2);
        }
        return arrayList;
    }

    public List bOp() {
        Object object2;
        ArrayList arrayList = kvs.cgy();
        long l2 = jbz.bOn();
        if (l2 - this.juH < 10000000L) {
            return arrayList;
        }
        this.juH = l2;
        long l3 = l2 - 600000000L;
        List list = null;
        Iterator<Object> iterator = this.juM.keySet().iterator();
        while (iterator.hasNext() && (Long)(object2 = (Long)iterator.next()) <= l3) {
            if (list == null) {
                list = kvs.cgD();
            }
            list.add(this.juM.get(object2));
            arrayList.add(((hee)this.juM.get(object2)).EC().getObjectSpaceGUID());
            iterator.remove();
        }
        if (list != null) {
            for (Object object2 : list) {
                this.b((hee)object2);
            }
        }
        return arrayList;
    }

    public void pi(String string) {
        assert (string != null);
        hee hee2 = this.pg(string);
        if (hee2 != null) {
            this.b(hee2);
        }
    }

    void a(hee hee2) {
        if (hee2 == null) {
            return;
        }
        if (hee2.bpg()) {
            return;
        }
        if (hee2.bph() != 0L) {
            this.juM.remove(hee2.bph());
        }
        hee2.hVA = jbz.getTimeStamp();
        this.juM.put(hee2.hVA, hee2);
    }

    private void b(hee hee2) {
        if (hee2.EC() != null) {
            this.juL.remove(hee2.EC(), hee2);
        }
        if (hee2.amk() != null) {
            this.juK.remove(hee2.amk());
        }
        if (hee2.amk() != null) {
            this.juM.remove(hee2.bph());
        }
    }

    private String bOq() {
        String string = this.bOo();
        if (this.juK.containsKey(string)) {
            string = this.bOq();
        }
        return string;
    }
}

