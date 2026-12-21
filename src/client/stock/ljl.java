// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.hid.gui.util.SFGUIHitTestResult;

public class ljl
extends ljh {
    private float bchl = 0.0f;
    private float bchm = 0.0f;
    private float bchn = 0.0f;
    private float bcho = 0.0f;
    private List abnr;

    @Override
    public final float atz(float f) {
        if (this.qbt() == null) {
            return f + this.bchl;
        }
        return this.qbt().atz(f + this.bchl + this.getX());
    }

    @Override
    public final float aua(float f) {
        if (this.qbt() == null) {
            return f + this.bchm;
        }
        return this.qbt().aua(f + this.bchm + this.getY());
    }

    public final float qca() {
        return this.qan() - this.bchl - this.bchn;
    }

    public final float qcb() {
        return this.qao() - this.bchm - this.bcho;
    }

    public final float qcc() {
        return this.bchl;
    }

    public final float qcd() {
        return this.bchm;
    }

    public final float qce() {
        return this.bchn;
    }

    public final float qcf() {
        return this.bcho;
    }

    public final void aaf(float f, float f2, float f3, float f4) {
        if (nfu.aav(f, this.bchl, ljc.bcfp) && nfu.aav(f3, this.bchn, ljc.bcfp) && nfu.aav(f2, this.bchm, ljc.bcfp) && nfu.aav(f4, this.bcho, ljc.bcfp)) {
            return;
        }
        this.bchl = f;
        this.bchm = f2;
        this.bchn = f3;
        this.bcho = f4;
        this.qcg();
    }

    @Override
    public SFGUIHitTestResult abl(float f, float f2) {
        if (f >= 0.0f && f < this.qca() && f2 > 0.0f && f2 < this.qcb()) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        if (f >= -this.bchl && f < this.qca() + this.bchn && f2 >= -this.bchm && f2 < this.qcb() + this.bcho) {
            return SFGUIHitTestResult.HT_NONCLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    public final void aac(ljh ljh2) {
        if (this.abnr == null) {
            this.abnr = ner.rzj();
        }
        if (ljh2.qbt() == this) {
            return;
        }
        if (ljh2.qbt() != null) {
            ljh2.qbt().aad(ljh2);
        }
        this.abnr.add(ljh2);
        ljh2.aaa(this, this.abnr.size() - 1);
    }

    public final void aad(ljh ljh2) {
        this.djt(this.aae(ljh2));
    }

    public final int aae(ljh ljh2) {
        if (this.abnr == null) {
            return -1;
        }
        return this.abnr.indexOf(ljh2);
    }

    public final void djt(int n) {
        if (this.abnr == null || n < 0 || n >= this.abnr.size()) {
            nhv.aav(5, "SFGUIComponentParent", "removeChild(): Index " + n + " out of range");
            assert (false);
            return;
        }
        ljh ljh2 = (ljh)this.abnr.remove(n);
        ljh2.aaa(null, -1);
        while (n < this.abnr.size()) {
            ((ljh)this.abnr.get(n)).djp(n);
            ++n;
        }
    }

    public final ljh abm(float f, float f2) {
        SFGUIHitTestResult sFGUIHitTestResult = this.abl(f, f2);
        if (sFGUIHitTestResult == SFGUIHitTestResult.HT_NONE) {
            return null;
        }
        if (this.abnr != null && !this.abnr.isEmpty()) {
            for (ljh ljh2 : this.abnr) {
                float f3;
                float f4;
                if (ljh2.abl(f4 = ljh2.auf(f), f3 = ljh2.aug(f2)) == SFGUIHitTestResult.HT_NONE) continue;
                if (ljh2 instanceof ljl) {
                    return ((ljl)ljh2).abm(f4, f3);
                }
                return ljh2;
            }
        }
        return this;
    }

    @Override
    public int djq(int n) {
        if (this.abnr != null && !this.abnr.isEmpty()) {
            for (ljh ljh2 : this.abnr) {
                n = ljh2.djq(n);
            }
        }
        return n;
    }

    @Override
    protected void qaw() {
        super.qaw();
        this.qcg();
    }

    @Override
    protected void qax() {
        super.qax();
        if (this.abnr == null || this.abnr.isEmpty()) {
            return;
        }
        for (ljh ljh2 : this.abnr) {
            ljh2.qba();
        }
    }

    @Override
    protected void qbj() {
        super.qbj();
        if (this.abnr == null || this.abnr.isEmpty()) {
            return;
        }
        for (ljh ljh2 : this.abnr) {
            ljh2.qbi();
        }
    }

    @Override
    protected void qay() {
        super.qay();
        if (this.abnr == null || this.abnr.isEmpty()) {
            return;
        }
        for (ljh ljh2 : this.abnr) {
            ljh2.qay();
        }
    }

    @Override
    protected void qbk() {
        super.qbk();
        if (this.abnr == null || this.abnr.isEmpty()) {
            return;
        }
        for (ljh ljh2 : this.abnr) {
            ljh2.qbk();
        }
    }

    protected void qcg() {
        if (this.aaa(SFGUIEventType.EVENT_CLIENTSIZE_CHANGED)) {
            lka lka2 = new lka(this, this.qca(), this.qcb());
            this.aaa(lka2);
        }
        if (this.abnr == null || this.abnr.isEmpty()) {
            return;
        }
        for (ljh ljh2 : this.abnr) {
            ljh2.qay();
        }
    }
}

