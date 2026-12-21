// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public class rbw {
    private static final String cldo = "SFTerritoryBonusClientPush";
    static final double cldp = 5.0;
    private final aiq cldq;
    private int cjoy = Integer.MIN_VALUE;
    private int cjoz = Integer.MIN_VALUE;
    private SFGUID cjpa = null;
    private int cjpb = Integer.MIN_VALUE;
    private double cldr = 0.0;
    private rby clds = null;
    private Map cpka = null;
    private Map cpkb = null;
    static final long cpkc = 30000L;
    private final int[] cldt = new int[8];

    public rbw(aiq aiq2) {
        this.cldq = aiq2;
    }

    public void aak(int n, double d) {
        boolean bl;
        int n2 = qbx.qrp();
        SFGUID sFGUID = this.cldq.auz();
        int n3 = this.cldq.bbc() != null ? this.cldq.bbc().ordinal() : 0;
        boolean bl2 = bl = n2 != this.cjoy || n != this.cjoz || n3 != this.cjpb || !rbw.adh(sFGUID, this.cjpa);
        if (!bl && d < this.cldr) {
            return;
        }
        this.cjoy = n2;
        this.cjoz = n;
        this.cjpa = sFGUID;
        this.cjpb = n3;
        this.cldr = d + 5.0;
        if (!this.wen()) {
            this.cjoy = Integer.MIN_VALUE;
            return;
        }
        rby rby2 = this.aah(n, sFGUID, n3);
        if (this.clds != null && this.clds.aac(rby2) && rpb.aaa(this.cpka, this.cpkb, 30000L)) {
            return;
        }
        if (this.aaa(rby2)) {
            this.clds = rby2;
            this.cpka = this.cpkb;
        }
    }

    private boolean wen() {
        return this.cldq.awu() && this.cldq.getMessageDelegator() != null;
    }

    public void erz(int n) {
        int n2;
        SFGUID sFGUID = this.cldq.auz();
        rby rby2 = this.aah(n, sFGUID, n2 = this.cldq.bbc() != null ? this.cldq.bbc().ordinal() : 0);
        if (this.aaa(rby2)) {
            this.clds = rby2;
            this.cpka = this.cpkb;
        }
    }

    public void bjr() {
        this.cjoy = Integer.MIN_VALUE;
        this.cjoz = Integer.MIN_VALUE;
        this.cjpa = null;
        this.cjpb = Integer.MIN_VALUE;
        this.cldr = 0.0;
        this.clds = null;
        this.cpka = null;
    }

    private rby aah(int n, SFGUID sFGUID, int n2) {
        for (int i = 0; i < this.cldt.length; ++i) {
            this.cldt[i] = this.cldq.erb(i);
        }
        Map map2 = qbx.aag(n, sFGUID, n2);
        this.cpkb = qbx.adu(sFGUID, n2);
        LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<Integer, Integer>();
        long l = System.currentTimeMillis();
        for (Map.Entry entry : this.cpkb.entrySet()) {
            linkedHashMap.put((Integer)entry.getKey(), (int)Math.max(0L, ((Long)entry.getValue() - l) / 1000L));
        }
        return rbx.aaa(n, this.cldt, map2, linkedHashMap);
    }

    private boolean aaa(rby rby2) {
        if (!this.cldq.awu()) {
            return false;
        }
        if (this.cldq.getMessageDelegator() == null) {
            return false;
        }
        SFGUID sFGUID = new SFGUID(this.cldq.axt(), net.bpct.getObjectSpaceGUID(), net.bpct.getObjectGUID());
        fla fla2 = (fla)this.cldq.getMessageDelegator().aap(34305, this.cldq.getGUID(), sFGUID);
        fla2.ahou = rby2.akfl;
        fla2.ahov = rby2.cldy;
        this.cldq.getMessageDelegator().abd(fla2);
        return true;
    }

    private static boolean adh(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return sFGUID2 == null;
        }
        return sFGUID.equals(sFGUID2);
    }
}

