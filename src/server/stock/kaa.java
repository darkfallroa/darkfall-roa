// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class kaa {
    private exv MessageDelegator = null;
    private bxl deg = null;
    private eyl jXt = new eyl();
    private fvn jXu = new fvn();
    private bbz jXv = new bbz();
    private esh jXw = new esh();
    private eng jXx = new eng();
    private boolean Enabled = false;

    public kaa(bxl bxl2, exv exv2) {
        this.deg = bxl2;
        this.MessageDelegator = exv2;
    }

    private void afZ() {
        this.H(this.jXt);
        this.H(this.jXu);
        this.H(this.jXv);
        this.H(this.jXw);
        this.H(this.jXx);
    }

    private void aga() {
        this.I(this.jXt);
        this.I(this.jXu);
        this.I(this.jXv);
        this.I(this.jXw);
        this.I(this.jXx);
    }

    public void b(doy doy2) {
        if (!this.Enabled) {
            return;
        }
        assert (doy2.eyd != null);
        this.jXt.a(doy2);
        this.jXu.a(doy2);
        this.jXv.a(doy2);
        this.jXw.a(doy2);
        this.jXx.a(doy2);
        this.a(this.jXt);
        this.a(this.jXu);
        this.a(this.jXv);
        this.a(this.jXw);
        this.a(this.jXx);
    }

    private void a(l l2) {
        Cloneable cloneable;
        Object object;
        block5: {
            object = null;
            try {
                object = l2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                cloneNotSupportedException.printStackTrace();
                if (s) break block5;
                throw new AssertionError();
            }
        }
        if (l2 instanceof eyl) {
            cloneable = (eyl)l2;
            assert (((eyl)cloneable).eyd != null);
            assert (((eyl)cloneable).eye != null);
        }
        cloneable = new ava();
        ((ava)cloneable).Name = l2.getClass().getSimpleName();
        ((ava)cloneable).bjT = object;
        ((SFMessageBase)cloneable).hD(bvd.cXH);
        this.MessageDelegator.w((SFMessageBase)cloneable);
    }

    private void H(Object object) {
        fyf fyf2 = new fyf();
        fyf2.Name = object.getClass().getSimpleName();
        fyf2.aeo = true;
        fyf2.gZt = object.getClass();
        fyf2.hD(bvd.cXH);
        fyf2.l(this.deg.getGUID());
        this.MessageDelegator.w(fyf2);
    }

    private void I(Object object) {
        fyf fyf2 = new fyf();
        fyf2.Name = object.getClass().getSimpleName();
        fyf2.aeo = false;
        fyf2.gZt = Class.class;
        fyf2.hD(bvd.cXH);
        fyf2.l(this.deg.getGUID());
        this.MessageDelegator.w(fyf2);
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl2) {
        if (this.Enabled == bl2) {
            return;
        }
        if (this.Enabled) {
            this.JP();
            this.aga();
        } else {
            this.afZ();
            this.JO();
        }
        this.Enabled = bl2;
    }

    private void JP() {
        fsi fsi2 = this.bWf();
        fsi2.un(2);
        this.MessageDelegator.a(fsi2);
    }

    private void JO() {
        fsi fsi2 = this.bWf();
        fsi2.un(1);
        this.MessageDelegator.a(fsi2);
    }

    fsi bWf() {
        fsi fsi2 = (fsi)this.MessageDelegator.ef(537);
        fsi2.a(this.deg.getGUID());
        fsi2.i(this.deg.getGUID());
        fsi2.b(false);
        fsi2.ey(false);
        fsi2.mP(false);
        return fsi2;
    }
}

