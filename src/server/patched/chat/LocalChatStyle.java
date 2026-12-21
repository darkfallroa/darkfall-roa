import java.util.*;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

// Existing loader name shared with action bars. Stock chat owns the windows.
public final class LocalChatStyle {
    private static final ArrayDeque<Runnable> pending=new ArrayDeque<>();
    static void defer(Runnable task){pending.addLast(task);}
    public static void tick(){int size=pending.size();while(size-->0)pending.removeFirst().run();}
    private static java.lang.ref.WeakReference<spenefett.gui.darkfall.SFWindowHotbar> initialized =
        new java.lang.ref.WeakReference<>(null);

    // Apply once after layout restoration. Leave later cursor and page actions to the game.
    public static void tick(SFGuiDarkfall gui) {
        LocalActionBars.tick(gui);
        if (gui.anse == null || gui.anvb == null) return;
        var window = gui.anse.ynv();
        if (window == null || !window.Initialized || initialized.get() == window) return;
        if (LocalActionBars.legacyPreference(gui))
            window.aaa(spenefett.gui.darkfall.SFWindowHotbar$StateEnum.Collapsed, false);
        initialized = new java.lang.ref.WeakReference<>(window);
    }
    static boolean legacy(SFGuiDarkfall gui){return true;}
    public static List<npc> options(List<npc> original){
        for(npc item:original)if(item==bar)return original;
        ArrayList<npc> result=new ArrayList<>(original);
        result.add(bar);
        result.add(new npc(npx.bvgg,LocalCombatHud.OPTION,new npw(true)));
        return result;
    }
    private static final npc bar=new npc(npx.bvgg,LocalCombatHud.BAR_OPTION,new npw(true));
    public static SFComponent option(SFGuiDarkfall gui,hoi options) {
        return new kay(gui,null,SFPoint.ZERO,new SFSize(0,0));
    }
    public static SFComponent combatHudOption(SFGuiDarkfall gui,hoi options){
        kay group=new kay(gui,null,new SFPoint(gui.axau.aznh.X+140-gui.awys.bbse.btyc.W,100000),new SFSize(310,96));
        group.aal(new LegacyBarsToggle(gui,(npu)options.btz(LocalCombatHud.BAR_OPTION)));
        lfp customize=new lfp(gui,null,new SFPoint(0,32),new SFSize(310,28),SFControlButton$Mode.Click,gui.awyx,"Action bar settings...");
        customize.pti().aaa(true,(ndk)()->defer(()->LocalActionBars.openSettings(gui)));group.aal(customize);
        return group;
    }
    private static final class LegacyBarsToggle extends lfb {
        private final SFGuiDarkfall gui;
        LegacyBarsToggle(SFGuiDarkfall gui,npu value){
            super(gui,null,new SFPoint(0,0),new SFSize(310,31),gui.awys,value,"Legacy spell and weapon bars");
            this.gui=gui;
        }
        @Override protected void imx(){bgn(LocalActionBars.legacyPreference(gui));}
        @Override public void lys(){LocalActionBars.setLegacy(gui,!ptk());imx();}
    }

}
