// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

final class SFWorldbuilderActionManager$AddTypes
extends Enum {
    public static final /* enum */ SFWorldbuilderActionManager$AddTypes MESH = new SFWorldbuilderActionManager$AddTypes("MESH", 0, "Mesh");
    public static final /* enum */ SFWorldbuilderActionManager$AddTypes SPAWN_POINT = new SFWorldbuilderActionManager$AddTypes("SPAWN_POINT", 1, "Spawn point");
    public static final /* enum */ SFWorldbuilderActionManager$AddTypes INTERACTION = new SFWorldbuilderActionManager$AddTypes("INTERACTION", 2, "Interaction");
    public static final /* enum */ SFWorldbuilderActionManager$AddTypes BINDSTONE = new SFWorldbuilderActionManager$AddTypes("BINDSTONE", 3, "Bindstone");
    private String atx;
    private static final /* synthetic */ SFWorldbuilderActionManager$AddTypes[] cbzl;

    public static SFWorldbuilderActionManager$AddTypes[] values() {
        return (SFWorldbuilderActionManager$AddTypes[])cbzl.clone();
    }

    public static SFWorldbuilderActionManager$AddTypes valueOf(String string) {
        return Enum.valueOf(SFWorldbuilderActionManager$AddTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWorldbuilderActionManager$AddTypes() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.atx = var3_1;
    }

    public String getTypeName() {
        return this.atx;
    }

    private static /* synthetic */ SFWorldbuilderActionManager$AddTypes[] uiu() {
        return new SFWorldbuilderActionManager$AddTypes[]{MESH, SPAWN_POINT, INTERACTION, BINDSTONE};
    }

    static {
        cbzl = SFWorldbuilderActionManager$AddTypes.uiu();
    }
}

