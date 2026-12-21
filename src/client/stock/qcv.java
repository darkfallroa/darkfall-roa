// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class qcv {
    public static final nhw cdtx = hhq.akxy;
    private static final String cdty = "SFManagerForTerritoryMap";
    private final njj cdtz;
    private final nfo cdua = new nfo();
    private static String[] cdqb = null;
    private static int[] cdqc = null;
    private static int[] cdlf = null;
    private static byte[] cdqd = null;
    private static int[] cdrb = null;
    private static Map cvmc = null;
    private static Map cvmd = null;
    private static long cdub = 0L;
    private final ndf cduc = new qcw(this);

    public qcv(njj njj2) {
        this.cdtz = njj2;
        this.bal(true);
    }

    public final ndi usw() {
        return this.cdua;
    }

    public boolean usx() {
        return cdqb != null;
    }

    public String egy(int n) {
        if (cdqb == null || n < 0 || n >= cdqb.length) {
            return "";
        }
        String string = cdqb[n];
        return string == null ? "" : string;
    }

    public int egz(int n) {
        if (cdqc == null || n < 0 || n >= cdqc.length) {
            return -1;
        }
        return cdqc[n];
    }

    public int eha(int n) {
        if (cdlf == null || n < 0 || n >= cdlf.length) {
            return 0;
        }
        return rpf.fhq(cdlf[n]);
    }

    public int fqh(int n) {
        if (cdlf == null || n < 0 || n >= cdlf.length) {
            return 0;
        }
        return rpf.fhr(cdlf[n]);
    }

    public byte ehb(int n) {
        if (cdqd == null || n < 0 || n >= cdqd.length) {
            return 0;
        }
        return cdqd[n];
    }

    private static Map aal(qco qco2) {
        int[] nArray = qco2.cqyz;
        int[] nArray2 = qco2.cqza;
        int[] nArray3 = qco2.cqzb;
        int[] nArray4 = qco2.cqzc;
        if (nArray == null || nArray2 == null || nArray3 == null || nArray4 == null) {
            return null;
        }
        if (nArray2.length != nArray.length || nArray3.length != nArray.length || nArray4.length != nArray.length) {
            return null;
        }
        HashMap<Integer, sgs> hashMap = new HashMap<Integer, sgs>();
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray2[i] < 0) continue;
            hashMap.put(nArray[i], new sgs(nArray2[i], nArray3[i], nArray4[i] >> 8 & 0xFF, nArray4[i] & 0xFF));
        }
        return hashMap;
    }

    public sgs fqi(int n) {
        if (cvmc == null) {
            return null;
        }
        return (sgs)cvmc.get(n);
    }

    public boolean ymv() {
        return cvmc != null;
    }

    public static int fqj(int n) {
        Map map2 = cvmc;
        if (map2 == null || n < 0) {
            return -1;
        }
        sgs sgs2 = (sgs)map2.get(n);
        return sgs2 == null ? -1 : sgs2.cvme;
    }

    private static Map aam(qco qco2) {
        int[] nArray = qco2.cqzd;
        String[] stringArray = qco2.cqze;
        if (nArray == null || stringArray == null || stringArray.length != nArray.length) {
            return null;
        }
        HashMap<Integer, String> hashMap = new HashMap<Integer, String>();
        for (int i = 0; i < nArray.length; ++i) {
            if (stringArray[i] == null || stringArray[i].length() <= 0) continue;
            hashMap.put(nArray[i], stringArray[i]);
        }
        return hashMap;
    }

    public String fqk(int n) {
        if (cvmd == null || cvmd.isEmpty()) {
            return null;
        }
        return (String)cvmd.get(n);
    }

    public int ehc(int n) {
        if (cdrb == null || n < 0 || n >= cdrb.length) {
            return 0;
        }
        return cdrb[n];
    }

    public int usy() {
        if (!this.usx()) {
            return 0;
        }
        long l = (System.nanoTime() - cdub) / 1000000000L;
        if (l < 0L) {
            return 0;
        }
        if (l > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int)l;
    }

    public List usz() {
        return qcx.aaa(cdqb, cdqc, cdlf, cdqd, cdrb);
    }

    public void dispose() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.cdtz.btpz.aab(bl, qco.class, this.cduc);
    }

    void aad(qco qco2) {
        if (qco2 == null) {
            return;
        }
        int n = 1024;
        if (qco2.cdqb == null || qco2.cdqb.length != 1024 || qco2.cdqc == null || qco2.cdqc.length != 1024 || qco2.cdlf == null || qco2.cdlf.length != 1024 || qco2.cdqd == null || qco2.cdqd.length != 1024) {
            cdtx.bro("SFManagerForTerritoryMap.handleSnapshot() malformed ownership snapshot ignored (expected 1024 entries per array) -- previous snapshot retained");
            return;
        }
        boolean bl = qco2.cdrb != null && qco2.cdrb.length == 1024;
        String[] stringArray = new String[1024];
        int[] nArray = new int[1024];
        int[] nArray2 = new int[1024];
        byte[] byArray = new byte[1024];
        int[] nArray3 = new int[1024];
        for (int i = 0; i < 1024; ++i) {
            stringArray[i] = qco2.cdqb[i] == null ? "" : qco2.cdqb[i];
            nArray[i] = qco2.cdqc[i];
            nArray2[i] = qco2.cdlf[i];
            byArray[i] = rpo.aac(qco2.cdqd[i]);
            nArray3[i] = bl ? qco2.cdrb[i] : 0;
        }
        cdqb = stringArray;
        cdqc = nArray;
        cdlf = nArray2;
        cdqd = byArray;
        cdrb = nArray3;
        cvmc = qcv.aal(qco2);
        cvmd = qcv.aam(qco2);
        rpk.acl(rpk.aah(qco2));
        cdub = System.nanoTime();
        this.cdua.say();
    }
}

