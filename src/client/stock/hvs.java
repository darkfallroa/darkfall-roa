// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;

public class hvs
implements ndk {
    static final /* synthetic */ boolean aout;
    final /* synthetic */ SFWindowHotbar aouu;

    public hvs(SFWindowHotbar sFWindowHotbar) {
        this.aouu = sFWindowHotbar;
    }

    @Override
    public final void observeEvent() {
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum;
        if (!aout && !this.aouu.Initialized) {
            throw new AssertionError();
        }
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum2 = sFWindowHotbar$StateEnum = this.aouu.aotv.sss() == SFWindowHotbar$StateEnum.Collapsed ? SFWindowHotbar$StateEnum.ExpandedRight : SFWindowHotbar$StateEnum.Collapsed;
        if (SFWindowHotbar.aotx > 1) {
            --SFWindowHotbar.aotx;
        }
        this.aouu.aaa(sFWindowHotbar$StateEnum, true);
    }

    static {
        aout = !SFWindowHotbar.class.desiredAssertionStatus();
    }
}

