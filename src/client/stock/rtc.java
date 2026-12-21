// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFCraftingQuestIndicator;

public class rtc
implements ndk {
    final /* synthetic */ SFCraftingQuestIndicator crag;

    public rtc(SFCraftingQuestIndicator sFCraftingQuestIndicator) {
        this.crag = sFCraftingQuestIndicator;
    }

    @Override
    public final void observeEvent() {
        this.crag.imx();
    }
}

