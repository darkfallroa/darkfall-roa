// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hob
extends koq {
    private static final SFSize amck = new SFSize(10, 10);
    public static final SFSize amcl = new SFSize(200, 86);
    private final Object amcm;
    final leg amcn;
    private final int amco;
    private final boolean amcp;
    private final ndk amcq = new hoc(this);
    private final ndk amcr = new hod(this);
    boolean Initialized;
    private int gjm;

    public hob(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, String string2, int n, Object object, ndk ndk2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, amcl, sFGuiDarkfall.axav, true, true, false, false, ndk2, null);
        assert (string2 != null);
        this.amcm = object;
        this.amco = n;
        this.amcp = bl;
        this.gjm = 0;
        int n2 = hob.amck.W;
        int n3 = hob.amck.H;
        int n4 = (this.ovt() - hob.amck.W * 3) / 2;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n3), new SFSize(n4, 22), sFGuiDarkfall.awwc, string2);
        this.aal(sFComponentText);
        n2 += sFComponentText.ovt();
        this.amcn = new leg(this.axfv, null, new SFPoint(n2 += hob.amck.W, n3), new SFSize(n4, 31), sFGuiDarkfall.axbz, 0.0, n, n, 0, 1.0);
        this.aal(this.amcn);
        n2 = hob.amck.W;
        n3 += this.amcn.ovu();
        n3 += hob.amck.H;
    }

    public final int mbo() {
        assert (this.Initialized);
        return this.gjm;
    }

    public final Object mbp() {
        assert (this.Initialized);
        return this.amcm;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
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
    protected void mbq() {
        this.gjm = (int)this.amcn.pvh().oub();
    }

    @Override
    protected void mbr() {
    }

    @Override
    protected boolean mbs() {
        assert (!this.amcn.pvh().mvr());
        if (this.amcp) {
            return false;
        }
        return this.amcn.pvh().oub() == (double)this.amco;
    }

    @Override
    protected boolean mbt() {
        return !this.amcn.pvh().mvr();
    }

    lay mbu() {
        return (lay)this.ovj();
    }

    private void bal(boolean bl) {
        this.mbu().ovg().aaa(bl, this.amcq);
        this.amcn.pvh().oua().aaa(bl, this.amcr);
    }
}

