// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iwl
extends kay {
    private final iwk[] asko;
    final ldl askp;
    private final iln askq;
    int arxl;
    private iwk askr;
    public final SFGuiDarkfall asks;
    public static final int askt = 5;
    public static final int asku = 0;
    public static final int askv = 64;
    public static final int askw = 407;
    public static final int askx = 69;
    private final ndk asky = new iwm(this);
    private final ndk askz = new iwn(this);
    private final ndk asla = new iwo(this);
    private final ndk aslb = new iwp(this);
    private final ndk aslc = new iwq(this);

    public iwl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, iln iln2) {
        super(kbr2, string, sFPoint, sFSize);
        this.asks = (SFGuiDarkfall)kbr2;
        this.askq = iln2;
        this.asko = new iwk[this.askq.aquz.length];
        for (int i = 0; i < this.askq.aquz.length; ++i) {
            this.asko[i] = new iwk(kbr2, "Skill " + i, SFPoint.ZERO, SFSize.btwg, this.askq.aquz[i], this);
            this.aal(this.asko[i]);
        }
        this.askp = new ldl(kbr2, "Scrollbar", SFPoint.ZERO, SFSize.btwg, this.asks.awzw, SFDimension.VERTICAL, this.asky, this.askz, this.aslc, this.aslb, this.asla);
        this.aal(this.askp);
    }

    void czp(int n) {
        if (n > this.noi() - this.ovu()) {
            n = this.noi() - this.ovu();
        }
        if (n < 0) {
            n = 0;
        }
        this.arxl = n;
        this.askp.aip(this.noi(), this.arxl);
        this.nbx();
    }

    private int noi() {
        return this.askq.aquz.length * 69;
    }

    private void nbx() {
        int n = this.asks.awzw.bbni.btyc.W;
        this.askp.aaj(this.ovt() - n, 0, n, this.ovu());
        int n2 = 0;
        int n3 = (this.ovt() - 407) / 2;
        for (int i = 0; i < this.asko.length; ++i) {
            this.asko[i].aaj(n3, (n2 += 5) - this.arxl, 407, 64);
            n2 += 64;
            n2 += 0;
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.czp(0);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.czp(this.arxl);
    }

    void aaa(iwk iwk2) {
        if (iwk2.ahe()) {
            return;
        }
        if (this.askr != null) {
            this.askr.aap(false);
        }
        this.askr = iwk2;
        this.askr.aap(true);
        this.askq.aaa(this.askr.aski);
    }
}

