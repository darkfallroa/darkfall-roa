// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.admin.SFAdminCityStructureOperationType;

public class bmq {
    public static final /* synthetic */ int[] kzx;

    static {
        kzx = new int[SFAdminCityStructureOperationType.values().length];
        try {
            bmq.kzx[SFAdminCityStructureOperationType.RazeCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bmq.kzx[SFAdminCityStructureOperationType.BuildOrUpgrade.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

