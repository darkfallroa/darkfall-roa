// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

class jbm
implements ndk {
    final /* synthetic */ jbj atfz;

    jbm(jbj jbj2) {
        this.atfz = jbj2;
    }

    @Override
    public void observeEvent() {
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(this.atfz.atet.bbks.pca());
        this.atfz.aah(sFRaceAlliance);
    }
}

