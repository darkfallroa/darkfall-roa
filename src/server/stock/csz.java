// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class csz
extends ddt {
    public static final xr bK = xr.Xf;
    public final SFGUID dZb;
    private boolean Initialized;
    private aeg dZc;

    public csz(grc grc2, SFGUID sFGUID) {
        super(grc2);
        assert (sFGUID != null);
        this.dZb = sFGUID;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.dZc = new aeg(this.eoR.aHz, null, this.dZb);
        this.dZc.c(this.aoP());
        this.dZc.setSize(this.getSize());
        this.dZc.b(this.aoS());
        this.dZc.aK(!this.aoQ());
        this.dZc.b(this.F());
        this.dZc.aO(this.aoR());
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.dZc.cleanup();
        this.dZc = null;
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void ajw() {
        assert (this.Initialized);
        this.dZc.c(this.aoP());
        this.yo();
    }

    @Override
    protected void ajx() {
        assert (this.Initialized);
        this.dZc.setSize(this.getSize());
        this.yo();
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        SFRectangle sFRectangle = this.aoS();
        this.dZc.b(sFRectangle);
    }

    @Override
    protected void ajy() {
        assert (this.Initialized);
        this.dZc.aK(!this.aoQ());
    }

    @Override
    protected void K() {
        assert (this.Initialized);
        this.dZc.b(this.F());
    }

    @Override
    protected void yp() {
        assert (this.Initialized);
        this.dZc.aO(this.aoR());
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

