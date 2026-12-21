// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class lop {
    protected static final llk bect = llk.bdbh;
    protected final lpe becu;
    protected final SFGUID becv;
    private boolean amkw;
    private boolean becw;

    public lop(lpe lpe2, SFGUID sFGUID) {
        assert (lpe2 != null);
        assert (sFGUID != null);
        this.becu = lpe2;
        this.becv = sFGUID;
        this.amkw = true;
    }

    public final void qjt() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final boolean qju() {
        return this.becw;
    }

    public final void qjv() {
        this.bif(true);
    }

    public final void qjw() {
        this.bif(false);
    }

    public final void aae(int n, SFGUID sFGUID, int n2) {
        assert (nfe.dwt(n2));
        assert (nfe.ahn(sFGUID));
        assert (nfe.dwt(n));
    }

    public final void act(SFGUID sFGUID, int n) {
        assert (nfe.ahn(sFGUID));
        switch (n) {
            case 0: {
                assert (false);
                this.bif(true);
                break;
            }
            case 1: {
                assert (false);
                this.bif(false);
                break;
            }
            case 2: {
                this.bif(false);
                break;
            }
            case 3: {
                break;
            }
            case 4: 
            case 5: 
            case 6: {
                assert (false) : n;
                break;
            }
            case 7: {
                assert (false) : n;
                break;
            }
            default: {
                assert (false) : n;
                break;
            }
        }
    }

    public String toString() {
        return "SFDevice:" + this.mcv();
    }

    protected abstract String mcv();

    protected void lxh() {
        assert (this.amkw);
        this.amkw = false;
    }

    protected void qjx() {
    }

    private boolean bif(boolean bl) {
        if (bl == this.becw) {
            return false;
        }
        this.becw = bl;
        this.qjx();
        return true;
    }

    private static final String dkt(int n) {
        return null;
    }
}

