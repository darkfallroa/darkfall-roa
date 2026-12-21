// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public abstract class inm
implements IPersistable {
    protected static final xr bK = xr.Xf;
    public static final IPersistor Persistor = new hrx();
    public final int Type;

    public static int a(int n2, SFGuiItemClass$Kind sFGuiItemClass$Kind) {
        assert (n2 != -1);
        int n3 = n2;
        if (sFGuiItemClass$Kind == SFGuiItemClass$Kind.Skill) {
            n3 = -(n3 + 1);
        }
        return n3;
    }

    public static int Du(int n2) {
        assert (n2 != -1);
        int n3 = n2;
        if (n3 < -1) {
            n3 = -n3 - 1;
        }
        return n3;
    }

    public static SFGuiItemClass$Kind Dv(int n2) {
        assert (n2 != -1);
        if (n2 < -1) {
            return SFGuiItemClass$Kind.Skill;
        }
        return SFGuiItemClass$Kind.Resource;
    }

    private static int b(inm inm2) {
        if (inm2 == null) {
            return -1;
        }
        SFGuiItemClass$Kind sFGuiItemClass$Kind = inm2 instanceof aur ? SFGuiItemClass$Kind.Resource : SFGuiItemClass$Kind.Skill;
        return inm.a(inm2.Type, sFGuiItemClass$Kind);
    }

    protected static inm Dw(int n2) {
        assert (n2 != -1);
        int n3 = inm.Du(n2);
        SFGuiItemClass$Kind sFGuiItemClass$Kind = inm.Dv(n2);
        return inm.b(n3, sFGuiItemClass$Kind);
    }

    protected static inm b(int n2, SFGuiItemClass$Kind sFGuiItemClass$Kind) {
        switch (sFGuiItemClass$Kind) {
            case Skill: {
                assert (hsj.bvK().contains(n2));
                return new bie(n2);
            }
            case Resource: {
                assert (hsj.bvJ().contains(n2));
                return new aur(n2);
            }
        }
        assert (false);
        return null;
    }

    public inm(int n2) {
        assert (n2 != -1);
        assert (this.kX().pi(n2) != null);
        this.Type = n2;
    }

    public inm(int n2, boolean bl2) {
        assert (kax.nt(bl2));
        this.Type = n2;
    }

    public abstract SFGuiItemClass$Kind ET();

    public final inm bHe() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return null;
        }
        fcv2 = this.kX().f(fcv2);
        if (fcv2 == null) {
            return null;
        }
        int n2 = fcv2.getType();
        return this.by(n2);
    }

    public final boolean c(inm inm2) {
        return this.kX().b(this.Type, inm2.Type, true);
    }

    public final boolean l(lqj lqj2) {
        return this.c(lqj2.hWb);
    }

    public final String bHf() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return "";
        }
        String string = fcv2.getName();
        if (string == null) {
            return "";
        }
        return string;
    }

    public final hbe aDl() {
        return this.kY();
    }

    public final hbe bHg() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return lns.loC;
        }
        hbe hbe2 = fcv2.KR();
        if (hbe2 == null) {
            return lns.loC;
        }
        return hbe2;
    }

    public final boolean d(inm inm2) {
        return this.Type == inm2.Type;
    }

    public abstract lzk kS();

    public abstract lzk EZ();

    public final lzk bHh() {
        inm inm2 = this;
        do {
            lzk lzk2;
            if ((lzk2 = inm2.EZ()) == null) continue;
            return lzk2;
        } while ((inm2 = inm2.bHe()) != null);
        return null;
    }

    public abstract boolean kT();

    public abstract kyi kU();

    public abstract SFRectangle kV();

    public abstract SFRectangle kW();

    public final boolean E(SFPoint sFPoint) {
        return this.l(sFPoint.X, sFPoint.Y);
    }

    public abstract boolean l(int var1, int var2);

    public abstract lqj a(dow var1, SFGUID var2);

    public final inm bHi() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return null;
        }
        fcv fcv3 = this.kX().d(fcv2);
        if (fcv3 == null) {
            return null;
        }
        return this.by(fcv3.getType());
    }

    public final inm bHj() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return null;
        }
        fcv fcv3 = this.kX().e(fcv2);
        if (fcv3 == null) {
            return null;
        }
        return this.by(fcv3.getType());
    }

    public boolean equals(Object object) {
        if (object instanceof inm) {
            return this.d((inm)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.Type;
    }

    public String toString() {
        return null;
    }

    protected abstract inm by(int var1);

    protected abstract dux kX();

    protected hbe kY() {
        fcv fcv2 = this.bHk();
        if (fcv2 == null) {
            return lns.loC;
        }
        hbe hbe2 = fcv2.KQ();
        if (hbe2 == null) {
            return lns.loC;
        }
        return hbe2;
    }

    private fcv bHk() {
        fcv fcv2 = this.kX().pi(this.Type);
        if (fcv2 == null) {
            // empty if block
        }
        return fcv2;
    }

    static /* synthetic */ int e(inm inm2) {
        return inm.b(inm2);
    }
}

