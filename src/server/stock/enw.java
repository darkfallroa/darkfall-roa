// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowHotbar$StateEnum;

class enw
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kvy ftH;

    enw(kvy kvy2) {
        this.ftH = kvy2;
    }

    @Override
    public final void w() {
        if (!s && !kvy.a(this.ftH)) {
            throw new AssertionError();
        }
        SFWindowHotbar$StateEnum sFWindowHotbar$StateEnum = kvy.b(this.ftH).gL() == SFWindowHotbar$StateEnum.Collapsed ? SFWindowHotbar$StateEnum.ExpandedRight : SFWindowHotbar$StateEnum.Collapsed;
        kvy.a(this.ftH, sFWindowHotbar$StateEnum, true);
    }

    static {
        s = !kvy.class.desiredAssertionStatus();
    }
}

