// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo$NaturalMissileTypes;

public class idn {
    public SFNaturalMissileInfo$NaturalMissileTypes iLA = null;
    public int EffectType = 0;

    public String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    public boolean bBD() {
        switch (this.iLA) {
            case AREA_MODIFICATION_DURATION: 
            case AREA_MODIFICATION_INSTANT: {
                return true;
            }
            case MODIFICATION_DURATION: 
            case MODIFICATION_INSTANT: {
                return false;
            }
        }
        dkh.c(5, "SFNaturalMissileInfo", "isAreaModification() Invalid naturalmissiletype provided: " + (Object)((Object)this.iLA));
        return false;
    }

    public boolean bBE() {
        switch (this.iLA) {
            case AREA_MODIFICATION_DURATION: 
            case MODIFICATION_DURATION: {
                return false;
            }
            case AREA_MODIFICATION_INSTANT: 
            case MODIFICATION_INSTANT: {
                return true;
            }
        }
        dkh.c(5, "SFNaturalMissileInfo", "isInstant() Invalid naturalmissiletype provided: " + (Object)((Object)this.iLA));
        return false;
    }
}

