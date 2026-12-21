// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class koq
extends kpb {
    final koy azkz;
    public final ndk azla;
    public final String azlb;
    private final lfp azlc;
    private final lfp azld;
    private final lfp azle;
    private final lfp azlf;
    private final int azlg;
    boolean Initialized;
    kdw azlh;
    kuw azli;
    kuw azlj;
    private final ndk azlk = new kor(this);
    private final ndk azll = new kos(this);
    private final ndk azlm = new kot(this);
    private final ndk azln = new kou(this);
    private final ndn azlo = new kov(this);
    private final ndn azlp = new kow(this);
    final ndk azlq = new kox(this);

    public koq(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, koy koy2, boolean bl, boolean bl2, boolean bl3, boolean bl4, ndk ndk2, String string2) {
        super(kbr2, string, sFPoint, sFSize, koy2.azme);
        this.azkz = koy2;
        this.azla = ndk2;
        this.azlb = string2;
        if (!bl4) {
            this.azlc = null;
        } else {
            this.azlc = new lfp(this.axfv, null, SFPoint.ZERO, this.azkz.azmn, SFControlButton$Mode.Click, this.azkz.azmf, this.azkz.azmm.fjh());
            this.azlc.pti().aaa(true, this.azlk);
            this.aal(this.azlc);
        }
        if (!bl) {
            this.azle = null;
        } else {
            this.azle = new lfp(this.axfv, null, SFPoint.ZERO, this.azkz.azmh, SFControlButton$Mode.Click, this.azkz.azmf, this.azkz.azmg.fjh());
            this.azle.pti().aaa(true, this.azll);
            this.aal(this.azle);
        }
        if (!bl2) {
            this.azlf = null;
        } else {
            this.azlf = new lfp(this.axfv, null, SFPoint.ZERO, this.azkz.azmj, SFControlButton$Mode.Click, this.azkz.azmf, this.azkz.azmi.fjh());
            this.azlf.pti().aaa(true, this.azln);
            this.aal(this.azlf);
        }
        if (!bl3) {
            this.azld = null;
        } else {
            this.azld = new lfp(this.axfv, null, SFPoint.ZERO, this.azkz.azml, SFControlButton$Mode.Click, this.azkz.azmf, this.azkz.azmk.fjh());
            this.azld.pti().aaa(true, this.azlm);
            this.aal(this.azld);
        }
        this.azlg = this.oxp().size();
    }

    public final int pkr() {
        return this.azkz.azme.aznh.Y + this.pkw() + this.azkz.azme.azni.Y;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.mag();
        this.map();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.azlh != null) {
            this.pkv();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mag();
    }

    @Override
    protected koc pks() {
        int n = this.aaa(this.azlg - 1, SFDirection1D.FORWARD);
        return n == -1 ? null : (koc)this.oxp().get(n);
    }

    protected boolean pkt() {
        return false;
    }

    protected boolean mbt() {
        return true;
    }

    protected boolean mbs() {
        return false;
    }

    protected void mbq() {
    }

    protected void pku() {
    }

    protected void mbr() {
    }

    private void mag() {
        int n = this.azkz.azme.aznh.X;
        int n2 = this.ovu() - (this.pkw() + this.azkz.azme.aznh.Y);
        if (this.azlc != null) {
            this.azlc.ahl(n, n2);
            n += this.azlc.ovt() + this.azkz.azme.azni.X;
        }
        n = this.ovt() - this.azkz.azme.aznh.X;
        if (this.azld != null) {
            this.azld.ahl(n -= this.azkz.azml.W, n2);
            n -= this.azkz.azme.azni.X;
        }
        if (this.azlf != null) {
            this.azlf.ahl(n -= this.azkz.azmj.W, n2);
            n -= this.azkz.azme.azni.X;
        }
        if (this.azle != null) {
            this.azle.ahl(n -= this.azkz.azmh.W, n2);
            n -= this.azkz.azme.azni.X;
        }
    }

    private void map() {
        boolean bl;
        boolean bl2 = this.mbt();
        boolean bl3 = bl = bl2 && this.mbs();
        if (this.azlc != null) {
            this.azlc.bga(!bl2 || this.pkt());
        }
        if (this.azle != null) {
            this.azle.bga(!bl2 || bl);
        }
        if (this.azld != null) {
            this.azld.bga(!bl2 || bl);
        }
        if (this.azlf != null) {
            nlg nlg2 = !bl2 || !bl ? this.azkz.azmi : this.azkz.azmo;
            this.azlf.setText(nlg2.fjh());
        }
    }

    void close() {
        if (this.azla != null) {
            this.azla.observeEvent();
        }
    }

    private void pkv() {
        assert (this.Initialized);
        assert (this.azlh != null);
        this.axfv.aav(this.azlh);
        assert (this.azlh == null);
    }

    private int pkw() {
        int n = 0;
        if (this.azle != null && this.azkz.azmh.H > n) {
            n = this.azkz.azmh.H;
        }
        if (this.azlf != null && this.azkz.azmj.H > n) {
            n = this.azkz.azmj.H;
        }
        if (this.azld != null && this.azkz.azml.H > n) {
            n = this.azkz.azml.H;
        }
        if (this.azlc != null && this.azkz.azmn.H > n) {
            n = this.azkz.azmn.H;
        }
        return n;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.azlo, 13, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.azlp, 27, SFKeyModifier.SetOfNone);
    }
}

