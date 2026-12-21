// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwm
extends kuh {
    public final kwo baon;
    protected final List baoo = new ArrayList();
    private final nfo baop = new nfo();
    public final boolean baoq;
    public final boolean baor;
    private boolean Initialized;
    private int baos = -1;
    private boolean baot;
    private static final int cxbk = 2;

    public kwm(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwo kwo2, boolean bl, boolean bl2) {
        super(kbr2, string, sFPoint, sFSize, kwo2.baow);
        this.baon = kwo2;
        this.baoq = bl;
        this.baor = bl2;
    }

    public final lfl frt(int n) {
        return n >= 0 && n < this.baoo.size() ? (lfl)this.baoo.get(n) : null;
    }

    public final ndi pqe() {
        return this.baop;
    }

    public final boolean aac(kag kag2) {
        return this.aaf(kag2) != -1;
    }

    public final void aad(kag kag2) {
        this.aaa(kag2, (kag)null);
    }

    public final void aaa(kag kag2, kag kag3) {
        assert (kag2 != null);
        assert (!this.aac(kag2));
        assert (kag3 == null || this.aac(kag3));
        int n = this.aaf(kag3);
        this.aaa(kag2, n);
    }

    public final void aae(kag kag2) {
        assert (kag2 != null);
        assert (this.aac(kag2));
        int n = this.aaf(kag2);
        lfl lfl2 = (lfl)this.baoo.get(n);
        this.abp(-1, false);
        lfl2.ous();
        this.baoo.remove(n);
        if (n < this.baoo.size()) {
            this.abp(n, false);
        } else {
            this.abp(n - 1, false);
        }
        this.pqj();
    }

    public final void aaa(kag kag2, boolean bl) {
        assert (this.Initialized);
        int n = this.aaf(kag2);
        this.abp(n, bl);
    }

    public final int pqf() {
        return this.baos;
    }

    public final kag pqg() {
        assert (this.Initialized);
        if (this.baos == -1) {
            return null;
        }
        return ((lfl)this.baoo.get((int)this.baos)).bbtp;
    }

    public final void bgh(boolean bl) {
        int n = this.baos + 1;
        if (n >= this.baoo.size()) {
            n = 0;
        }
        this.abp(n, bl);
    }

    public final void bgi(boolean bl) {
        int n = this.baos - 1;
        if (n < 0) {
            n = this.baoo.size() - 1;
        }
        this.abp(n, bl);
    }

    public final kag acb(SFPoint sFPoint) {
        int n = this.acc(sFPoint);
        if (n == -1 || n >= this.baoo.size()) {
            return null;
        }
        return ((lfl)this.baoo.get((int)n)).bbtp;
    }

    public final boolean pqh() {
        return this.baot;
    }

    public final int pqi() {
        return this.baoo.size();
    }

    public final void abp(int n, boolean bl) {
        if (this.baos == n) {
            return;
        }
        this.dho(n);
        this.baot = bl;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.pqj();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return 32;
            }
            case VERTICAL: {
                return 0;
            }
        }
        assert (false);
        return 0;
    }

    protected lfl aaa(kag kag2, String string) {
        return new lfl(this.axfv, string, kag2, this.baon.baoz, this.baoq, this.baor);
    }

    protected void nop() {
        this.pqj();
        this.baop.say();
    }

    private void dho(int n) {
        lfl lfl2;
        assert (n < this.baoo.size());
        if (n == this.baos) {
            return;
        }
        if (this.baos != -1) {
            lfl2 = (lfl)this.baoo.get(this.baos);
            lfl2.bgn(false);
            lfl2.bar(false);
        }
        this.baos = n;
        if (this.baos != -1) {
            lfl2 = (lfl)this.baoo.get(this.baos);
            lfl2.ovx();
            lfl2.bgn(true);
            lfl2.bar(true);
        }
        if (this.Initialized) {
            this.nop();
        }
    }

    public void aaa(kag kag2, int n) {
        assert (kag2 != null);
        assert (!this.aac(kag2));
        lfl lfl2 = this.aaa(kag2, (String)null);
        this.aal(lfl2);
        if (n == -1) {
            n = this.baoo.size();
        }
        this.baoo.add(n, lfl2);
        if (this.baos != -1 && n <= this.baos) {
            ++this.baos;
        }
        this.pqj();
    }

    protected int yiy() {
        return 2;
    }

    protected final void pqj() {
        lfl lfl2 = this.baos == -1 ? null : (lfl)this.baoo.get(this.baos);
        int n = 0;
        for (lfl lfl3 : this.baoo) {
            SFSize sFSize = this.axfv.aaa(this.baon.baoz.bbtw.bbug.bapz, lfl3.bbtp.mth());
            int n2 = sFSize.W;
            lfl3.aaj(n, 0, n2 + this.baon.baoy * 2, this.baon.baox);
            n += n2 + this.baon.baoy * 2 + this.yiy();
        }
        if (this.baoo.size() > 0) {
            n -= this.yiy();
        }
        this.ddw(n);
        if (lfl2 != null) {
            lfl2.ovx();
        }
    }

    protected final int aaf(kag kag2) {
        for (int i = 0; i < this.baoo.size(); ++i) {
            if (((lfl)this.baoo.get((int)i)).bbtp != kag2) continue;
            return i;
        }
        return -1;
    }

    protected final int acc(SFPoint sFPoint) {
        SFComponent sFComponent = this.aaa(sFPoint, SFControlButton.class);
        int n = 0;
        while (true) {
            if (n >= this.baoo.size()) {
                return -1;
            }
            if (this.baoo.get(n) == sFComponent) break;
            ++n;
        }
        if (sFPoint.X >= sFComponent.ovm().X + sFComponent.ovt() / 2) {
            ++n;
        }
        return n;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

