// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class biy
implements hcz {
    final /* synthetic */ iet cve;

    biy(iet iet2) {
        this.cve = iet2;
    }

    @Override
    public final void w() {
        if (iet.a((iet)this.cve).aHU.bUU() != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE && !iet.b(this.cve).IY()) {
            iet.a((iet)this.cve).aHU.Wb();
        }
    }
}

