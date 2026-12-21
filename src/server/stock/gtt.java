// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gtt
extends gh {
    private final bvr cvk;
    private boolean Initialized;
    private final koc hFK;

    public gtt(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, koc koc2) {
        super(hnf2, string, sFPoint, sFSize, sFControlButton$Mode, koc2.Tm);
        Object object;
        Object object2;
        this.cvk = new bvr(koc2.cdm(), koc2.bhq);
        this.hFK = koc2;
        SFDimension[] sFDimensionArray = SFDimension.values();
        int n2 = sFDimensionArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            object2 = sFDimensionArray[i2];
            object = ((fvv)this.hFK.kFj.get((int)object2.ordinal())).cRz;
            for (int i3 = 0; i3 < ((int[])object).length; ++i3) {
                this.cvk.a((SFDimension)((Object)object2), i3, object[i3]);
            }
        }
        for (int i4 = 0; i4 < ((fvv)this.hFK.kFj.get((int)SFDimension.VERTICAL.ordinal())).cRz.length; ++i4) {
            for (n2 = 0; n2 < ((fvv)this.hFK.kFj.get((int)SFDimension.HORIZONTAL.ordinal())).cRz.length; ++n2) {
                SFSize sFSize2 = this.cvk.P(i4, n2);
                object2 = ((eig)this.hFK.col.bz(i4, n2)).qw(0);
                object = new att(this.fvt, (String)null, this.cvk.Q(i4, n2), sFSize2, (lzk)object2);
                this.c((eqi)object);
                this.cvk.d(i4, n2, (eqi)object);
            }
        }
    }

    public final eig bm(int n2, int n3) {
        assert (this.Initialized);
        return (eig)this.hFK.col.bz(n3, n2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.bjt();
        this.d(true);
        this.aKK();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        if (!this.crl()) {
            return this.fvt.iqs;
        }
        return super.eF();
    }

    @Override
    protected void cL() {
        super.cL();
        this.bjt();
    }

    @Override
    protected void aKK() {
        super.aKK();
        int n2 = this.eL() ? 1 : 0;
        for (int i2 = 0; i2 < this.hFK.col.getRowCount(); ++i2) {
            for (int i3 = 0; i3 < this.hFK.col.Od(); ++i3) {
                att att2 = (att)this.cvk.B(i2, i3);
                lzk lzk2 = ((eig)this.hFK.col.bz(i2, i3)).qw(n2);
                att2.b(lzk2);
            }
        }
    }

    private void bjt() {
        int n2 = 3;
        if (!this.cvk.a(this.getSize(), n2)) {
            // empty if block
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

