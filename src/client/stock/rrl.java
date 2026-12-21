// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

class rrl
implements rrm {
    rrl() {
    }

    @Override
    public SFRaceAlliance fke(int n) {
        return SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar(n));
    }
}

