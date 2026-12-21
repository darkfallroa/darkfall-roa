// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class lii
extends lig {
    public static final hhq bcdr = hhq.akxy;
    public final SFGUID bcds;
    private boolean Initialized;
    private lhp bcdt;

    public lii(lhy lhy2, SFGUID sFGUID) {
        super(lhy2);
        assert (sFGUID != null);
        this.bcds = sFGUID;
    }

    @Override
    protected void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.bcdt = new lhp(this.bcdh.bcbx, null, this.bcds);
        this.bcdt.acl(this.pyp());
        this.bcdt.aas(this.pyq());
        this.bcdt.aam(this.pyt());
        this.bcdt.bhh(!this.pyr());
        this.bcdt.acf(this.pyo());
        this.bcdt.atw(this.pys());
    }

    @Override
    protected void cne() {
        assert (this.Initialized);
        this.bcdt.pxj();
        this.bcdt = null;
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected void pyk() {
        assert (this.Initialized);
        this.bcdt.acl(this.pyp());
        this.mum();
    }

    @Override
    protected void pyl() {
        assert (this.Initialized);
        this.bcdt.aas(this.pyq());
        this.mum();
    }

    @Override
    protected void mum() {
        assert (this.Initialized);
        SFRectangle sFRectangle = this.pyt();
        this.bcdt.aam(sFRectangle);
    }

    @Override
    protected void pym() {
        assert (this.Initialized);
        this.bcdt.bhh(!this.pyr());
    }

    @Override
    protected void psf() {
        assert (this.Initialized);
        this.bcdt.acf(this.pyo());
    }

    @Override
    protected void owz() {
        assert (this.Initialized);
        this.bcdt.atw(this.pys());
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

