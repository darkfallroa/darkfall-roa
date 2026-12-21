// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qwe {
    public static final nhw cjke = hhq.akxy;
    private final njj cjkf;
    private final nfo cjkg = new nfo();
    private SFGuiManagerDarkfall auqq;
    private boolean cjkh = false;
    private int cjiz = -1;
    private int drk = 0;
    private int cjjc = 0;
    private float cjja = 0.0f;
    private float cjjb = 1.0f;
    private final ndf cjki = new qwf(this);

    public qwe(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.auqq = sFGuiManagerDarkfall;
        this.cjkf = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public nfo vtd() {
        return this.cjkg;
    }

    public boolean vte() {
        return this.cjkh;
    }

    void aaa(qvp qvp2) {
        this.cjiz = qvp2.cjiz;
        this.drk = qvp2.drk;
        this.cjjc = qvp2.cjjc;
        this.cjja = qvp2.cjja;
        this.cjjb = qvp2.cjjb;
        if (this.cjiz == 8 || this.cjiz == 9) {
            this.cjkh = false;
            this.mff();
        } else {
            this.cjkh = true;
            this.mfe();
        }
        this.cjkg.say();
    }

    public String vtf() {
        switch (this.cjiz) {
            case 0: {
                return "Clear the Grove";
            }
            case 1: {
                return "Opponent Found!";
            }
            case 2: {
                return "PvP - Fight!";
            }
            case 3: 
            case 4: {
                return "The Grove Closes In";
            }
            case 6: {
                return "Cleared!";
            }
            case 7: {
                return "Arena Complete";
            }
            case 5: {
                return "Team Eliminated";
            }
        }
        return "";
    }

    public String vtg() {
        if (this.cjjc <= 0) {
            return "";
        }
        int n = Math.min(this.drk, this.cjjc);
        return "Enemies: " + n + " / " + this.cjjc + "   " + this.aly(n, this.cjjc);
    }

    public String vth() {
        if (this.cjja <= 0.0f) {
            return "";
        }
        int n = (int)this.cjja;
        int n2 = n / 60;
        int n3 = n % 60;
        String string = n2 + ":" + (n3 < 10 ? "0" + n3 : "" + n3);
        if (this.cjiz == 3 || this.cjiz == 4) {
            return "Zone closes: " + string;
        }
        return "PvP in: " + string;
    }

    private String aly(int n, int n2) {
        int n3;
        int n4 = 10;
        int n5 = n3 = n2 > 0 ? (int)Math.round((double)n * (double)n4 / (double)n2) : 0;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > n4) {
            n3 = n4;
        }
        StringBuilder stringBuilder = new StringBuilder("[");
        for (int i = 0; i < n4; ++i) {
            stringBuilder.append(i < n3 ? (char)'|' : '.');
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private void mfe() {
        if (this.auqq == null || this.auqq.mkz() == null) {
            return;
        }
        if (this.auqq.mkz().cjjr == null) {
            return;
        }
        if (!this.auqq.mkz().cjjr.mfc()) {
            this.auqq.mkz().cjjr.mfe();
        }
    }

    private void mff() {
        if (this.auqq == null || this.auqq.mkz() == null) {
            return;
        }
        if (this.auqq.mkz().cjjr == null) {
            return;
        }
        if (this.auqq.mkz().cjjr.mfc()) {
            this.auqq.mkz().cjjr.mff();
        }
    }

    private void bal(boolean bl) {
        this.cjkf.btpz.aab(bl, qvp.class, this.cjki);
    }
}

