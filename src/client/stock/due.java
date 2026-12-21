// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

public class due {
    private int zhb = 0;
    private String[] zhc = new String[10];
    private Map fwf = ner.rzt();
    private Map zhd = ner.rzt();

    public due() {
        for (int i = 0; i < 10; ++i) {
            this.aaq(i, "Category " + (i + 1));
        }
    }

    public void aab(ftz ftz2) {
        this.aaa(ftz2.zhb, ftz2.zhc, ftz2.aifm, ftz2.aifn);
    }

    private void aaa(int n, String[] stringArray, duf[] dufArray, duh[] duhArray) {
        int n2;
        this.zhb = n;
        for (n2 = 0; n2 < 10; ++n2) {
            this.zhc[n2] = stringArray != null && n2 < stringArray.length && stringArray[n2] != null ? stringArray[n2] : "";
        }
        this.fwf.clear();
        if (dufArray != null) {
            for (n2 = 0; n2 < dufArray.length; ++n2) {
                this.aad(dufArray[n2]);
            }
        }
        this.zhd.clear();
        if (duhArray != null) {
            for (n2 = 0; n2 < duhArray.length; ++n2) {
                this.aao(duhArray[n2].zhl, duhArray[n2].zhm);
            }
        }
    }

    public void aad(mcf mcf2) {
        this.aaa(mcf2.zhb, mcf2.zhc, mcf2.aifm, mcf2.aifn);
    }

    public void aae(mcf mcf2) {
        mcf2.zhc = this.jof();
        mcf2.aifn = this.jog();
        mcf2.aifm = this.joh();
        mcf2.zhb = this.zhb;
    }

    public boolean cdu(int n) {
        if (this.fwf.isEmpty()) {
            return false;
        }
        for (duf duf2 : this.fwf.values()) {
            if (duf2.jok().zhi != n || duf2.jol() <= 0) continue;
            return true;
        }
        return false;
    }

    public boolean joe() {
        if (this.fwf.isEmpty()) {
            return false;
        }
        for (duf duf2 : this.fwf.values()) {
            if (duf2.jol() <= 0) continue;
            return true;
        }
        return false;
    }

    public String[] jof() {
        String[] stringArray = new String[this.zhc.length];
        System.arraycopy(this.zhc, 0, stringArray, 0, this.zhc.length);
        return stringArray;
    }

    public String cdv(int n) {
        if (n < 0 || n >= 10) {
            assert (false);
            return "";
        }
        if (this.zhc[n] == null) {
            return "";
        }
        return this.zhc[n];
    }

    public boolean aaq(int n, String string) {
        if (n < 0 || n >= 10) {
            assert (false);
            return false;
        }
        if (string == null) {
            string = "";
        }
        if (string.length() > 50) {
            string = string.substring(0, 50);
        }
        if (this.cdv(n).equals(string)) {
            return false;
        }
        this.zhc[n] = string;
        return true;
    }

    public duh[] jog() {
        return this.zhd.values().toArray(new duh[this.zhd.size()]);
    }

    public int arw(String string) {
        if (string == null) {
            assert (false);
            return 0;
        }
        if (SFGamelogicInfo.sby().brf(string) == null) {
            assert (false);
            return 0;
        }
        duh duh2 = (duh)this.zhd.get(string);
        if (duh2 == null) {
            return 0;
        }
        return duh2.zhm;
    }

    public boolean aao(String string, int n) {
        duh duh2;
        if (string == null) {
            assert (false);
            return false;
        }
        if (SFGamelogicInfo.sby().brf(string) == null) {
            assert (false);
            return false;
        }
        if (n != 0) {
            if (n < 0) {
                n = 0;
            }
            if (n > 100000000) {
                n = 100000000;
            }
        }
        if ((duh2 = (duh)this.zhd.get(string)) == null ? n == 0 : n == duh2.zhm) {
            return false;
        }
        if (n == 0) {
            this.zhd.remove(string);
        } else {
            this.zhd.put(string, new duh(string, n));
        }
        return true;
    }

    public duf[] joh() {
        duf[] dufArray = new duf[this.fwf.size()];
        int n = 0;
        for (duf duf2 : this.fwf.values()) {
            dufArray[n++] = duf2.joj();
        }
        return dufArray;
    }

    public duf aab(dug dug2) {
        if (dug2 == null) {
            assert (false);
            return null;
        }
        if (!dug2.isValid()) {
            assert (false);
            return null;
        }
        duf duf2 = (duf)this.fwf.get(dug2);
        return duf2;
    }

    public boolean aad(duf duf2) {
        if (duf2 == null) {
            assert (false);
            return false;
        }
        if (!duf2.jok().isValid()) {
            assert (false);
            return false;
        }
        if (this.fwf.containsKey(duf2.jok())) {
            return false;
        }
        this.fwf.put(duf2.jok(), duf2);
        return true;
    }

    public boolean aac(dug dug2) {
        if (dug2 == null) {
            assert (false);
            return false;
        }
        if (!dug2.isValid()) {
            assert (false);
            return false;
        }
        return this.fwf.remove(dug2) != null;
    }

    public boolean aaa(dug dug2, int n, int n2) {
        duf duf2 = this.aab(dug2);
        if (duf2 == null) {
            return false;
        }
        duf2.cdy(n2);
        duf2.akx(n);
        return true;
    }

    public int joi() {
        return this.zhb;
    }

    public void cdw(int n) {
        this.zhb = n;
    }

    public void cdx(int n) {
        this.zhb += n;
    }
}

