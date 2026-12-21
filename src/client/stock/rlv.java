// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

class rlv
implements rkr {
    final /* synthetic */ cuv cnya;

    rlv(cuv cuv2) {
        this.cnya = cuv2;
    }

    @Override
    public SFRaceAlliance wwx() {
        return SFRaceAlliance.getRaceAllianceFromRaceType(SFDarkfallConstants.aar(this.cnya.getResourceType()));
    }

    @Override
    public boolean wwy() {
        afo afo2 = this.cnya.gvx();
        if (afo2 == null) {
            return false;
        }
        return SFDarkfallAlignmentRules.aaa(this.wwz(), afo2.adj(1296), SFDarkfallConstants$PvpFlag.getFlag(afo2.adj(11104)));
    }

    @Override
    public boolean wwz() {
        afo afo2 = this.cnya.gvx();
        return afo2 == null || afo2.ada(1312);
    }
}

