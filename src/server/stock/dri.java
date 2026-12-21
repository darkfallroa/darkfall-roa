// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class dri {
    protected static final hlf gJ = hlf.ioy;
    protected final asp eBb;
    protected final SFGUID abu;
    private boolean bO;
    private boolean eBc;

    public dri(asp asp2, SFGUID sFGUID) {
        assert (asp2 != null);
        assert (sFGUID != null);
        this.eBb = asp2;
        this.abu = sFGUID;
        this.bO = true;
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final boolean isAcquired() {
        return this.eBc;
    }

    public final void asZ() {
        this.fA(true);
    }

    public final void ata() {
        this.fA(false);
    }

    public final void a(int n2, SFGUID sFGUID, int n3) {
        assert (kax.Gm(n3));
        assert (kax.bz(sFGUID));
        assert (kax.Gm(n2));
    }

    public final void n(SFGUID sFGUID, int n2) {
        assert (kax.bz(sFGUID));
        switch (n2) {
            case 0: {
                assert (false);
                this.fA(true);
                break;
            }
            case 1: {
                assert (false);
                this.fA(false);
                break;
            }
            case 2: {
                this.fA(false);
                break;
            }
            case 3: {
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                assert (false) : n2;
                break;
            }
            case 7: {
                assert (false) : n2;
                break;
            }
            default: {
                assert (false) : n2;
                break;
            }
        }
    }

    public String toString() {
        return "SFDevice:" + this.BT();
    }

    protected abstract String BT();

    protected void ah() {
        assert (this.bO);
        this.bO = false;
    }

    protected void atb() {
    }

    private boolean fA(boolean bl2) {
        if (bl2 == this.eBc) {
            return false;
        }
        this.eBc = bl2;
        this.atb();
        return true;
    }

    private static final String oB(int n2) {
        return null;
    }
}

