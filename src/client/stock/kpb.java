// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kpb
extends kuh {
    public final kpe azmy;
    private final ndn azmz = new kpc(this);
    private final ndn azna = new kpd(this);
    private boolean Initialized;
    private koc aznb;
    private boolean aznc = false;

    public kpb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2) {
        super(kbr2, string, sFPoint, sFSize, kpe2.azng);
        this.azmy = kpe2;
    }

    public final void pla() {
        this.aznc = true;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        if (!this.aznc) {
            this.aznb = this.pks();
            if (this.aznb != null) {
                this.aznb.owt();
            }
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        koc koc2 = (koc)this.aab(this.ovk(), koc.class);
        if (koc2 != null && !koc2.pjr()) {
            this.aab(koc2);
        }
        super.lyq();
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        if (sFDimension == SFDimension.VERTICAL) {
            return 16;
        }
        return super.aaa(sFDimension);
    }

    @Override
    protected void oxu() {
        SFComponent sFComponent = this.oxr();
        if (sFComponent != null) {
            SFRectangle sFRectangle = sFComponent.ovv();
            sFRectangle = sFRectangle.newExpanded(this.azmy.aznj);
            this.aak(sFRectangle);
        }
    }

    protected void aab(SFDirection1D sFDirection1D) {
        assert (this.Initialized);
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        koc koc2 = this.plb();
        if (!(koc2 == null || koc2.ouu() && this.aaq(koc2))) {
            koc2 = null;
        }
        if ((koc2 = koc2 == null ? this.pks() : this.aaa(koc2, sFDirection1D)) != null) {
            this.aab(koc2);
        }
    }

    protected koc pks() {
        return this.plc();
    }

    protected boolean aaa(koc koc2) {
        assert (this.aaq(koc2));
        return koc2.pjr();
    }

    protected final koc plb() {
        return this.aznb;
    }

    protected final void aab(koc koc2) {
        assert (koc2 != null);
        assert (this.aaq(koc2));
        if (koc2.owp() && koc2 == this.aznb) {
            return;
        }
        this.aznb = koc2;
        this.aznb.owt();
    }

    protected final koc plc() {
        int n = this.aaa(-1, SFDirection1D.FORWARD);
        return n == -1 ? null : (koc)this.oxp().get(n);
    }

    protected final koc pld() {
        assert (this.Initialized);
        koc koc2 = this.plc();
        if (koc2 == null) {
            return null;
        }
        return this.aaa(koc2, SFDirection1D.BACKWARD);
    }

    protected final koc aaa(koc koc2, SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        assert (koc2 != null && koc2.ouu() && this.aaq(koc2));
        if (!this.aap(koc2)) {
            kay kay2 = koc2;
            do {
                if ((kay2 = kay2.ovj()) == this) {
                    kay2 = this.plc();
                    break;
                }
                if (kay2 != null) continue;
                return null;
            } while (!this.aap(kay2) || !(kay2 instanceof koc));
            koc2 = kay2;
        }
        int n = this.oxp().indexOf(koc2);
        return (n = this.aaa(n, sFDirection1D)) == -1 ? null : (koc)this.oxp().get(n);
    }

    protected final int aaa(int n, SFDirection1D sFDirection1D) {
        block6: {
            koc koc2;
            SFComponent sFComponent;
            assert (n == -1 || n >= 0 && n < this.oxp().size());
            assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
            int n2 = this.oxp().size();
            if (n2 == 0) {
                return -1;
            }
            boolean bl = false;
            do {
                if (sFDirection1D == SFDirection1D.BACKWARD) {
                    if (--n >= 0) continue;
                    if (!bl) {
                        n = n2 - 1;
                        bl = true;
                        continue;
                    }
                    break block6;
                }
                if (++n < n2) continue;
                if (bl) break block6;
                n = 0;
                bl = true;
            } while (!((sFComponent = (SFComponent)this.oxp().get(n)) instanceof koc) || this.aaa(koc2 = (koc)sFComponent));
            return n;
        }
        return -1;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.azmz, 9, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.azna, 9, SFKeyModifier.SetOfShift);
    }
}

