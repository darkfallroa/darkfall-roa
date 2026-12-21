// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

final class sgt
implements ndu {
    private static final String cvmi = "party_loot_log.xml";
    private static final long cvmj = 21600000L;
    static final int cvmk = 2000;
    private static final int cvml = 64;
    private static final int cvmm = 128;
    private static final int cvmn = 1000000;
    private static final int cvmo = 64;
    private static final char cvmp = '^';
    private static final char cvmq = '|';
    private static final char cvmr = ';';
    private String cvms = "";
    private long cvmt = 0L;
    private String ckso = "";

    private sgt() {
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.cvms = sFPersistence.persist("Party", this.cvms);
        this.cvmt = sFPersistence.persist("SavedAt", this.cvmt);
        this.ckso = sFPersistence.persist("Entries", this.ckso);
        return sFPersistence.isReading();
    }

    static List cqw(String string) {
        if (string == null) {
            return null;
        }
        sgt sgt2 = new sgt();
        try {
            nie.aaa(sgt2, SFPersistentStore$Direction.INPUT, cvmi, "GuiPersistence", SFDarkfallConfig.bpim);
        }
        catch (RuntimeException runtimeException) {
            sgt.clear();
            return null;
        }
        if (sgt2.ckso == null || sgt2.ckso.isEmpty()) {
            return null;
        }
        long l = System.currentTimeMillis() - sgt2.cvmt;
        if (!string.equals(sgt2.cvms) || l < 0L || l > 21600000L) {
            sgt.clear();
            return null;
        }
        List list = sgt.cjj(sgt2.ckso);
        if (list == null) {
            sgt.clear();
        }
        return list;
    }

    static void aae(String string, List list) {
        if (string == null) {
            return;
        }
        ArrayList<qqj> arrayList = new ArrayList<qqj>();
        for (qqj qqj2 : list) {
            if (qqj2.chcv != 0) continue;
            arrayList.add(qqj2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = Math.max(0, arrayList.size() - 2000); i < arrayList.size(); ++i) {
            qqj qqj3 = (qqj)arrayList.get(i);
            if (stringBuilder.length() > 0) {
                stringBuilder.append('^');
            }
            stringBuilder.append(sgt.adl(qqj3.chcx, 64)).append('|').append(sgt.adl(qqj3.chcy, 128)).append('|').append(qqj3.chdb).append('|').append(qqj3.chda).append('|');
            String[] stringArray = qqj3.chcz;
            for (int j = 0; stringArray != null && j < stringArray.length && j < 64; ++j) {
                stringBuilder.append(j == 0 ? "" : String.valueOf(';')).append(sgt.adl(stringArray[j], 64));
            }
        }
        sgt.agb(string, stringBuilder.toString());
    }

    static void clear() {
        sgt.agb("", "");
    }

    private static void agb(String string, String string2) {
        sgt sgt2 = new sgt();
        sgt2.cvms = string;
        sgt2.cvmt = System.currentTimeMillis();
        sgt2.ckso = string2;
        try {
            nie.aaa(sgt2, SFPersistentStore$Direction.OUTPUT, cvmi, "GuiPersistence", SFDarkfallConfig.bpim);
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private static String adl(String string, int n) {
        if (string == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length() && stringBuilder.length() < n; ++i) {
            char c = string.charAt(i);
            if (c < ' ' || c >= '\u007f' || c == '^' || c == '|' || c == ';' || c == '<' || c == '>' || c == '&' || c == '\"') continue;
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    static List cjj(String string) {
        ArrayList<qqj> arrayList = new ArrayList<qqj>();
        String[] stringArray = string.split("\\^", -1);
        if (stringArray.length > 2000) {
            return null;
        }
        try {
            for (String string2 : stringArray) {
                String[] stringArray2;
                String[] stringArray3 = string2.split("\\|", -1);
                if (stringArray3.length != 5) {
                    return null;
                }
                String string3 = stringArray3[0];
                String string4 = stringArray3[1];
                int n = Integer.parseInt(stringArray3[2]);
                long l = Long.parseLong(stringArray3[3]);
                String[] stringArray4 = stringArray2 = stringArray3[4].isEmpty() ? new String[]{} : stringArray3[4].split(String.valueOf(';'), -1);
                if (string3.isEmpty() || string3.length() > 64 || !string3.equals(sgt.adl(string3, 64)) || string4.isEmpty() || string4.length() > 128 || !string4.equals(sgt.adl(string4, 128)) || n < 1 || n > 1000000 || l <= 0L || stringArray2.length > 64) {
                    return null;
                }
                for (String string5 : stringArray2) {
                    if (!string5.isEmpty() && string5.equals(sgt.adl(string5, 64))) continue;
                    return null;
                }
                String object = string3 + " looted " + string4 + (String)(n > 1 ? " x" + n : "");
                arrayList.add(new qqj(0, null, string3, string4, stringArray2, l, n, object));
            }
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        return arrayList;
    }
}

