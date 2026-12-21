// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;

public class hvt
implements ndk {
    static final /* synthetic */ boolean aouv;
    final /* synthetic */ SFWindowHotbar aouw;

    public hvt(SFWindowHotbar sFWindowHotbar) {
        this.aouw = sFWindowHotbar;
    }

    @Override
    public final void observeEvent() {
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum;
        if (!aouv && !this.aouw.Initialized) {
            throw new AssertionError();
        }
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum2 = sFWindowHotbar$StateEnum = this.aouw.aotv.sss() == SFWindowHotbar$StateEnum.Collapsed ? SFWindowHotbar$StateEnum.ExpandedRight : SFWindowHotbar$StateEnum.Collapsed;
        if (SFWindowHotbar.aotx < 10) {
            ++SFWindowHotbar.aotx;
        }
        this.aouw.aaa(sFWindowHotbar$StateEnum, true);
    }

    static {
        aouv = !SFWindowHotbar.class.desiredAssertionStatus();
    }
}

