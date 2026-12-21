// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class qco
extends qcm {
    public String[] cdqb = null;
    public int[] cdqc = null;
    public int[] cdlf = null;
    public byte[] cdqd = null;
    public int[] cdle = null;
    public int[] cdrb = null;
    public static final int cdrc = 0;
    public static final int cdrd = 1;
    public int[] cdlg = null;
    public SFGUID[] cdlh = null;
    public int[] cdli = null;
    public int[] cdre = null;
    public SFGUID[] cdrf = null;
    public int[] cjpd = null;
    public int[] cjpl = null;
    public int[] cjpm = null;
    public float[] cjpn = null;
    public int[] cjpo = null;
    public int[] cjpp = null;
    public int[] cqyz = null;
    public int[] cqza = null;
    public int[] cqzb = null;
    public int[] cqzc = null;
    public int[] cqzd = null;
    public String[] cqze = null;

    qco() {
        super(34817);
    }

    public qco wie() {
        qco qco2 = (qco)this.clone();
        if (qco2 == null) {
            return null;
        }
        qco2.cdqb = qco.acn(this.cdqb);
        qco2.cdqc = qco.adx(this.cdqc);
        qco2.cdlf = qco.adx(this.cdlf);
        qco2.cdqd = qco.aac(this.cdqd);
        qco2.cdle = qco.adx(this.cdle);
        qco2.cdrb = qco.adx(this.cdrb);
        qco2.cdlg = qco.adx(this.cdlg);
        qco2.cdlh = qco.abj(this.cdlh);
        qco2.cdli = qco.adx(this.cdli);
        qco2.cdre = qco.adx(this.cdre);
        qco2.cdrf = qco.abj(this.cdrf);
        qco2.cjpd = qco.adx(this.cjpd);
        qco2.cjpl = qco.adx(this.cjpl);
        qco2.cjpm = qco.adx(this.cjpm);
        qco2.cjpn = qco.aao(this.cjpn);
        qco2.cjpo = qco.adx(this.cjpo);
        qco2.cjpp = qco.adx(this.cjpp);
        qco2.cqyz = qco.adx(this.cqyz);
        qco2.cqza = qco.adx(this.cqza);
        qco2.cqzb = qco.adx(this.cqzb);
        qco2.cqzc = qco.adx(this.cqzc);
        qco2.cqzd = qco.adx(this.cqzd);
        qco2.cqze = qco.acn(this.cqze);
        return qco2;
    }

    private static int[] adx(int[] nArray) {
        if (nArray == null) {
            return null;
        }
        int[] nArray2 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    private static byte[] aac(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        byte[] byArray2 = new byte[byArray.length];
        System.arraycopy(byArray, 0, byArray2, 0, byArray.length);
        return byArray2;
    }

    private static float[] aao(float[] fArray) {
        if (fArray == null) {
            return null;
        }
        float[] fArray2 = new float[fArray.length];
        System.arraycopy(fArray, 0, fArray2, 0, fArray.length);
        return fArray2;
    }

    private static String[] acn(String[] stringArray) {
        if (stringArray == null) {
            return null;
        }
        String[] stringArray2 = new String[stringArray.length];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        return stringArray2;
    }

    private static SFGUID[] abj(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null) {
            return null;
        }
        SFGUID[] sFGUIDArray2 = new SFGUID[sFGUIDArray.length];
        System.arraycopy(sFGUIDArray, 0, sFGUIDArray2, 0, sFGUIDArray.length);
        return sFGUIDArray2;
    }

    public static qco usf() {
        return new qco();
    }
}

