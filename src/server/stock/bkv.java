// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class bkv {
    private final List cBd = new ArrayList();
    public final dsu JP;
    private final hcz hz = new dly(this);
    private boolean bO;

    public bkv(dsu dsu2) {
        this.JP = dsu2;
        this.bO = true;
    }

    public void dispose() {
        assert (this.bO);
        assert (this.cBd.size() == 0);
        this.bO = false;
    }

    public final void a(hdz hdz2) {
        assert (this.bO);
        assert (!this.cBd.contains(hdz2));
        if (this.cBd.isEmpty()) {
            this.JP.aun().a(true, this.hz);
        }
        this.cBd.add(hdz2);
    }

    public final void b(hdz hdz2) {
        assert (this.bO);
        assert (this.cBd.contains(hdz2));
        this.cBd.remove(hdz2);
        if (this.cBd.isEmpty()) {
            this.JP.aun().a(false, this.hz);
        }
    }

    private hdz QA() {
        hdz hdz2 = null;
        for (int i2 = 0; i2 < this.cBd.size(); ++i2) {
            hdz hdz3 = (hdz)this.cBd.get(i2);
            if (hdz2 != null && !(hdz3.boZ() < hdz2.boZ())) continue;
            hdz2 = hdz3;
        }
        return hdz2;
    }

    static /* synthetic */ List a(bkv bkv2) {
        return bkv2.cBd;
    }

    static /* synthetic */ hdz b(bkv bkv2) {
        return bkv2.QA();
    }
}

