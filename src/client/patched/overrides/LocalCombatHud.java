// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.components.SFComponentText;

public final class LocalCombatHud {
    static final String OPTION = "LegacyCombatHud";
    static final String BAR_OPTION = "LegacyActionBars";

    static boolean legacy(SFGuiDarkfall sFGuiDarkfall) {
        return true;
    }

    static boolean barsLegacy(SFGuiDarkfall sFGuiDarkfall) {
        return LocalActionBars.legacyPreference(sFGuiDarkfall);
    }

    public static boolean weaponIndependent(SFWindowHotbar sFWindowHotbar) {
        return sFWindowHotbar != null && LocalActionBars.weaponIndependent((SFGuiDarkfall)((Object)sFWindowHotbar.axfv));
    }

    public static void slots(kay kay2, SFGuiDarkfall sFGuiDarkfall) {
    }

    public static void itemFrame(kay kay2, SFGuiDarkfall sFGuiDarkfall) {
    }

    public static void hideAccountType(SFComponentText sFComponentText) {
    }

    public static boolean receiveParty(String string) {
        return false;
    }

    static int[][] vitalFrame(int n, int n2, int n3, int[] nArray, int n4) {
        return new int[0][];
    }
}

