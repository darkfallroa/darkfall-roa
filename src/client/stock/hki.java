// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hki
extends kuh {
    private static SFSize almr = new SFSize(4, 4);
    private static SFSize akyw = new SFSize(64, 28);
    private final hkj alms;
    private final SFControlButton almt;
    private final lev almu;
    private final kzk almv;
    private boolean Initialized;

    public hki(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, hkj hkj2, ndk ndk2, nox nox2) {
        super(kbr2, string, sFPoint, sFSize, hkj2.almx);
        this.alms = hkj2;
        int n = hki.almr.W;
        int n2 = hki.almr.H;
        this.aca(new SFPoint(n + 1, n2 + 1));
        this.almu = new lev(this.axfv, null, new SFPoint(n, n2), new SFSize(sFSize.W - hki.almr.W - n, sFSize.H - hki.almr.H - hki.akyw.H - hki.almr.H - n2), this.alms.almy);
        this.aal(this.almu);
        this.aar(this.almu);
        n2 += this.almu.ovu();
        this.almv = new kzk(this.axfv, null, SFPoint.ZERO, SFSize.btwg, hki.aaa(this.alms), false, nox2);
        this.almu.pvk().ouf().aaa(this.almv);
        n = sFSize.W - hki.almr.W;
        this.almt = new lfp(this.axfv, null, new SFPoint(n -= hki.akyw.W, n2 += hki.almr.H), akyw, SFControlButton$Mode.Click, this.alms.alna, "Close");
        this.almt.pti().aaa(true, ndk2);
        this.aal(this.almt);
        n -= hki.almr.W;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        kcn kcn2 = (kcn)this.almv.prl();
        if (kcn2 != null) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            String string = kcn2.axov == null ? "null" : kcn2.axov.sqy();
            linkedList.add(new kdu(this.alms.alnj, string));
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    @Override
    protected void lzv() {
        this.almv.psm();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        int n = this.almu.pvk().ouf().otl().W;
        int n2 = this.almv.prq();
        n = Math.max(n, n2);
        this.almv.aak(new SFSize(n, this.almv.ovu()));
    }

    private static final kzn aaa(hkj hkj2) {
        return new kzn(hkj2.almz, hkj2.alnb, hkj2.alnc, hkj2.alnd, hkj2.alne, hkj2.alnf, hkj2.alnk, hkj2.alnl, hkj2.alnm, hkj2.alnn);
    }

    private void bal(boolean bl) {
        nfe.bpc(bl);
    }
}

