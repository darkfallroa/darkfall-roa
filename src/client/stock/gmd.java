// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gmd
extends gmg
implements ekp {
    private int nhn = -1;
    private String[] ajjn = new String[0];
    private String gct = "";
    private int aamw = 0;
    public int[] ajjo;
    public int[] ajjp;
    public String[] ajjq;
    public nit[] ajjr;
    public int ajjs;
    public int[] ajjt = null;
    public int[] ajju = null;

    gmd() {
        super(10265);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public String[] lky() {
        return this.ajjn;
    }

    public void abl(String[] stringArray) {
        this.ajjn = stringArray;
    }

    public int kec() {
        return this.aamw;
    }

    public void cga(int n) {
        this.aamw = n;
    }

    public String fge() {
        return this.gct;
    }

    public void alg(String string) {
        this.gct = string;
    }

    public boolean lkz() {
        if (this.ajjo == null) {
            return false;
        }
        if (this.ajjo.length == 0) {
            return false;
        }
        if (this.ajjp == null) {
            return false;
        }
        return this.ajjq != null;
    }
}

