// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class koz
extends kpf {
    private final kpa azms;
    private final lev azmt;
    private boolean Initialized;

    public koz(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kpa kpa2, boolean bl, boolean bl2, boolean bl3, boolean bl4, ndk ndk2, String string2) {
        super(kbr2, string, sFPoint, sFSize, kpa2.azmv, bl, bl2, bl3, bl4, ndk2, string2);
        this.azms = kpa2;
        this.azmt = new lev(kbr2, null, this.azms.azmv.azme.aznh, this.pkz(), this.azms.azmw);
        this.aal(this.azmt);
    }

    public final void aaa(kpb kpb2) {
        assert (kpb2 != null);
        assert (!this.Initialized);
        assert (this.azmt.pvk().ouf().otj() == null);
        this.azmt.pvk().ouf().aaa(kpb2);
        if (this.azms.cwxa != null) {
            kpb2.aac(this.azms.cwxa, new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
            sjk.aaa(kpb2, this.azms.cwxb);
        }
    }

    public final void pkx() {
        SFSize sFSize = this.azmt.ovl();
        this.azmt.pvl();
        SFSize sFSize2 = this.azmt.ovl();
        SFSize sFSize3 = this.ovl().aau(sFSize2).aav(sFSize);
        this.aak(sFSize3);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.azmt.pvk().ouf().otj() != null);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.mag();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mag();
    }

    @Override
    protected void aab(SFDirection1D sFDirection1D) {
        assert (this.Initialized);
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        kpb kpb2 = this.pky();
        koc koc2 = this.plb();
        koc2 = koc2 == null ? this.pks() : (kpb2.aaq(koc2) ? (sFDirection1D == SFDirection1D.FORWARD && koc2 == kpb2.pld() ? this.plc() : (sFDirection1D == SFDirection1D.BACKWARD && koc2 == kpb2.plc() ? this.pld() : kpb2.aaa(koc2, sFDirection1D))) : (sFDirection1D == SFDirection1D.FORWARD && koc2 == this.pld() ? kpb2.plc() : (sFDirection1D == SFDirection1D.BACKWARD && koc2 == this.plc() ? kpb2.pld() : this.aaa(koc2, sFDirection1D))));
        this.aab(koc2);
    }

    @Override
    protected koc pks() {
        return this.pky().pks();
    }

    @Override
    protected boolean aaa(koc koc2) {
        assert (this.aaq(koc2));
        if (super.aaa(koc2)) {
            return true;
        }
        return koc2 == this.azmt;
    }

    public kpb pky() {
        return (kpb)this.azmt.pvk().ouf().otj();
    }

    private void mag() {
        this.azmt.aak(this.pkz());
    }

    private SFSize pkz() {
        int n = this.ovt() - this.azms.azmv.azme.aznh.X * 2;
        int n2 = this.ovu() - this.azms.azmv.azme.aznh.Y - this.pkr();
        return new SFSize(n, n2);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

