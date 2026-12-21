// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qql
extends kuh {
    private final ixk chde;
    private final sho cvmw;
    final shc cvmx;
    boolean cvmy;
    private final kag cvmz;
    private boolean cvna;
    private boolean Initialized;
    private final ndk cvnb = new qqm(this);
    private final ndk cvnc = new qqn(this);
    private final ndk cvnd = new qqo(this);
    private static final int cvne = 4;

    public qql(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        ixp ixp2 = new ixp(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(0, sFGuiDarkfall.axco.asom.baox), sFGuiDarkfall.axco.asom, false, false);
        this.chde = new ixk(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.axco, (kwm)ixp2);
        this.aal(this.chde);
        this.chde.aaa(new qqp(this, sFGuiDarkfall));
        this.chde.aaa(new sgv(this, sFGuiDarkfall));
        this.chde.aaa(new sgw(this, sFGuiDarkfall));
        this.chde.aaa(new sgx(this, sFGuiDarkfall));
        this.chde.czy(0);
        this.cvmz = new sgy(this, sFGuiDarkfall);
        this.cvmw = new sho(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, this.cvnc);
        this.aal(this.cvmw);
        this.cvmx = new shc(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, this.cvnd);
        this.aal(this.cvmx);
        this.cvmx.bew(true);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.ymz().omt().aaa(true, this.cvnb);
        super.cnd();
        this.oqc();
        if (this.cvna && !this.ymz().ylr().isEmpty()) {
            this.chde.czy(4);
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.ymz().omt().aaa(false, this.cvnb);
        super.cne();
    }

    void oqc() {
        boolean bl = this.ymz().omu();
        if (bl) {
            this.cvmy = false;
        }
        this.chde.bew(!bl);
        this.cvmw.bew(bl || this.cvmy);
        this.cvmx.bew(bl || !this.cvmy);
        boolean bl2 = this.ymz().yme();
        if (bl2 && !this.cvna) {
            this.chde.aaa(this.cvmz);
            this.cvna = true;
        } else if (!bl2 && this.cvna) {
            this.chde.aab(this.cvmz);
            this.cvna = false;
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.ovl();
        this.chde.aaj(0, 0, sFSize.W, sFSize.H);
        this.cvmw.aaj(0, 0, sFSize.W, sFSize.H);
        this.cvmx.aaj(0, 0, sFSize.W, sFSize.H);
    }

    private jpo ymz() {
        return ((SFGuiDarkfall)this.axfv).mfz().aogl;
    }
}

