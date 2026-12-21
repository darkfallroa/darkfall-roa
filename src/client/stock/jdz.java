// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jdz
extends kay {
    private final nkm atlj;
    private final ndk atlk = new jea(this);
    private nkh[] aoyc = null;
    private int atll = -1;
    private double atlm = 20.0;
    private boolean aits;
    private boolean Initialized;
    private int aoyf = 0;
    private kvo aoyh;
    private double pdk;
    double jjk;

    public jdz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, boolean bl) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, 20.0f, bl);
    }

    public jdz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, float f, boolean bl) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, f, null, bl);
    }

    public jdz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, float f, nkh nkh2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        if (f > 0.0f) {
            this.atlm = f;
        }
        this.aits = bl;
        this.atlj = new nkm(sFGuiDarkfall.axkj);
        if (nkh2 == null) {
            nkh2 = new nkh(512, 64, "gui/loader.dds");
        }
        int n = nkh2.btxx.W / sFSize.W;
        int n2 = nkh2.btxx.H / sFSize.H;
        int n3 = n * n2;
        this.aoyc = new nkh[n3];
        int n4 = 0;
        for (int i = 0; i < n2; ++i) {
            for (int j = 0; j < n; ++j) {
                this.aoyc[n4] = new nkh(j * sFSize.W, i * sFSize.H, sFSize.W, sFSize.H, nkh2.btxv);
                ++n4;
            }
        }
        this.aoyh = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), nkh.btxu);
        this.aal(this.aoyh);
        this.aaa(this.aoyh);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        super.cne();
        this.atlj.skk();
        this.bdb(false);
        this.Initialized = false;
    }

    public void aac(ndk ndk2) {
        this.atlj.skj();
        this.bew(false);
        ndk2.observeEvent();
    }

    public void agx(int n, int n2) {
        this.atll = n2;
        this.aoyf = n;
        this.aaa(this.aoyh);
        this.atlj.skj();
        this.bew(false);
    }

    public void bmb() {
        this.atlj.skj();
        this.bew(false);
    }

    public void aad(ndk ndk2) {
        this.atlj.skk();
        this.bew(true);
        ndk2.observeEvent();
    }

    public void stop() {
        this.atlj.skk();
        this.bew(true);
    }

    public void stopAndReset() {
        this.atlj.skk();
        this.aoyf = 0;
        this.aaa(this.aoyh);
        this.bew(true);
    }

    public void ntq() {
        this.atlj.skk();
        this.aoyf = 0;
    }

    public void ahe(double d) {
        this.pdk = d;
        this.atlm = (double)this.aoyc.length / d;
    }

    public void setStartTime(double d) {
        this.jjk = d;
        if (this.jjk > 0.0) {
            this.bew(false);
        } else {
            this.aoyf = 0;
            this.aaa(this.aoyh);
            this.bew(true);
        }
    }

    public void acq(SFGameTime sFGameTime) {
        int n = (int)((sFGameTime.TotalTime - this.jjk) * ((double)this.aoyc.length / this.pdk)) - 1;
        n = nhd.aad(n, 0, this.aoyc.length - 1);
        if (this.aoyh == null) {
            this.aoyh = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), this.aoyc[n]);
            this.aal(this.aoyh);
        } else {
            this.aoyh.aag(this.aoyc[n]);
        }
        if (n == this.aoyc.length - 1) {
            this.jjk = 0.0;
            this.bew(true);
        }
    }

    void ntr() {
        double d = this.atlj.skn() * this.atlm;
        boolean bl = false;
        if (d >= 1.0) {
            this.atlj.skl();
            d = 1.0;
            bl = true;
        }
        if (bl) {
            this.mqq();
        }
    }

    private void aaa(kvo kvo2) {
        int n;
        if ((n = this.aoyf++ % this.aoyc.length) == this.aoyc.length - 1 && !this.aits) {
            this.stop();
        }
        if (kvo2 == null) {
            kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), this.aoyc[n]);
            this.aal(kvo2);
        } else {
            kvo2.aag(this.aoyc[n]);
        }
        if (this.atll >= 0 && n == this.atll) {
            this.ntq();
        }
    }

    private void mqq() {
        this.aaa(this.aoyh);
    }

    private void bdb(boolean bl) {
        this.atlj.skh().aaa(bl, this.atlk);
    }

    public void abe(SFColorRGBA sFColorRGBA) {
        if (this.aoyh != null) {
            this.aoyh.abw(sFColorRGBA);
        }
    }
}

