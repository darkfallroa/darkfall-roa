// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bhh
extends bhg {
    public static final int jlv = 0;
    public static final int jlw = 100;
    public static final int jlx = 80;
    public static final int jly = 0;
    public static final int jlz = 100;
    public static final int jma = 80;
    public static final int jmb = 6000;
    public static final int jmc = 32000;
    public static final int jmd = 24000;
    public static final boolean jme = true;
    public static final boolean jmf = true;
    public static final boolean cmkj = false;
    public static final int cmkk = 0;
    public static final int cmkl = 100;
    public static final int cmkm = 50;
    private boolean eok = true;
    private int jmg = 80;
    private int jmh = 80;
    private int jmi = 24000;
    private String jmj = "";
    private boolean cmkn = false;
    private int cmko = 50;
    private boolean jmk = false;

    @Override
    public void aaa(bhb bhb2) {
        String string;
        boolean bl = !this.jmk;
        boolean bl2 = bhb2.drb().sse();
        if (bl || bl2 != this.eok) {
            this.eok = bl2;
            aku.bgw().aea(this.eok);
        }
        int n = bhb2.drc().sti();
        if (bl || n != this.jmg) {
            this.jmg = bhh.aad(n, 0, 100);
            aku.bgw().aie(this.jmg);
        }
        int n2 = bhb2.drd().sti();
        if (bl || n2 != this.jmh) {
            this.jmh = bhh.aad(n2, 0, 100);
            aku.bgw().aif(this.jmh);
        }
        int n3 = bhb2.dre().sti();
        if (bl || n3 != this.jmi) {
            this.jmi = bhh.aad(n3, 6000, 32000);
            aku.bgw().setBitrate(this.jmi);
        }
        if ((string = bhb2.drg().suf()) == null) {
            string = "";
        }
        if (bl || !string.equals(this.jmj)) {
            this.jmj = string;
            aku.bgw().adm(this.jmj);
        }
        boolean bl3 = bhb2.wpb().sse();
        int n4 = bhb2.wpc().sti();
        if (bl || bl3 != this.cmkn || n4 != this.cmko) {
            this.cmkn = bl3;
            this.cmko = bhh.aad(n4, 0, 100);
            aku.bgw().setVoiceActivation(this.cmkn, this.cmko);
        }
        this.jmk = true;
    }

    public boolean bhc() {
        return this.eok;
    }

    public int drq() {
        return this.jmg;
    }

    public int drr() {
        return this.jmi;
    }

    public String bhe() {
        return this.jmj;
    }

    private static int aad(int n, int n2, int n3) {
        return n < n2 ? n2 : (n > n3 ? n3 : n);
    }
}

