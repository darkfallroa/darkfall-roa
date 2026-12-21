// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.missile;

import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo$NaturalMissileTypes;
import spenefett.util.SFGamelogicInfo;

public class SFNaturalMissileInfo {
    public SFNaturalMissileInfo$NaturalMissileTypes pwv = null;
    public int EffectType = 0;

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    public boolean gig() {
        switch (this.pwv.ordinal()) {
            case 0: 
            case 1: {
                return true;
            }
            case 2: 
            case 3: {
                return false;
            }
        }
        nhv.aav(5, "SFNaturalMissileInfo", "isAreaModification() Invalid naturalmissiletype provided: " + String.valueOf((Object)this.pwv));
        return false;
    }

    public boolean cjc() {
        switch (this.pwv.ordinal()) {
            case 0: 
            case 2: {
                return false;
            }
            case 1: 
            case 3: {
                return true;
            }
        }
        nhv.aav(5, "SFNaturalMissileInfo", "isInstant() Invalid naturalmissiletype provided: " + String.valueOf((Object)this.pwv));
        return false;
    }
}

