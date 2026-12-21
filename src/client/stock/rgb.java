// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig$Tier;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$SpawnClass;

public final class rgb {
    private rgb() {
    }

    public static SFBestiaryConfig$Tier aaa(SFResourceConstants$SpawnClass sFResourceConstants$SpawnClass, boolean bl, boolean bl2) {
        if (bl || bl2) {
            return SFBestiaryConfig$Tier.BOSS;
        }
        switch (sFResourceConstants$SpawnClass) {
            case VERY_HARD: {
                return SFBestiaryConfig$Tier.HIGH;
            }
            case HARD: 
            case MEDIUM: {
                return SFBestiaryConfig$Tier.MID;
            }
        }
        return SFBestiaryConfig$Tier.LOW;
    }

    public static int aal(int n, int[] nArray) {
        int n2 = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (n < nArray[i]) continue;
            n2 = i + 1;
        }
        return n2;
    }

    public static int aam(int n, int[] nArray) {
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] <= n) continue;
            return nArray[i];
        }
        return -1;
    }
}

