// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFVector3;

class qon
implements qkp {
    final /* synthetic */ alx clek;

    qon(alx alx2) {
        this.clek = alx2;
    }

    @Override
    public void aaa(SFRaceAlliance sFRaceAlliance, SFVector3 sFVector3) {
        this.clek.aaa(sFRaceAlliance, sFVector3, 0);
    }

    @Override
    public void wlm() {
        this.clek.aaa(SFRaceAlliance.UNKNOWN, null, 1);
    }
}

