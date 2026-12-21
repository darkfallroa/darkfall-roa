// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.duel.SFComponentDuelOverlayTeam;
import spenefett.gui.darkfall.components.duel.SFComponentDuelOverlayTeam$Orientation;
import spenefett.util.SFPoint;

class jcq
implements ndq {
    final /* synthetic */ jcm cvfn;

    jcq(jcm jcm2) {
        this.cvfn = jcm2;
    }

    public void aaa(brf brf2) {
        int n;
        SFComponentDuelOverlayTeam$Orientation sFComponentDuelOverlayTeam$Orientation;
        if (bqx.axg(brf2.cav())) {
            return;
        }
        if (this.cvfn.ativ != null && this.cvfn.atiw != null) {
            return;
        }
        if (this.cvfn.ativ == null) {
            sFComponentDuelOverlayTeam$Orientation = SFComponentDuelOverlayTeam$Orientation.NORMAL;
            n = this.cvfn.atix.ovn() - this.cvfn.atit.W;
        } else {
            n = this.cvfn.atix.ovn() + this.cvfn.atix.ovt();
            sFComponentDuelOverlayTeam$Orientation = SFComponentDuelOverlayTeam$Orientation.MIRRORED;
        }
        SFComponentDuelOverlayTeam sFComponentDuelOverlayTeam = new SFComponentDuelOverlayTeam(this.cvfn.axfv, null, new SFPoint(n, (this.cvfn.atix.ovu() - this.cvfn.atit.H) / 2), this.cvfn.atit, sFComponentDuelOverlayTeam$Orientation, brf2);
        this.cvfn.aal(sFComponentDuelOverlayTeam);
        if (this.cvfn.ativ == null) {
            this.cvfn.ativ = sFComponentDuelOverlayTeam;
        } else {
            this.cvfn.atiw = sFComponentDuelOverlayTeam;
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((brf)object);
    }
}

