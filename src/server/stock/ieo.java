// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ieo {
    public static final xr bK = xr.Xf;
    public final how aHz;
    public final String iNf;
    private final int iNg;
    private final int iNh;
    private final int iNi;
    private SFGUID abu;
    private int iNj;
    private boolean iNk;
    private boolean iNl;
    private boolean iNm;

    public ieo(how how2, String string, int n2, int n3, int n4) {
        this.aHz = how2;
        this.iNf = string;
        this.iNg = n2;
        this.iNi = n3;
        this.iNh = n4;
        this.abu = this.aHz.cvr.EQ();
        assert (this.abu != null);
        this.aHz.a(true, this);
        this.BP(this.iNg);
    }

    public final void cleanup() {
        assert (this.abu != null);
        assert (!this.iNl);
        assert ((this.iNj & this.iNi) == 0);
        if ((this.iNj & this.iNg) != 0) {
            this.iNj = 0;
            this.k(false, false);
            this.die();
            return;
        }
        if (this.iNj != 0) {
            this.iNj = 0;
            this.k(false, true);
        }
        this.BP(this.iNi);
    }

    public final void b(ny ny2, cld cld2) {
        assert (this.abu != null);
        assert ((ny2.azW() & 0xFFF00) == 256);
        assert (ny2.GC().equals(this.abu));
        assert (cld2 == null || cld2.GC() == this.abu);
        assert (cld2 == null || ny2.gJ().equals(cld2.getGUID()));
        if (cld2 instanceof aba) {
            assert (this.iNl);
            this.die();
            return;
        }
        this.a(ny2, cld2);
    }

    public void bCg() {
        assert (this.abu != null);
        assert (!this.iNl);
        assert (this.iNj != 0);
        if ((this.iNj & this.iNi) != 0) {
            assert (this.iNj == this.iNi);
            this.bCh();
            this.iNl = true;
        } else {
            this.uq();
            if ((this.iNj & this.iNg) != 0) {
                this.iNk = true;
            }
        }
        this.iNj = 0;
    }

    protected boolean isVisible() {
        return true;
    }

    protected abstract void uq();

    protected void a(ny ny2, cld cld2) {
        assert (this.abu != null);
    }

    public String toString() {
        return super.toString();
    }

    protected final void k(boolean bl2, boolean bl3) {
        assert (this.abu != null);
        assert (!this.iNl);
        this.aHz.a(bl2, this, bl3);
    }

    protected final cld BO(int n2) {
        assert (this.abu != null);
        assert (!this.iNl);
        return this.aHz.m(n2, this.abu);
    }

    protected final void c(cld cld2) {
        assert (this.abu != null);
        assert (!this.iNl);
        this.aHz.a(this.iNf, cld2);
    }

    protected final void bCh() {
        assert (this.abu != null);
        assert (!this.iNl);
        this.aHz.e(this.iNf, this.abu);
    }

    protected final SFGUID getGUID() {
        assert (this.abu != null);
        return this.abu;
    }

    protected final int bCi() {
        assert (this.abu != null);
        assert (!this.iNl);
        return this.iNj;
    }

    protected final void bCj() {
        assert (this.abu != null);
        assert (this.iNk);
        this.iNk = false;
    }

    protected final void bCk() {
        assert (this.abu != null);
        assert (this.iNk);
        if ((this.iNj & this.iNi) != 0) {
            return;
        }
        if (this.iNl) {
            return;
        }
        this.BP(this.iNg);
    }

    protected final void BP(int n2) {
        assert (this.abu != null);
        assert (n2 != 0);
        if ((this.iNj & this.iNi) != 0) {
            return;
        }
        if (this.iNl) {
            return;
        }
        if ((this.iNj & n2) == n2) {
            return;
        }
        boolean bl2 = this.iNj == 0;
        this.iNj |= n2;
        if (bl2 || this.iNm) {
            if (this.isVisible() || (this.iNj & (this.iNh | this.iNg | this.iNi)) != 0) {
                this.k(true, false);
                this.iNm = false;
            } else {
                this.iNm = true;
            }
        }
    }

    private final void die() {
        assert (this.abu != null);
        this.aHz.a(false, this);
        this.aHz.cvr.bZ(this.abu);
        this.abu = null;
    }
}

