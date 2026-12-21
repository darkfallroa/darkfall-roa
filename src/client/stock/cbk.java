// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

public class cbk {
    private nlg occ;
    private String[] ocd = new String[0];
    private nlg[] oce = new nlg[0];

    public cbk() {
    }

    public cbk(nlg nlg2, String[] stringArray, nlg[] nlgArray) {
        this.occ = nlg2;
        this.ocd = stringArray;
        this.oce = nlgArray;
    }

    public cbk(nlg nlg2) {
        this.occ = nlg2;
    }

    public cbk(String string) {
        this.occ = new nmc(string);
    }

    public Map fjg() {
        HashMap<String, nlg> hashMap = new HashMap<String, nlg>();
        for (int i = 0; i < this.ocd.length; ++i) {
            hashMap.put(this.ocd[i], this.oce[i]);
        }
        return hashMap;
    }

    public String fjh() {
        return cba.aaa(this);
    }

    public boolean fji() {
        return this.ocd.length > 0;
    }

    public boolean fjj() {
        if (this.occ == null) {
            return true;
        }
        return this.occ.fjh() == null || this.occ.fjh().trim().isEmpty();
    }

    public nlg fjk() {
        return this.occ;
    }

    public void aad(nlg nlg2) {
        this.occ = nlg2;
    }

    public String[] fjl() {
        return this.ocd;
    }

    public void aak(String[] stringArray) {
        this.ocd = stringArray;
    }

    public nlg[] fjm() {
        return this.oce;
    }

    public void aab(nlg[] nlgArray) {
        this.oce = nlgArray;
    }
}

