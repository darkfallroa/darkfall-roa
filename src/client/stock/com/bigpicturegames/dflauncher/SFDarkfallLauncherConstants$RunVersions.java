// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package com.bigpicturegames.dflauncher;

public final class SFDarkfallLauncherConstants$RunVersions
extends Enum {
    public static final /* enum */ SFDarkfallLauncherConstants$RunVersions STANDALONE_DEV = new SFDarkfallLauncherConstants$RunVersions("STANDALONE_DEV", 0, "Standalone Dev");
    public static final /* enum */ SFDarkfallLauncherConstants$RunVersions STANDALONE_BLD = new SFDarkfallLauncherConstants$RunVersions("STANDALONE_BLD", 1, "Standalone Build/All");
    public static final /* enum */ SFDarkfallLauncherConstants$RunVersions SERVER_LOCAL = new SFDarkfallLauncherConstants$RunVersions("SERVER_LOCAL", 2, "Server Local");
    public static final /* enum */ SFDarkfallLauncherConstants$RunVersions SERVER_CLUSTER = new SFDarkfallLauncherConstants$RunVersions("SERVER_CLUSTER", 3, "Server Cluster");
    private String abc;
    private static final /* synthetic */ SFDarkfallLauncherConstants$RunVersions[] abd;

    public static SFDarkfallLauncherConstants$RunVersions[] values() {
        return (SFDarkfallLauncherConstants$RunVersions[])abd.clone();
    }

    public static SFDarkfallLauncherConstants$RunVersions valueOf(String string) {
        return Enum.valueOf(SFDarkfallLauncherConstants$RunVersions.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallLauncherConstants$RunVersions() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.abc = var3_1;
    }

    public String toString() {
        return this.abc;
    }

    private static /* synthetic */ SFDarkfallLauncherConstants$RunVersions[] aaa() {
        return new SFDarkfallLauncherConstants$RunVersions[]{STANDALONE_DEV, STANDALONE_BLD, SERVER_LOCAL, SERVER_CLUSTER};
    }

    static {
        abd = SFDarkfallLauncherConstants$RunVersions.aaa();
    }
}

