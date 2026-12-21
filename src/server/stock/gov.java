// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.aventurine.dflauncher.SFDarkfallLauncherConstants$RunVersions;

class gov {
    static final /* synthetic */ int[] hxd;

    static {
        hxd = new int[SFDarkfallLauncherConstants$RunVersions.values().length];
        try {
            gov.hxd[SFDarkfallLauncherConstants$RunVersions.STANDALONE_DEV.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gov.hxd[SFDarkfallLauncherConstants$RunVersions.STANDALONE_BLD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gov.hxd[SFDarkfallLauncherConstants$RunVersions.SERVER_CLUSTER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gov.hxd[SFDarkfallLauncherConstants$RunVersions.SERVER_LOCAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

