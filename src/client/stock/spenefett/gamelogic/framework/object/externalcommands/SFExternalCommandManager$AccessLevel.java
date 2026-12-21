// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.externalcommands;

public final class SFExternalCommandManager$AccessLevel
extends Enum {
    public static final /* enum */ SFExternalCommandManager$AccessLevel User = new SFExternalCommandManager$AccessLevel("User", 0);
    public static final /* enum */ SFExternalCommandManager$AccessLevel Manager = new SFExternalCommandManager$AccessLevel("Manager", 1);
    public static final /* enum */ SFExternalCommandManager$AccessLevel Admin = new SFExternalCommandManager$AccessLevel("Admin", 2);
    private static final /* synthetic */ SFExternalCommandManager$AccessLevel[] ndp;

    public static SFExternalCommandManager$AccessLevel[] values() {
        return (SFExternalCommandManager$AccessLevel[])ndp.clone();
    }

    public static SFExternalCommandManager$AccessLevel valueOf(String string) {
        return Enum.valueOf(SFExternalCommandManager$AccessLevel.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFExternalCommandManager$AccessLevel() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFExternalCommandManager$AccessLevel[] ezy() {
        return new SFExternalCommandManager$AccessLevel[]{User, Manager, Admin};
    }

    static {
        ndp = SFExternalCommandManager$AccessLevel.ezy();
    }
}

