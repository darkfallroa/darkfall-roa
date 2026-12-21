// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class LocalChatStyle {
    private static final ArrayDeque<Runnable> pending = new ArrayDeque();
    private static WeakReference<SFWindowHotbar> initialized = new WeakReference<Object>(null);
    private static final npc bar = new npc((nov)npx.bvgg, "LegacyActionBars", (now)new npw(true));

    static void defer(Runnable runnable) {
        pending.addLast(runnable);
    }

    public static void tick() {
        int n = pending.size();
        while (n-- > 0) {
            pending.removeFirst().run();
        }
    }

    public static void tick(SFGuiDarkfall sFGuiDarkfall) {
        LocalActionBars.tick(sFGuiDarkfall);
        if (sFGuiDarkfall.anse == null || sFGuiDarkfall.anvb == null) {
            return;
        }
        SFWindowHotbar sFWindowHotbar = sFGuiDarkfall.anse.ynv();
        if (sFWindowHotbar == null || !sFWindowHotbar.Initialized || initialized.get() == sFWindowHotbar) {
            return;
        }
        if (LocalActionBars.legacyPreference(sFGuiDarkfall)) {
            sFWindowHotbar.aaa(SFWindowHotbar.StateEnum.Collapsed, false);
        }
        initialized = new WeakReference<SFWindowHotbar>(sFWindowHotbar);
    }

    static boolean legacy(SFGuiDarkfall sFGuiDarkfall) {
        return true;
    }

    public static List<npc> options(List<npc> list) {
        for (npc npc2 : list) {
            if (npc2 != bar) continue;
            return list;
        }
        ArrayList<npc> arrayList = new ArrayList<npc>(list);
        arrayList.add(bar);
        arrayList.add(new npc((nov)npx.bvgg, "LegacyCombatHud", (now)new npw(true)));
        return arrayList;
    }

    public static SFComponent option(SFGuiDarkfall sFGuiDarkfall, hoi hoi2) {
        return new kay((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(0, 0));
    }

    public static SFComponent combatHudOption(SFGuiDarkfall sFGuiDarkfall, hoi hoi2) {
        kay kay2 = new kay((kbr)((Object)sFGuiDarkfall), null, new SFPoint(sFGuiDarkfall.axau.aznh.X + 140 - sFGuiDarkfall.awys.bbse.btyc.W, 100000), new SFSize(310, 96));
        kay2.aal((SFComponent)new LegacyBarsToggle(sFGuiDarkfall, (npu)hoi2.btz("LegacyActionBars")));
        lfp lfp2 = new lfp((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, 32), new SFSize(310, 28), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, "Action bar settings...");
        lfp2.pti().aaa(true, (ndm)((ndk)() -> LocalChatStyle.defer(() -> LocalActionBars.openSettings(sFGuiDarkfall))));
        kay2.aal((SFComponent)lfp2);
        return kay2;
    }

    private static final class LegacyBarsToggle
    extends lfb {
        private final SFGuiDarkfall gui;

        LegacyBarsToggle(SFGuiDarkfall sFGuiDarkfall, npu npu2) {
            super((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, 0), new SFSize(310, 31), sFGuiDarkfall.awys, npu2, "Legacy spell and weapon bars");
            this.gui = sFGuiDarkfall;
        }

        protected void imx() {
            this.bgn(LocalActionBars.legacyPreference(this.gui));
        }

        public void lys() {
            LocalActionBars.setLegacy(this.gui, !this.ptk());
            this.imx();
        }
    }
}

