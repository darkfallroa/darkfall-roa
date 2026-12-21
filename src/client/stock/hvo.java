// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar;
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;

public class hvo
implements ndk {
    static final /* synthetic */ boolean aoum;
    final /* synthetic */ SFWindowHotbar aoun;

    public hvo(SFWindowHotbar sFWindowHotbar) {
        this.aoun = sFWindowHotbar;
    }

    @Override
    public final void observeEvent() {
        if (!aoum && !this.aoun.Initialized) {
            throw new AssertionError();
        }
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum = this.aoun.aotv.sss() == SFWindowHotbar$StateEnum.Collapsed ? SFWindowHotbar$StateEnum.ExpandedLeft : SFWindowHotbar$StateEnum.Collapsed;
        int n = this.aoun.xyk();
        if (n > 1) {
            this.aoun.fnc(n - 1);
        } else {
            this.aoun.fnc(10);
        }
        this.aoun.aaa(sFWindowHotbar$StateEnum, true);
    }

    static {
        aoum = !SFWindowHotbar.class.desiredAssertionStatus();
    }
}

