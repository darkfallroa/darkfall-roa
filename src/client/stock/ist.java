// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ist
extends kay {
    public static final nkh arxa = new nkh(452, 123, "gui/vendor/vendor_background_category.dds");
    private final int arxb;
    private final int arxc = 4;
    private final int arxd = 0;
    private final int arxe;
    private final isz arxf;
    private final kvo arxg;
    private final boolean arxh;
    private ldl arxi;
    private final SFGuiDarkfall arxj;
    private int arxk;
    private int arxl;
    private ArrayList arxm;
    private final ndk arxn;
    private final ndk arxo;
    private final ndk arxp;
    private final ndk arxq;
    private final ndk arxr;

    public ist(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, boolean bl, isz isz2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.arxb = ita.arxx.btxx.H;
        this.arxc = 4;
        this.arxd = 0;
        this.arxe = this.arxb + 4 + 0;
        this.arxk = -1;
        this.arxl = 0;
        this.arxm = ner.rzj();
        this.arxn = new isu(this);
        this.arxo = new isv(this);
        this.arxp = new isw(this);
        this.arxq = new isx(this);
        this.arxr = new isy(this);
        this.arxj = sFGuiDarkfall;
        this.arxh = bl;
        this.arxf = isz2;
        this.arxg = new kvo((kbr)this.arxj, "Background", SFPoint.ZERO, ist.arxa.btxx, arxa);
        this.aal(this.arxg);
        this.arxi = new ldl(this.arxj, null, SFPoint.ZERO, SFSize.btwg, this.arxj.awzw, SFDimension.VERTICAL, this.arxn, this.arxo, this.arxr, this.arxq, this.arxp);
        int n = this.arxj.awzw.bbnh.btyc.aaf(SFDimension.HORIZONTAL);
        this.arxi.aaj(sFSize.W - n, 0, n, sFSize.H);
        this.aal(this.arxi);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.arxi.aaj(this.ovt() - this.arxi.ovt(), 0, this.arxi.ovt(), this.ovu());
        this.czp(this.arxl);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.nlh();
    }

    void mwc() {
        this.czp(this.arxl - this.arxe);
    }

    void mwd() {
        this.czp(this.arxl + this.arxe);
    }

    void mwe() {
        this.czp(this.arxl - this.arxe * 5);
    }

    void mwf() {
        this.czp(this.arxl + this.arxe * 5);
    }

    void mwg() {
        this.czp(this.arxi.pup());
    }

    @Override
    public boolean cww(int n) {
        if (super.cww(n)) {
            return true;
        }
        this.czp(this.arxl + this.arxe * -n);
        return true;
    }

    int nle() {
        if (this.arxh) {
            return this.arxm.size();
        }
        int n = 0;
        for (int i = 0; i < this.arxm.size(); ++i) {
            if (((ita)this.arxm.get(i)).ovr()) continue;
            ++n;
        }
        return n;
    }

    void czp(int n) {
        int n2;
        int n3 = this.nle() * this.arxe;
        if (n > n3 - (n2 = this.ovu())) {
            n = n3 - n2;
        }
        if (n < 0) {
            n = 0;
        }
        this.arxl = n;
        this.nlh();
    }

    void czq(int n) {
        if (n >= this.arxm.size()) {
            n = -1;
        } else if (n < 0) {
            n = -1;
        }
        if (n == this.arxk) {
            return;
        }
        for (int i = 0; i < this.arxm.size(); ++i) {
            ((ita)this.arxm.get(i)).bcs(n == i);
        }
        this.arxk = n;
        this.arxf.cyx(n);
    }

    public int nlf() {
        return this.arxk;
    }

    void aaa(ita ita2) {
        this.czq(this.arxm.indexOf(ita2));
    }

    void aab(ita ita2) {
        int n = this.arxm.indexOf(ita2);
        if (n < 0) {
            return;
        }
        this.arxf.aav(n, ita2.getLabel());
    }

    public int nlg() {
        return this.arxm.size();
    }

    public void czr(int n) {
        if (n > this.arxm.size()) {
            for (int i = this.arxm.size(); i < n; ++i) {
                ita ita2 = new ita(this.arxj, "Button " + i, SFPoint.ZERO, SFSize.btwg, this, this.arxh);
                this.aal(ita2);
                this.arxm.add(ita2);
            }
        } else if (n < this.arxm.size()) {
            while (n < this.arxm.size()) {
                ((ita)this.arxm.get(n)).ous();
                this.arxm.remove(n);
            }
            if (this.arxk >= n) {
                this.arxk = n - 1;
            }
        }
        this.czq(this.arxk);
        this.czp(this.arxl);
    }

    public void abc(int n, boolean bl) {
        ((ita)this.arxm.get(n)).bew(!bl);
        this.nlh();
    }

    public void aaw(int n, String string) {
        ((ita)this.arxm.get(n)).bbl(string);
    }

    public String czs(int n) {
        return ((ita)this.arxm.get(n)).getLabel();
    }

    private void nlh() {
        int n = 4;
        for (int i = 0; i < this.arxm.size(); ++i) {
            int n2 = n;
            int n3 = 5;
            int n4 = ita.arxx.btxx.W;
            int n5 = this.arxb;
            ((ita)this.arxm.get(i)).aaj(n3, n2 -= this.arxl, n4, n5);
            if (((ita)this.arxm.get(i)).ovr()) continue;
            n += this.arxe;
        }
        this.arxi.aip(n, this.arxl);
    }
}

