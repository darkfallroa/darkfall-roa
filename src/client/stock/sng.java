// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.instrument.SFInstrumentType;

public class sng {
    public static final int cymh = 8;
    public static final int cymi = -1;
    public static final int cymj = 1;
    private static final int[] cymk = new int[]{0, 2, 4, 5, 7, 9, 11, 12};

    private sng() {
    }

    public static int aaa(SFInstrumentType sFInstrumentType, int n, int n2) {
        if (sFInstrumentType == null || n < 0 || n >= 8) {
            return -1;
        }
        if (sFInstrumentType.isPercussion()) {
            int[] nArray = sFInstrumentType.getDrumHits();
            return nArray[Math.min(n, nArray.length - 1)];
        }
        int n3 = Math.max(-1, Math.min(1, n2));
        return sng.acs(sFInstrumentType.getKeyboardBase() + 12 * n3 + cymk[n], sFInstrumentType.getMinNote(), sFInstrumentType.getMaxNote());
    }

    public static int aad(SFInstrumentType sFInstrumentType, int n) {
        if (sFInstrumentType == null || n < 0 || n > 127) {
            return -1;
        }
        if (sFInstrumentType.isPercussion()) {
            int[] nArray = sFInstrumentType.getDrumHits();
            int n2 = nArray[0];
            for (int i = 1; i < nArray.length; ++i) {
                int n3;
                int n4 = Math.abs(nArray[i] - n);
                if (n4 >= (n3 = Math.abs(n2 - n)) && (n4 != n3 || nArray[i] >= n2)) continue;
                n2 = nArray[i];
            }
            return n2;
        }
        return sng.acs(n, sFInstrumentType.getMinNote(), sFInstrumentType.getMaxNote());
    }

    public static boolean aae(SFInstrumentType sFInstrumentType, int n) {
        if (sFInstrumentType == null) {
            return false;
        }
        if (sFInstrumentType.isPercussion()) {
            int[] nArray = sFInstrumentType.getDrumHits();
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n) continue;
                return true;
            }
            return false;
        }
        return n >= sFInstrumentType.getMinNote() && n <= sFInstrumentType.getMaxNote();
    }

    public static String aaf(SFInstrumentType sFInstrumentType, int n) {
        if (!sng.aae(sFInstrumentType, n)) {
            return null;
        }
        return sFInstrumentType.getSampleFolder() + "/note_" + n + ".xml";
    }

    private static int acs(int n, int n2, int n3) {
        int n4;
        for (n4 = n; n4 < n2; n4 += 12) {
        }
        while (n4 > n3) {
            n4 -= 12;
        }
        return n4;
    }
}

