// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

final class rug
implements ndu {
    static final int crlw = 0;
    static final int crlx = 0;
    static final int crly = 1;
    static final int crlz = 2;
    static final int crma = 3;
    static final int crmb = 0;
    static final int crmc = 1;
    static final int crmd = 2;
    static final int crme = 3;
    static final int crmf = 0;
    static final int crmg = 1;
    static final int crmh = 2;
    static final int crmi = 3;
    private final String crmj;
    private String crmk;
    private int crml = 0;
    private int crmm = 0;
    private int crmn = 0;
    private String crmo = "";
    private String crmp;

    static int aab(int n, boolean[] blArray) {
        if (n >= 1 && n <= blArray.length && blArray[n - 1]) {
            return n;
        }
        for (int i = 0; i < blArray.length; ++i) {
            if (!blArray[i]) continue;
            return i + 1;
        }
        return 0;
    }

    static int aaa(int n, boolean bl, int n2, boolean bl2, int n3) {
        if (!bl || n < 1 || n > n3) {
            return 0;
        }
        if (n != n2) {
            return 3;
        }
        return bl2 ? 2 : 1;
    }

    static int abm(boolean bl, boolean bl2) {
        return !bl ? 0 : (bl2 ? 1 : 2);
    }

    static boolean aah(boolean bl, boolean bl2, boolean bl3) {
        return bl && (bl2 || bl3);
    }

    static boolean aai(boolean bl, boolean bl2, boolean bl3) {
        return bl || bl2 && bl3;
    }

    static boolean abn(boolean bl, boolean bl2) {
        return bl && !bl2;
    }

    static boolean aaa(int n, boolean[] blArray, int n2, int n3) {
        if (n < 1 || n > blArray.length || !blArray[n - 1]) {
            return false;
        }
        if (n == n2) {
            return true;
        }
        boolean bl = n2 >= 1 && n2 <= blArray.length && blArray[n2 - 1];
        int n4 = bl ? n3 - 1 : n3;
        int n5 = 0;
        for (int i = 0; i < n - 1; ++i) {
            if (!blArray[i] || i + 1 == n2) continue;
            ++n5;
        }
        return n5 < n4;
    }

    static int aaa(String string, int n, String[] stringArray, int[] nArray) {
        if (string != null && string.length() > 0) {
            for (int i = 0; i < stringArray.length; ++i) {
                if (!string.equals(stringArray[i])) continue;
                return i + 1;
            }
            return 0;
        }
        if (n != 0) {
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n) continue;
                return i + 1;
            }
        }
        return 0;
    }

    static int aab(String[] stringArray, int[] nArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i] == null || stringArray[i].length() == 0) {
                return i;
            }
            for (int j = 0; j < i; ++j) {
                if (!stringArray[i].equals(stringArray[j]) && (nArray[i] == 0 || nArray[i] != nArray[j])) continue;
                return i;
            }
        }
        return -1;
    }

    static int acf(int n, int n2, int n3) {
        if (n3 < 1) {
            return n3;
        }
        int n4 = n + n2;
        return n4 < 1 ? 1 : (n4 > n3 ? n3 : n4);
    }

    static boolean apw(int n, int n2) {
        return n2 > 1 && n > 1;
    }

    static boolean apx(int n, int n2) {
        return n2 > 1 && n < n2;
    }

    static int fle(int n) {
        return n;
    }

    static boolean flf(int n) {
        return n == 1 || n == 2 || n == 3;
    }

    static int apy(int n, int n2) {
        return rug.flf(n) && n2 > 0 ? n : 0;
    }

    static int apz(int n, int n2) {
        return rug.flf(n) && n2 > 0 ? n2 : 0;
    }

    static int abg(int n, int n2, int n3, int n4) {
        if (rug.apy(n, n2) != 0) {
            return n;
        }
        if (n3 != 0) {
            return 0;
        }
        return n4 > 0 ? 1 : 0;
    }

    static int abh(int n, int n2, int n3, int n4) {
        if (rug.apy(n, n2) != 0) {
            return n2;
        }
        if (n3 != 0) {
            return n3;
        }
        return n4 > 0 ? n4 : 0;
    }

    static int aqa(int n, int n2) {
        return n == 0 ? n2 : 0;
    }

    static boolean abi(int n, int n2, int n3, int n4) {
        return n2 != 0 && n == n3 && n2 == n4;
    }

    static boolean afu(String string, String string2) {
        return string != null && string2 != null && !string.equals(string2);
    }

    static boolean aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return bl && bl2 && bl3 && bl4 && !bl5;
    }

    static int aaa(boolean[] blArray, int n, int n2) {
        if (n2 >= 0 && n2 < blArray.length && blArray[n2]) {
            return n2;
        }
        return n >= 0 && n < blArray.length && blArray[n] ? n : -1;
    }

    static boolean aar(boolean bl, int n) {
        return bl && n > 1;
    }

    static boolean afv(String string, String string2) {
        if (string == null || string2 == null || string2.length() == 0) {
            return false;
        }
        int n = 0;
        while (n <= string.length()) {
            int n2;
            int n3 = string.indexOf(44, n);
            int n4 = n2 = n3 < 0 ? string.length() : n3;
            if (n2 - n == string2.length() && string.startsWith(string2, n)) {
                return true;
            }
            if (n3 < 0) break;
            n = n3 + 1;
        }
        return false;
    }

    static String aak(String string, String string2, boolean bl) {
        String string3;
        String string4 = string3 = string == null ? "" : string;
        if (string2 == null || string2.length() == 0 || string2.indexOf(44) >= 0 || rug.afv(string3, string2) == bl) {
            return string3;
        }
        if (bl) {
            return string3.length() == 0 ? string2 : string3 + "," + string2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        while (n <= string3.length()) {
            int n2 = string3.indexOf(44, n);
            int n3 = n2 < 0 ? string3.length() : n2;
            String string5 = string3.substring(n, n3);
            if (string5.length() > 0 && !string5.equals(string2)) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(',');
                }
                stringBuilder.append(string5);
            }
            if (n2 < 0) break;
            n = n2 + 1;
        }
        return stringBuilder.toString();
    }

    rug(String string) {
        this.crmj = string;
    }

    int aab(String string, String[] stringArray, int[] nArray) {
        this.cog(string);
        return string == null ? 0 : rug.aaa(this.crmk, this.crml, stringArray, nArray);
    }

    int coe(String string) {
        this.cog(string);
        return string == null ? 0 : rug.apy(this.crmm, this.crmn);
    }

    int cof(String string) {
        this.cog(string);
        return string == null ? 0 : rug.apz(this.crmm, this.crmn);
    }

    void aah(String string, String string2, int n) {
        this.cog(string);
        if (string == null || string2 == null || string2.equals(this.crmk) && n == this.crml && rug.apy(this.crmm, this.crmn) == 0) {
            return;
        }
        this.crmk = string2;
        this.crml = n;
        this.crmm = 0;
        this.crmn = 0;
        this.hkh();
    }

    void aax(String string, int n, int n2) {
        this.cog(string);
        int n3 = rug.apy(n, n2);
        int n4 = rug.apz(n, n2);
        if (string == null || n3 == rug.apy(this.crmm, this.crmn) && n4 == rug.apz(this.crmm, this.crmn)) {
            return;
        }
        this.crmm = n3;
        this.crmn = n4;
        this.hkh();
    }

    boolean afw(String string, String string2) {
        this.cog(string);
        return string == null || !rug.afv(this.crmo, string2);
    }

    void aal(String string, String string2, boolean bl) {
        this.cog(string);
        if (string == null) {
            return;
        }
        String string3 = rug.aak(this.crmo, string2, !bl);
        if (string3.equals(this.crmo)) {
            return;
        }
        this.crmo = string3;
        this.hkh();
    }

    private void hkh() {
        try {
            nie.aaa(this, SFPersistentStore$Direction.OUTPUT, this.crmj, "GuiPersistence", SFDarkfallConfig.bpim);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFGuideSelection", "saving the guide selection failed - it holds for this session only: " + String.valueOf(runtimeException));
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        this.crml = sFPersistence.persist("SelectedGuide", this.crml);
        this.crmk = sFPersistence.persist("SelectedGuideId", this.crmk);
        this.crmm = sFPersistence.persist("MainKind", this.crmm);
        this.crmn = sFPersistence.persist("MainId", this.crmn);
        this.crmo = sFPersistence.persist("UntrackedGuides", this.crmo);
        if (this.crmo == null) {
            this.crmo = "";
        }
        return sFPersistence.isReading();
    }

    private void cog(String string) {
        if (string == null || string.equals(this.crmp)) {
            return;
        }
        this.crmp = string;
        this.crmk = null;
        this.crml = 0;
        this.crmm = 0;
        this.crmn = 0;
        this.crmo = "";
        try {
            nie.aaa(this, SFPersistentStore$Direction.INPUT, this.crmj, "GuiPersistence", SFDarkfallConfig.bpim);
        }
        catch (RuntimeException runtimeException) {
            this.crmk = null;
            this.crml = 0;
            this.crmm = 0;
            this.crmn = 0;
            this.crmo = "";
            nhv.aav(5, "SFGuideSelection", "reading the guide selection failed - the default holds: " + String.valueOf(runtimeException));
        }
    }
}

