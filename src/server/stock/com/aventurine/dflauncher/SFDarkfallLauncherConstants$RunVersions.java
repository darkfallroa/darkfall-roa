// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package com.aventurine.dflauncher;

public enum SFDarkfallLauncherConstants$RunVersions {
    STANDALONE_DEV("Standalone Dev"),
    STANDALONE_BLD("Standalone Build/All"),
    SERVER_LOCAL("Server Local"),
    SERVER_CLUSTER("Server Cluster");

    private String hLg;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallLauncherConstants$RunVersions() {
        void var3_1;
        this.hLg = var3_1;
    }

    public String toString() {
        return this.hLg;
    }
}

