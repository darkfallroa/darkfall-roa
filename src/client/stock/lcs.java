// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class lcs
extends koc {
    protected final ndn bbjs = new lct(this);
    private final ndn bbjt = new lcu(this);
    private final ndk bbju = new lcv(this);
    private final ndk bbjv = new lcw(this);
    protected final ndn bbjw = new lcx(this);
    boolean Initialized;
    private SFComponent bbjx;
    private boolean bbjy;
    private kdu bbit;

    public lcs(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kod kod2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, kod2);
        this.bbit = kdu2;
    }

    public final void pts() {
        assert (!this.ptv());
        this.bbjx = this.pua();
        this.axfv.aaa("Dropbox", this.bbjx);
        this.bgp(true);
    }

    public final void ptt() {
        assert (this.ptv());
        this.pty();
        this.pue();
    }

    public final void ptu() {
        assert (this.ptv());
        this.ptz();
        this.pue();
    }

    public final boolean ptv() {
        return this.bbjx != null;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.ptv()) {
            this.pue();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.puc();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.pud();
    }

    @Override
    public void mgl() {
        super.mgl();
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.bbit != null) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(this.bbit);
            this.axfv.aaa(null, linkedList);
        }
    }

    protected void ptw() {
        this.ptu();
    }

    protected void ptx() {
        this.ptt();
    }

    protected abstract void pty();

    protected abstract void ptz();

    protected abstract SFComponent pua();

    protected void bgp(boolean bl) {
        this.bgq(bl);
        if (bl) {
            this.bbjx.owt();
        } else {
            this.bbjx = null;
        }
    }

    protected boolean pub() {
        return true;
    }

    private void puc() {
        if (this.ovz()) {
            if (!this.ptv()) {
                this.pts();
                this.bbjy = true;
            }
        } else if (this.bbjx == null || !this.bbjx.abl(this.bbjx.ovk())) {
            this.ptu();
        }
    }

    private void pud() {
        if (this.ovz()) {
            if (this.bbjy) {
                this.bbjy = false;
            } else if (this.ptv()) {
                this.ptt();
            }
        } else if (this.bbjx != null && this.bbjx.abl(this.bbjx.ovk())) {
            if (this.pub()) {
                this.ptt();
            }
        } else if (this.ptv() && this.pub()) {
            this.ptt();
        }
    }

    private void pue() {
        assert (this.bbjx != null);
        this.axfv.aav(this.bbjx);
        assert (this.bbjx == null);
        if (this.axfv.pad() && this.bbjy) {
            this.oxc();
        }
    }

    private void bgq(boolean bl) {
        this.bbjx.oux().aaa(bl, this.bbju);
        this.bbjx.aaa(bl, this.bbjs, 27, SFKeyModifier.SetOfNone);
        this.bbjx.aaa(bl, this.bbjt, 13, SFKeyModifier.SetOfNone);
        this.axfv.oyw().aaa(bl, this.bbjv);
    }

    void puf() {
        if (this.axfv.pad()) {
            this.puc();
        } else {
            this.pud();
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

