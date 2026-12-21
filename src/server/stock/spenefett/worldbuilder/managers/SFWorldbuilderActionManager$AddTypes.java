// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

public enum SFWorldbuilderActionManager$AddTypes {
    MESH("Mesh"),
    SPAWN_POINT("Spawn point"),
    INTERACTION("Interaction"),
    BINDSTONE("Bindstone");

    private String eJs;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWorldbuilderActionManager$AddTypes() {
        void var3_1;
        this.eJs = var3_1;
    }

    public String getTypeName() {
        return this.eJs;
    }
}

