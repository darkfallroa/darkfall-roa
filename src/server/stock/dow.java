// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class dow {
    private static final xr bK = xr.Xf;
    private final HashMap eyb;

    public dow() {
        kax.bz(bK);
        this.eyb = new HashMap();
    }

    public final void a(boolean bl2, lqj lqj2) {
        assert (lqj2 != null);
        assert (this.eyb.get(lqj2.abu) == (bl2 ? null : lqj2));
        if (bl2) {
            lqj lqj3 = (lqj)this.eyb.get(lqj2.abu);
            if (lqj3 != null) {
                if (lqj3 == lqj2) {
                    return;
                }
                this.eyb.remove(lqj3);
            }
            this.eyb.put(lqj2.abu, lqj2);
        } else {
            this.eyb.remove(lqj2.abu);
        }
    }

    public lqj fy(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (lqj)this.eyb.get(sFGUID);
    }

    public clk fz(SFGUID sFGUID) {
        lqj lqj2 = this.fy(sFGUID);
        if (lqj2 == null) {
            return null;
        }
        if (!(lqj2 instanceof clk)) {
            return null;
        }
        return (clk)lqj2;
    }

    public gft fA(SFGUID sFGUID) {
        lqj lqj2 = this.fy(sFGUID);
        if (lqj2 == null) {
            return null;
        }
        if (!(lqj2 instanceof gft)) {
            return null;
        }
        return (gft)lqj2;
    }

    public final clk a(SFGUID sFGUID, SFStore$Expected sFStore$Expected) {
        lqj lqj2 = this.fy(sFGUID);
        if (lqj2 == null) {
            if (sFStore$Expected == SFStore$Expected.Success) {
                // empty if block
            }
            return new bbx(this, sFGUID);
        }
        if (!(lqj2 instanceof clk)) {
            if (sFStore$Expected == SFStore$Expected.Success) {
                // empty if block
            }
            return new bbx(this, sFGUID);
        }
        if (sFStore$Expected == SFStore$Expected.Failure) {
            // empty if block
        }
        return (clk)lqj2;
    }

    public final gft fB(SFGUID sFGUID) {
        lqj lqj2 = this.fy(sFGUID);
        if (lqj2 == null) {
            return new gft(this, sFGUID, bie.ctP);
        }
        if (!(lqj2 instanceof gft)) {
            return new gft(this, sFGUID, bie.ctP);
        }
        return (gft)lqj2;
    }

    public Collection arS() {
        return Collections.unmodifiableCollection(this.eyb.values());
    }
}

