// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class dae {
    private SFGUID jik;
    private czz tbh;
    private int lov = 0;
    private int tbi = 0;
    private int tbj = 0;
    private int tbk = 0;
    private int tbl = 0;
    private Map tbm = ner.rzk();
    private int tbn = 0;
    private boolean tbo = false;
    private SFGUID tbp;

    public dae(SFGUID sFGUID, czz czz2) {
        this.tbh = czz2;
        this.jik = sFGUID;
    }

    public void aad(dad dad2) {
        dad2.apz(true);
        this.tbm.put(dad2.boo(), dad2);
    }

    public void azp(SFGUID sFGUID) {
        dad dad2 = (dad)this.tbm.remove(sFGUID);
        if (dad2 == null) {
            return;
        }
        this.tbh.aaa(sFGUID, 0, 0, false, 0, 0, 0, 0, 0.0f);
    }

    public void aae(dad dad2) {
        this.tbm.remove(dad2.boo());
    }

    public boolean aaf(dad dad2) {
        return this.tbm.containsKey(dad2.boo());
    }

    public void bmo(int n) {
        this.lov += n;
        this.tbh.aca(this.jik, this.lov);
    }

    void hyp() {
        this.lov = 0;
        this.tbi = 0;
        this.tbj = 0;
        this.tbk = 0;
        this.tbl = 0;
        this.tbn = 0;
        for (dad dad2 : this.tbm.values()) {
            this.tbh.aaa(dad2.boo(), 0, 0, false, 0, 0, 0, 0, 0.0f);
        }
    }

    void hyq() {
        int n = 0;
        for (Map.Entry entry : this.tbh.hxy().entrySet()) {
            int n2;
            if (((SFGUID)entry.getKey()).equals(this.jik) || (n2 = ((Integer)entry.getValue()).intValue()) <= n) continue;
            n = n2;
        }
        int n3 = 0;
        int n4 = 0;
        czm czm2 = this.tbh.hxx();
        if (czm2 != null) {
            n3 = czm2.hvs();
            n4 = czm2.hvt();
        }
        for (dad dad2 : this.tbm.values()) {
            if (dad2.hyn() > 0 || !dad2.hym() && this.tbi == this.lov && this.tbj == n && this.tbk == n3 && this.tbl == n4) continue;
            dad2.apz(false);
            this.tbh.aaa(dad2.boo(), this.lov, n, this.tbh.ehz(), this.tbn, n3, n4, dad2.hyn(), dad2.hyo());
        }
        this.tbi = this.lov;
        this.tbj = n;
        this.tbk = n3;
        this.tbl = n4;
    }

    public void aaa(Set set2, float f, int n) {
        int n2 = 0;
        for (Map.Entry entry : this.tbh.hxy().entrySet()) {
            int n3;
            if (((SFGUID)entry.getKey()).equals(this.jik) || (n3 = ((Integer)entry.getValue()).intValue()) <= n2) continue;
            n2 = n3;
        }
        int n4 = 0;
        int n5 = 0;
        czm czm2 = this.tbh.hxx();
        if (czm2 != null) {
            n4 = czm2.hvs();
            n5 = czm2.hvt();
        }
        for (SFGUID sFGUID : set2) {
            dad dad2 = (dad)this.tbm.get(sFGUID);
            if (dad2 == null) {
                this.tbm.remove(sFGUID);
                continue;
            }
            dad2.aay(n, f);
            this.tbh.aaa(dad2.boo(), this.lov, n2, this.tbh.ehz(), this.tbn, n4, n5, dad2.hyn(), dad2.hyo());
        }
    }

    public void azq(SFGUID sFGUID) {
        dad dad2 = (dad)this.tbm.get(sFGUID);
        if (dad2 != null) {
            dad2.aay(-1, 0.0f);
        }
    }

    public SFGUID azj() {
        return this.jik;
    }

    public int getScore() {
        return this.lov;
    }

    public boolean evk() {
        return !this.tbm.isEmpty();
    }

    public SFGUID[] hyr() {
        SFGUID[] sFGUIDArray = new SFGUID[this.tbm.size()];
        int n = 0;
        for (dad dad2 : this.tbm.values()) {
            sFGUIDArray[n] = dad2.boo();
            ++n;
        }
        return sFGUIDArray;
    }

    public void bmp(int n) {
        this.tbn |= n;
    }

    public void bmq(int n) {
        this.tbn &= ~n;
    }

    public int hys() {
        return this.tbn;
    }

    public SFGUID hyt() {
        return this.tbp;
    }

    public void azr(SFGUID sFGUID) {
        this.tbp = sFGUID;
    }

    public String hyu() {
        ArrayList arrayList = new ArrayList();
        for (dad dad2 : this.tbm.values()) {
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("characterName", dad2.awb());
            hashMap.put("characterID", Integer.toString(dad2.boo().getObjectSpaceGUID()));
            if (dad2.auz() != null) {
                hashMap.put("clanName", dad2.awc());
                hashMap.put("clanGUID", dad2.auz().toString());
            } else {
                hashMap.put("clanName", "");
                hashMap.put("clanGUID", "");
            }
            arrayList.add(hashMap);
        }
        return ((Object)arrayList).toString();
    }
}

