// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;

public class gvo {
    public static final /* synthetic */ int[] hKa;

    static {
        hKa = new int[SFGuardTowerKOSPolicy.values().length];
        try {
            gvo.hKa[SFGuardTowerKOSPolicy.KillAllButAllies.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gvo.hKa[SFGuardTowerKOSPolicy.KillOnlyEnemies.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gvo.hKa[SFGuardTowerKOSPolicy.NeverAttack.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

