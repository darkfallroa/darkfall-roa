// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kir
extends hfa {
    protected final juh ksW;
    protected final int ksX = 20;
    protected final int ksY = 10;
    protected final int ksZ = 140;
    protected final List kta = Arrays.asList("MarkersQuest", "MarkersBindstone", "MarkersGreaterstone", "MarkersChaosstone", "MarkersAnnotation", "MarkersConquest", "MarkersPartyPlayer", "MarkersPartyWaypoint", "MarkersVendor", "MarkersCity", "MarkersHousing", "MarkersControlPoints", "MarkersTradeRoute", "MarkersFortress", "MarkersPlayers", "MarkersSiegestone", "MarkersPlayerDeployedObjects", "MarkersFunFlags");
    private boolean Initialized;

    public kir(bcs bcs2, String string, SFPoint sFPoint, int n2, juh juh2) {
        this(bcs2, string, sFPoint, n2, bcs2.kEz, juh2);
    }

    private kir(bcs bcs2, String string, SFPoint sFPoint, int n2, tu tu2, juh juh2) {
        super((hnf)bcs2, string, sFPoint, new SFSize(n2, 1000), tu2);
        this.ksW = juh2;
        int n3 = tu2.Rc.X;
        int n4 = tu2.Rc.Y;
        int n5 = this.getWidth() - (n3 * 2 + 140 + tu2.Rd.X);
        int n6 = n3;
        int n7 = n4;
        for (String string2 : this.kta) {
            jt jt2 = juh2.pT(string2);
            amp amp2 = new amp(this.fvt, null, new SFPoint(n6, n7), new SFSize(140, 20), bcs2.kER, bcs2.kEO, 200, jt2);
            this.c(amp2);
            dck dck2 = new dck(this.fvt, null, new SFPoint(n6 += amp2.getWidth() + tu2.Rd.X, n7), new SFSize(n5, 20), bcs2.kDF, juh2.pU(string2));
            this.c(dck2);
            n6 = n3;
            n7 += 30;
        }
        this.aJ(n2, (n7 -= 30) + n4);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oY();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        super.nh();
        this.oY();
    }

    private void oY() {
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

