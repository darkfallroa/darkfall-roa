// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFDocumentOptionsGui$HideBackgroundWindow
extends Enum {
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow Minimap = new SFDocumentOptionsGui$HideBackgroundWindow("Minimap", 0);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow StatusBar = new SFDocumentOptionsGui$HideBackgroundWindow("StatusBar", 1);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow WeaponBar = new SFDocumentOptionsGui$HideBackgroundWindow("WeaponBar", 2);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow Voice = new SFDocumentOptionsGui$HideBackgroundWindow("Voice", 3);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow PartyFrames = new SFDocumentOptionsGui$HideBackgroundWindow("PartyFrames", 4);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow Chat = new SFDocumentOptionsGui$HideBackgroundWindow("Chat", 5);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow Description = new SFDocumentOptionsGui$HideBackgroundWindow("Description", 6);
    public static final /* enum */ SFDocumentOptionsGui$HideBackgroundWindow MountStatusBar = new SFDocumentOptionsGui$HideBackgroundWindow("MountStatusBar", 7);
    private static final /* synthetic */ SFDocumentOptionsGui$HideBackgroundWindow[] crfu;

    public static SFDocumentOptionsGui$HideBackgroundWindow[] values() {
        return (SFDocumentOptionsGui$HideBackgroundWindow[])crfu.clone();
    }

    public static SFDocumentOptionsGui$HideBackgroundWindow valueOf(String string) {
        return Enum.valueOf(SFDocumentOptionsGui$HideBackgroundWindow.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDocumentOptionsGui$HideBackgroundWindow() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isAlwaysHidden() {
        return this == WeaponBar;
    }

    private static /* synthetic */ SFDocumentOptionsGui$HideBackgroundWindow[] xtj() {
        return new SFDocumentOptionsGui$HideBackgroundWindow[]{Minimap, StatusBar, WeaponBar, Voice, PartyFrames, Chat, Description, MountStatusBar};
    }

    static {
        crfu = SFDocumentOptionsGui$HideBackgroundWindow.xtj();
    }
}

