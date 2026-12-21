import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.components.SFComponentText;

// Binary compatibility for the original loader and optional action bars only.
public final class LocalCombatHud {
    static final String OPTION = "LegacyCombatHud";
    static final String BAR_OPTION = "LegacyActionBars";
    static boolean legacy(SFGuiDarkfall gui) { return true; }
    static boolean barsLegacy(SFGuiDarkfall gui) { return LocalActionBars.legacyPreference(gui); }
    public static boolean weaponIndependent(SFWindowHotbar bar) {
        return bar != null && LocalActionBars.weaponIndependent((SFGuiDarkfall)bar.axfv);
    }
    public static void slots(kay parent, SFGuiDarkfall gui) {}
    public static void itemFrame(kay parent, SFGuiDarkfall gui) {}
    public static void hideAccountType(SFComponentText text) {}
    public static boolean receiveParty(String text) { return false; }
    static int[][] vitalFrame(int x,int y,int w,int[] pixels,int count) { return new int[0][]; }
}
