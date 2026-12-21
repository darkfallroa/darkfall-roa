// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;

public class hvr
implements ndk {
    static final /* synthetic */ boolean aour;
    final /* synthetic */ SFWindowHotbar aous;

    public hvr(SFWindowHotbar sFWindowHotbar) {
        this.aous = sFWindowHotbar;
    }

    @Override
    public final void observeEvent() {
        if (!aour && !this.aous.Initialized) {
            throw new AssertionError();
        }
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum = this.aous.aotv.sss() == SFWindowHotbar$StateEnum.Collapsed ? SFWindowHotbar$StateEnum.ExpandedRight : SFWindowHotbar$StateEnum.Collapsed;
        int n = this.aous.xyk();
        if (n < 10) {
            this.aous.fnc(n + 1);
        } else {
            this.aous.fnc(1);
        }
        this.aous.aaa(sFWindowHotbar$StateEnum, true);
    }

    static {
        aour = !SFWindowHotbar.class.desiredAssertionStatus();
    }
}

